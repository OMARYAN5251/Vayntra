package com.example.vayntra.dashboard.owner.alerts

import android.content.Context
import androidx.lifecycle.LifecycleOwner
import com.example.vayntra.dashboard.owner.alerts.snooze.SnoozeUtils
import com.example.vayntra.dashboard.owner.shared.OwnerSharedViewModel

/**
 * SmartAlertObserver
 * ------------------
 * Observes OwnerStatsViewModel and triggers notifications
 * based on dynamic alert rules (AlertPreferences),
 * while respecting Snooze state.
 *
 * This class does NOT calculate data.
 * It only reacts to state changes.
 */
class SmartAlertObserver(
    private val context: Context,
    private val statsVM: OwnerSharedViewModel,
    lifecycleOwner: LifecycleOwner
) {

    init {

        // 🛏️ LOW OCCUPANCY ALERT
        statsVM.totalBeds.observe(lifecycleOwner) {
            checkOccupancy()
        }

        statsVM.occupiedBeds.observe(lifecycleOwner) {
            checkOccupancy()
        }

        // 💰 HIGH PENDING PAYMENT ALERT
        statsVM.pendingAmount.observe(lifecycleOwner) { pending ->

            // 🔕 Alerts globally disabled
            if (!AlertRules.isEnabled(context)) return@observe

            // ⏸ Alerts snoozed
            if (SnoozeUtils.isSnoozed(context)) return@observe

            val threshold = AlertRules.highPendingAmount(context)

            if (pending >= threshold) {
                NotificationHelper.show(
                    context,
                    "High Pending Payments",
                    "₹$pending pending from tenants"
                )
            }
        }
    }

    // ---------------- OCCUPANCY CHECK ----------------

    private fun checkOccupancy() {

        // 🔕 Alerts disabled
        if (!AlertRules.isEnabled(context)) return

        // ⏸ Alerts snoozed
        if (SnoozeUtils.isSnoozed(context)) return

        val total = statsVM.totalBeds.value ?: return
        val occupied = statsVM.occupiedBeds.value ?: return

        if (total == 0) return

        val percent = (occupied * 100) / total
        val threshold = AlertRules.lowOccupancyPercent(context)

        if (percent < threshold) {
            NotificationHelper.show(
                context,
                "Low Occupancy Alert",
                "Occupancy dropped to $percent%"
            )
        }
    }
}
