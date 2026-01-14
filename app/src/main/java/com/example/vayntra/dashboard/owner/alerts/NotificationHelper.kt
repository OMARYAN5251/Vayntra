package com.example.vayntra.dashboard.owner.alerts

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.alerts.history.AlertHistoryItem
import com.example.vayntra.dashboard.owner.alerts.history.AlertHistoryStore

object NotificationHelper {

    private const val CHANNEL_ID = "vayntra_alerts"

    fun show(
        context: Context,
        title: String,
        message: String
    ) {

        // 🔔 SAVE ALERT TO HISTORY (FIRST)
        AlertHistoryStore.save(
            context,
            AlertHistoryItem(
                title = title,
                message = message,
                timestamp = System.currentTimeMillis()
            )
        )

        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE)
                    as NotificationManager

        // Android 8+ notification channel
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Vayntra Alerts",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        manager.notify(
            System.currentTimeMillis().toInt(),
            notification
        )
    }
}
