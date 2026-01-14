package com.example.vayntra.core.navigation

import android.app.Activity
import android.content.Context
import android.content.Intent
import com.example.vayntra.public_ui.landing.explore.ExploreActivity
import com.example.vayntra.public_ui.landing.explore.RoomDetailActivity

object AppNavigator {

    /**
     * Navigates to the Explore/Home screen where tenants find their 'Vibe'.
     * Optimized for performance by using flags to clear the backstack if needed.
     */
    fun openExplore(context: Context) {
        val intent = Intent(context, ExploreActivity::class.java).apply {
            // Clears the landing page from memory for better performance
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        context.startActivity(intent)
    }

    /**
     * Navigates to specific Room Details (The Source of Truth).
     * Passes data safely using Intents.
     */
    fun openRoomDetails(
        context: Context,
        id: String,
        title: String,
        location: String,
        price: String,
        imageRes: Int
    ) {
        val intent = Intent(context, RoomDetailActivity::class.java).apply {
            putExtra("id", id)
            putExtra("title", title)
            putExtra("location", location)
            putExtra("price", price)
            putExtra("image", imageRes)
        }
        context.startActivity(intent)
    }

    // Future: Add openOwnerDashboard(context: Context) here for Step 5
}