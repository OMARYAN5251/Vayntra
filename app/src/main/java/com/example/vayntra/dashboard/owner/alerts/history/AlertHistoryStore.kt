package com.example.vayntra.dashboard.owner.alerts.history

import android.content.Context
import com.google.common.reflect.TypeToken
import com.google.gson.Gson

object AlertHistoryStore {

    private const val PREF_NAME = "alert_history_prefs"
    private const val KEY_HISTORY = "alert_history"

    private val gson = Gson()

    // 🔹 Save single alert (latest first)
    fun save(context: Context, item: AlertHistoryItem) {
        val history = getAll(context).toMutableList()
        history.add(0, item)
        saveAll(context, history)
    }

    // 🔹 Get all alerts
    fun getAll(context: Context): List<AlertHistoryItem> {
        val json = prefs(context).getString(KEY_HISTORY, null) ?: return emptyList()

        val type = object : TypeToken<List<AlertHistoryItem>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }

    // 🔹 Clear history
    fun clear(context: Context) {
        prefs(context).edit().remove(KEY_HISTORY).apply()
    }

    // ---------------- PRIVATE HELPERS ----------------

    private fun saveAll(context: Context, list: List<AlertHistoryItem>) {
        val json = gson.toJson(list)
        prefs(context).edit().putString(KEY_HISTORY, json).apply()
    }

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
}
