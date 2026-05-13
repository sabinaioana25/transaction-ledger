package com.sabinaioana25.transactions.data

import com.sabinaioana25.transactions.domain.Transaction
import com.sabinaioana25.transactions.domain.dummyTransactions
import javax.inject.Inject

class TransactionRepository @Inject constructor() {

  // This is a "black-box api" which returns transactions
  private val transactionService = TransactionService()

  suspend fun getTransactions(): List<Transaction> =
    try {
      transactionService.getTransactions()
    } catch (e: Exception) {
      println("Error fetching transactions: ${e.message}")
      dummyTransactions
    }
}
