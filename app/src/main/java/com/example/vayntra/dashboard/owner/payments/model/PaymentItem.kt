package com.example.vayntra.dashboard.owner.payments.model

data class PaymentItem(
    val paymentId: String,
    val amount: Int,
    var isPaid: Boolean,
    val month: String
)
