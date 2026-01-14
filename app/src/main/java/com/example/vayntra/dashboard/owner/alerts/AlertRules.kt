package com.example.vayntra.dashboard.owner.alerts

import android.content.Context

object AlertRules {

    fun lowOccupancyPercent(context: Context): Int =
        AlertPreferences.lowOccupancy(context)

    fun highPendingAmount(context: Context): Int =
        AlertPreferences.highPending(context)

    fun isEnabled(context: Context): Boolean =
        AlertPreferences.isAlertEnabled(context)
}
