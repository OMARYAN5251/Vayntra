package com.example.vayntra.dashboard.owner.payments

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.dashboard.owner.shared.OwnerSharedViewModel

class PaymentsViewModelFactory(
    private val ownerStatsViewModel: OwnerSharedViewModel
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PaymentsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PaymentsViewModel(ownerStatsViewModel) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
