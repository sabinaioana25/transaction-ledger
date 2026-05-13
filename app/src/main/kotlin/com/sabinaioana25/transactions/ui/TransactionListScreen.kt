package com.sabinaioana25.transactions.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.sabinaioana25.transactions.domain.Transaction
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionListScreen(
  viewModel: TransactionListViewModel = hiltViewModel(),
) {
  val state by viewModel.uiMainState.collectAsState()
  val onIntent: (Intent) -> Unit = viewModel::handleIntent
  val scope = rememberCoroutineScope()
  val snackbarHostState = remember { SnackbarHostState() }
  Scaffold(
    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    topBar = {
      TopAppBar(
        title = { Text("Transactions") },
        actions = {
          Button(
            onClick = {
              scope.launch {
                showRemovedSnackbar(state, snackbarHostState)
              }
              onIntent(Intent.ChangeButtonState)
            }
          ) {
            when (state.selectableState) {
              is SelectableState.Edit -> Text("EDIT")
              is SelectableState.Remove -> Text("REMOVE")
            }
          }
        }
      )
    }
  ) { innerPadding ->
    val pullToRefreshState = rememberPullToRefreshState()
    PullToRefreshBox(
      modifier = Modifier
        .padding(innerPadding)
        .fillMaxSize(),
      state = pullToRefreshState,
      isRefreshing = state.transactionListUiState == TransactionListUiState.Loading,
      onRefresh = {
        onIntent(Intent.LoadTransactions)
      }
    ) {
      TransactionList(
        transactions = (state.transactionListUiState as? TransactionListUiState.Success)?.transactions
          ?: emptyList(),
        state = state,
        selectableState = state.selectableState,
        checkedIds = state.uiCheckboxListState,
        onIntent = onIntent
      )
    }
  }
}

private suspend fun showRemovedSnackbar(
  state: ScreenState,
  snackbarHostState: SnackbarHostState,
) {
  if (state.selectableState == SelectableState.Remove) {
    snackbarHostState.showSnackbar(
      "Removed: ${
        (state.transactionListUiState as TransactionListUiState.Success).transactions
          .filter { it.id in state.uiCheckboxListState }
          .map { it.title }
      }"
        .replace("[", "")
        .replace("]", "")
    )
  }
}

@Composable
fun ErrorContent(modifier: Modifier = Modifier, message: String) {
  Text(
    modifier = modifier.wrapContentSize(Alignment.Center),
    text = message
  )
}

@Composable
fun TransactionList(
  transactions: List<Transaction>,
  state: ScreenState,
  selectableState: SelectableState,
  checkedIds: Set<String>,
  onIntent: (Intent) -> Unit
) {
  LazyColumn(
    modifier = Modifier
      .fillMaxSize(),
    verticalArrangement = Arrangement.Top,
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    when (state.transactionListUiState) {
      is TransactionListUiState.Loading -> {} // CircularProgressIndicator()
      is TransactionListUiState.Success -> items(transactions) { transaction ->
        TransactionItem(transaction, selectableState, checkedIds, onIntent)
      }

      is TransactionListUiState.Error -> item {
        ErrorContent(
          modifier = Modifier.fillParentMaxSize(),
          message = state.transactionListUiState.message
        )
      }
    }
  }
}

@Composable
fun TransactionItem(
  transaction: Transaction,
  selectableState: SelectableState,
  checkedIds: Set<String>,
  onIntent: (Intent) -> Unit
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(16.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    if (selectableState == SelectableState.Remove) {
      // Show checkbox for selection
      Checkbox(
        checked = transaction.id in checkedIds,
        onCheckedChange = { onIntent(Intent.ToggleItemSelection(transaction.id)) },
        modifier = Modifier.padding(bottom = 8.dp)
      )
    }
    Column(modifier = Modifier.weight(1f)) {
      Text(text = transaction.title, style = MaterialTheme.typography.bodyLarge)
      Text(
        text = transaction.date.format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm")),
        style = MaterialTheme.typography.bodySmall,
        color = Color.Gray
      )
    }
    Text(
      text = "${if (transaction.isCredit) "+" else "-"}$${"%.2f".format(transaction.amount)}",
      color = if (transaction.isCredit) Color(0xFF008000) else MaterialTheme.colorScheme.onSurface,
      style = MaterialTheme.typography.bodyLarge
    )
  }
}

@Preview(showBackground = true)
@Composable
fun TransactionItemPreviewCredit() {
  TransactionItem(
    transaction = Transaction(
      id = "2",
      title = "Salary",
      amount = 5000.00,
      date = LocalDateTime.now(),
      isCredit = true,
    ),
    selectableState = SelectableState.Edit,
    checkedIds = emptySet(),
    onIntent = {}
  )
}
