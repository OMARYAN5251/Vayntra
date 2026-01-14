package com.example.vayntra.dashboard.owner.alerts

import android.content.Context

object AlertPreferences {

    private const val PREF_NAME = "alert_prefs"

    private const val KEY_LOW_OCCUPANCY = "low_occupancy"
    private const val KEY_HIGH_PENDING = "high_pending"
    private const val KEY_ALERT_ENABLED = "alerts_enabled"

    fun saveLowOccupancy(context: Context, value: Int) {
        prefs(context).edit().putInt(KEY_LOW_OCCUPANCY, value).apply()
    }

    fun saveHighPending(context: Context, value: Int) {
        prefs(context).edit().putInt(KEY_HIGH_PENDING, value).apply()
    }

    fun saveAlertEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_ALERT_ENABLED, enabled).apply()
    }

    fun lowOccupancy(context: Context): Int =
        prefs(context).getInt(KEY_LOW_OCCUPANCY, 60)

    fun highPending(context: Context): Int =
        prefs(context).getInt(KEY_HIGH_PENDING, 20000)

    fun isAlertEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_ALERT_ENABLED, true)

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
}
