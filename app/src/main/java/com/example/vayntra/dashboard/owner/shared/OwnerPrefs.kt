package com.example.vayntra.dashboard.owner.shared

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

data class OwnerData(
    val ownerName: String,
    val businessName: String,
    val location: String,
    val totalBeds: Int,
    val occupiedBeds: Int,
    val income: Int,
    val pending: Int
)

class OwnerPrefs(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("owner_prefs", Context.MODE_PRIVATE)

    fun load(): OwnerData {
        return OwnerData(
            ownerName = prefs.getString("ownerName", "Shubham Kumar") ?: "",
            businessName = prefs.getString("businessName", "Vayntra PG Group") ?: "",
            location = prefs.getString("location", "Delhi / Noida") ?: "",
            totalBeds = prefs.getInt("totalBeds", 24),
            occupiedBeds = prefs.getInt("occupiedBeds", 18),
            income = prefs.getInt("income", 125000),
            pending = prefs.getInt("pending", 18000)
        )
    }

    fun save(
        name: String,
        business: String,
        location: String,
        totalBeds: Int,
        occupiedBeds: Int,
        income: Int,
        pending: Int
    ) {
        prefs.edit {
            putString("ownerName", name)
                .putString("businessName", business)
                .putString("location", location)
                .putInt("totalBeds", totalBeds)
                .putInt("occupiedBeds", occupiedBeds)
                .putInt("income", income)
                .putInt("pending", pending)
        }
    }
}
