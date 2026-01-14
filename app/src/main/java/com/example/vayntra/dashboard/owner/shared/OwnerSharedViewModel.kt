package com.example.vayntra.dashboard.owner.shared

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class OwnerSharedViewModel : ViewModel() {

    /* ---------------- DATASTORE ---------------- */
    private lateinit var prefs: OwnerPrefs
    private var initialized = false

    fun init(context: Context) {
        if (initialized) return   // 🔒 safety
        prefs = OwnerPrefs(context.applicationContext)
        loadFromPrefs()
        initialized = true
    }

    /* -------- PROFILE -------- */
    val ownerName = MutableLiveData<String>()
    val isVerified = MutableLiveData(true)

    /* -------- BUSINESS -------- */
    val businessName = MutableLiveData<String>()
    val location = MutableLiveData<String>()

    /* -------- DASHBOARD / ROOMS -------- */
    val totalBeds = MutableLiveData<Int>()
    val occupiedBeds = MutableLiveData<Int>()
    val vacantBeds = MutableLiveData<Int>()

    /* -------- PAYMENTS -------- */
    val monthlyIncome = MutableLiveData<Int>()
    val pendingAmount = MutableLiveData<Int>()

    /* ================= LOAD & SAVE ================= */

    private fun loadFromPrefs() {
        val data = prefs.load()

        ownerName.value = data.ownerName
        businessName.value = data.businessName
        location.value = data.location

        totalBeds.value = data.totalBeds
        occupiedBeds.value = data.occupiedBeds
        vacantBeds.value = data.totalBeds - data.occupiedBeds

        monthlyIncome.value = data.income
        pendingAmount.value = data.pending
    }

    private fun persist() {
        prefs.save(
            name = ownerName.value ?: "",
            business = businessName.value ?: "",
            location = location.value ?: "",
            totalBeds = totalBeds.value ?: 0,
            occupiedBeds = occupiedBeds.value ?: 0,
            income = monthlyIncome.value ?: 0,
            pending = pendingAmount.value ?: 0
        )
    }

    /* ================= UPDATE METHODS ================= */

    fun updateOwnerName(name: String) {
        ownerName.value = name
        persist()
    }

    fun updateBusiness(name: String, city: String) {
        businessName.value = name
        location.value = city
        persist()
    }

    fun updateOccupancy(total: Int, occupied: Int) {
        totalBeds.value = total
        occupiedBeds.value = occupied
        vacantBeds.value = total - occupied
        persist()
    }

    fun updatePayments(income: Int, pending: Int) {
        monthlyIncome.value = income
        pendingAmount.value = pending
        persist()
    }
}
