package com.sabinaioana25.transactions.domain

import java.time.LocalDateTime

data class Transaction(
    val id: String,
    val title: String,
    val amount: Double,
    val date: LocalDateTime,
    val isCredit: Boolean,
)

val dummyTransactions = listOf(
  Transaction(
    id = "TXN001",
    title = "Salary Deposit",
    amount = 3500.00,
    date = LocalDateTime.of(2024, 1, 1, 9, 0),
    isCredit = true
  ),
  Transaction(
    id = "TXN002",
    title = "Netflix Subscription",
    amount = 15.99,
    date = LocalDateTime.of(2024, 1, 2, 11, 30),
    isCredit = false
  ),
  Transaction(
    id = "TXN003",
    title = "Grocery Shopping",
    amount = 87.45,
    date = LocalDateTime.of(2024, 1, 3, 14, 15),
    isCredit = false
  ),
  Transaction(
    id = "TXN004",
    title = "Freelance Payment",
    amount = 750.00,
    date = LocalDateTime.of(2024, 1, 5, 10, 0),
    isCredit = true
  ),
  Transaction(
    id = "TXN005",
    title = "Electric Bill",
    amount = 62.30,
    date = LocalDateTime.of(2024, 1, 6, 8, 45),
    isCredit = false
  ),
  Transaction(
    id = "TXN006",
    title = "Amazon Purchase",
    amount = 134.99,
    date = LocalDateTime.of(2024, 1, 8, 16, 20),
    isCredit = false
  ),
  Transaction(
    id = "TXN007",
    title = "Refund - Returned Item",
    amount = 49.99,
    date = LocalDateTime.of(2024, 1, 10, 13, 0),
    isCredit = true
  ),
  Transaction(
    id = "TXN008",
    title = "Restaurant Dinner",
    amount = 58.75,
    date = LocalDateTime.of(2024, 1, 12, 19, 30),
    isCredit = false
  ),
  Transaction(
    id = "TXN009",
    title = "Bonus Payment",
    amount = 500.00,
    date = LocalDateTime.of(2024, 1, 15, 9, 0),
    isCredit = true
  ),
  Transaction(
    id = "TXN010",
    title = "Gym Membership",
    amount = 29.99,
    date = LocalDateTime.of(2024, 1, 16, 7, 0),
    isCredit = false
  )
)
