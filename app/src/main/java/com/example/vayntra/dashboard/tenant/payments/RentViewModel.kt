package com.example.vayntra.dashboard.tenant.payments

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.vayntra.dashboard.tenant.payments.model.RentTransaction
import com.example.vayntra.dashboard.tenant.shared.RentRepository

class RentViewModel : ViewModel() {

    val currentRent: LiveData<RentTransaction> =
        RentRepository.getCurrentRent()

    fun loadRent() {
        RentRepository.loadInitialRent()
    }

    fun payRent() {
        // dummy success → later UPI / gateway
        RentRepository.markAsPaid()
    }
}
