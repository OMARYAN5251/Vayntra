package com.example.vayntra.dashboard.owner.payments

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.vayntra.dashboard.owner.payments.model.PaymentItem
import com.example.vayntra.dashboard.owner.shared.OwnerSharedViewModel

class PaymentsViewModel(
    private val ownerStatsViewModel: OwnerSharedViewModel
) : ViewModel() {

    private val allPayments = mutableListOf(
        PaymentItem("P1", 6000, true,  "2025-01"),
        PaymentItem("P2", 6000, false, "2025-01"),
        PaymentItem("P3", 6500, true,  "2025-02"),
        PaymentItem("P4", 6500, false, "2025-02")
    )

    private val _payments = MutableLiveData<List<PaymentItem>>()
    val payments: LiveData<List<PaymentItem>> = _payments

    private var currentMonth: String = "2025-01"

    init {
        loadPaymentsForMonth(currentMonth)
    }

    fun loadPaymentsForMonth(month: String) {
        currentMonth = month
        val monthly = allPayments.filter { it.month == month }
        _payments.value = monthly
        calculateAndSync(monthly)
    }

    fun markPaymentPaid(paymentId: String) {
        val payment = allPayments.find { it.paymentId == paymentId } ?: return
        payment.isPaid = true
        loadPaymentsForMonth(currentMonth)
    }

    private fun calculateAndSync(list: List<PaymentItem>) {
        val income = list.filter { it.isPaid }.sumOf { it.amount }
        val pending = list.filter { !it.isPaid }.sumOf { it.amount }

        ownerStatsViewModel.updatePayments(
            income = income,
            pending = pending
        )
    }


    fun getAvailableMonths(): List<String> {
        return allPayments.map { it.month }.distinct().sortedDescending()
    }
}
