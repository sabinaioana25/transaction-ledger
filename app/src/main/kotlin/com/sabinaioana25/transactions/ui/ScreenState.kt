package com.sabinaioana25.transactions.ui

import com.sabinaioana25.transactions.domain.Transaction

data class ScreenState(
  val transactionListUiState: TransactionListUiState,
  val selectableState: SelectableState,
  val uiCheckboxListState: Set<String>
)

sealed class TransactionListUiState {
  object Loading : TransactionListUiState()
  data class Success(val transactions: List<Transaction>) : TransactionListUiState()
  data class Error(val message: String) : TransactionListUiState()
}

sealed class SelectableState {
  object Edit : SelectableState()
  object Remove : SelectableState()
}

