package com.example.vayntra.dashboard.owner.analytics

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.vayntra.dashboard.owner.analytics.model.RevenueStat

class OwnerAnalyticsViewModel : ViewModel() {

    private val _monthlyRevenue = MutableLiveData<List<RevenueStat>>()
    val monthlyRevenue: LiveData<List<RevenueStat>> = _monthlyRevenue

    init {
        // TEMP DATA (backend later)
        _monthlyRevenue.value = listOf(
            RevenueStat("Jan", 42000),
            RevenueStat("Feb", 48000),
            RevenueStat("Mar", 53000),
            RevenueStat("Apr", 61000),
            RevenueStat("May", 69000)
        )
    }

    fun growthPercentage(): Int {
        val data = _monthlyRevenue.value ?: return 0
        if (data.size < 2) return 0
        val last = data.last().amount
        val prev = data[data.size - 2].amount
        return ((last - prev) * 100) / prev
    }
}
