package com.example.vayntra.dashboard.tenant.shared

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.vayntra.dashboard.tenant.payments.model.RentStatus
import com.example.vayntra.dashboard.tenant.payments.model.RentTransaction
import java.util.UUID

object RentRepository {

    private val rentLiveData = MutableLiveData<RentTransaction>()

    fun getCurrentRent(): LiveData<RentTransaction> = rentLiveData

    fun loadInitialRent() {
        rentLiveData.value = RentTransaction(
            id = UUID.randomUUID().toString(),
            amount = 6000,
            dueDate = System.currentTimeMillis() - 2 * 24 * 60 * 60 * 1000, // overdue by 2 days
            paidDate = null,
            status = RentStatus.OVERDUE,
            receiptId = "",
            createdAt = System.currentTimeMillis()
        )
    }

    fun markAsPaid() {
        rentLiveData.value = rentLiveData.value?.copy(
            status = RentStatus.PAID,
            paidDate = System.currentTimeMillis(),
            receiptId = "RCT-${System.currentTimeMillis()}"
        )
    }
}
