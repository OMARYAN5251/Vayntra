package com.example.vayntra.core.session

import android.content.Context

class SessionManager(context: Context) {

    private val prefs =
        context.getSharedPreferences("vayntra_session", Context.MODE_PRIVATE)

    fun isLoggedIn(): Boolean =
        prefs.getBoolean("logged_in", false)

    fun saveLogin() {
        prefs.edit().putBoolean("logged_in", true).apply()
    }
}
