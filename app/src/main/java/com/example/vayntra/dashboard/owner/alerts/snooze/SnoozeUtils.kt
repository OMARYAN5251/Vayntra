package com.example.vayntra.dashboard.owner.alerts.snooze

import android.content.Context

object SnoozeUtils {

    private const val KEY_SNOOZE_UNTIL = "alert_snooze_until"

    fun snoozeFor(context: Context, minutes: Int) {
        val until = System.currentTimeMillis() + minutes * 60 * 1000L
        prefs(context).edit().putLong(KEY_SNOOZE_UNTIL, until).apply()
    }

    fun isSnoozed(context: Context): Boolean {
        val until = prefs(context).getLong(KEY_SNOOZE_UNTIL, 0L)
        return System.currentTimeMillis() < until
    }

    fun clear(context: Context) {
        prefs(context).edit().remove(KEY_SNOOZE_UNTIL).apply()
    }

    private fun prefs(context: Context) =
        context.getSharedPreferences("alert_prefs", Context.MODE_PRIVATE)
}
