package com.example.vayntra.dashboard.tenant.payments.model

data class RentTransaction(
    val id: String,
    val amount: Int,
    val dueDate: Long,
    val paidDate: Long?,
    val status: RentStatus,
    val receiptId: String,
    val createdAt: Long
)

enum class RentStatus {
    PAID, DUE, OVERDUE
}
