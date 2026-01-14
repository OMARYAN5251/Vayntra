package com.example.vayntra.viewmodel

import android.net.Uri
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SignupViewModel : ViewModel() {
    // Previous steps
    val accountType = MutableLiveData<String>()
    val fullName = MutableLiveData<String>()
    val phone = MutableLiveData<String>()
    val email = MutableLiveData<String>()
    val profileImageUri = MutableLiveData<Uri?>()

    // Step 3: Security
    val password = MutableLiveData<String>()

    // Step 4: Tenant Details (Fixes the Unresolved Reference)
    val tenantCity = MutableLiveData<String>()
    val moveInDate = MutableLiveData<String>() // 🔹 Required for moveInDate.value = date
    val budgetMin = MutableLiveData<Float>()
    val budgetMax = MutableLiveData<Float>()

    // Step 4: Owner Details
    val propertyName = MutableLiveData<String>()
    val propertyAddress = MutableLiveData<String>()
    val propertyType = MutableLiveData<String>()
}