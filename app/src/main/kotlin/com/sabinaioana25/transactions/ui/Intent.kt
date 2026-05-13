package com.sabinaioana25.transactions.ui

sealed class Intent {
  object LoadTransactions : Intent()
  object ChangeButtonState : Intent()
  data class ToggleItemSelection(val id: String) : Intent()
}
