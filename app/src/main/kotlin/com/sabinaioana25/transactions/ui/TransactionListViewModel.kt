package com.sabinaioana25.transactions.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sabinaioana25.transactions.data.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionListViewModel @Inject constructor(
  private val repository: TransactionRepository,
) : ViewModel() {

  private val _uiMainState = MutableStateFlow(
    ScreenState(
      transactionListUiState = TransactionListUiState.Loading,
      selectableState = SelectableState.Edit,
      uiCheckboxListState = emptySet()
    )
  )
  val uiMainState: StateFlow<ScreenState> = _uiMainState

  init {
    getTransactions()
  }

  fun handleIntent(intent: Intent) {
    when (intent) {
      is Intent.LoadTransactions -> getTransactions()
      is Intent.ChangeButtonState -> switchSelectableState()
      is Intent.ToggleItemSelection -> toggleItemSelection(intent.id)
    }
  }

  fun getTransactions() {
    viewModelScope.launch {
      _uiMainState.update { it.copy(transactionListUiState = TransactionListUiState.Loading) }
      val result = repository.getTransactions()
      if (result.isNotEmpty()) {
        _uiMainState.update { it.copy(transactionListUiState = TransactionListUiState.Success(result)) }
      } else {
        _uiMainState.update { it.copy(transactionListUiState = TransactionListUiState.Error("No transaction listed")) }
      }
    }
  }

  fun switchSelectableState() {
    _uiMainState.update {
      it.copy(
        selectableState =
          when (it.selectableState) {
            is SelectableState.Edit -> SelectableState.Remove
            is SelectableState.Remove -> SelectableState.Edit
          }
      )
    }
    _uiMainState.update {
      it.copy(
        uiCheckboxListState = emptySet()
      )
    }
  }

  fun toggleItemSelection(id: String) {
    _uiMainState.update {
      val currentList = it.uiCheckboxListState
      it.copy(
        uiCheckboxListState = if (currentList.contains(id)) {
          currentList - id
        } else {
          currentList + id
        }
      )
    }
  }
}
