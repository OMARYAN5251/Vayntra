package com.example.vayntra.dashboard.owner.alerts

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Switch
import androidx.fragment.app.Fragment
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.alerts.history.AlertHistoryFragment
import com.google.android.material.button.MaterialButton

class AlertSettingsFragment :
    Fragment(R.layout.fragment_alert_settings) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etOccupancy = view.findViewById<EditText>(R.id.etLowOccupancy)
        val etPending = view.findViewById<EditText>(R.id.etHighPending)
        val switchAlert = view.findViewById<Switch>(R.id.switchAlerts)
        val btnSave = view.findViewById<MaterialButton>(R.id.btnSaveAlerts)
        val btnHistory = view.findViewById<MaterialButton>(R.id.btnAlertHistory)

        // Load saved values
        etOccupancy.setText(
            AlertPreferences.lowOccupancy(requireContext()).toString()
        )
        etPending.setText(
            AlertPreferences.highPending(requireContext()).toString()
        )
        switchAlert.isChecked =
            AlertPreferences.isAlertEnabled(requireContext())

        // 💾 Save settings
        btnSave.setOnClickListener {
            AlertPreferences.saveLowOccupancy(
                requireContext(),
                etOccupancy.text.toString().toInt()
            )

            AlertPreferences.saveHighPending(
                requireContext(),
                etPending.text.toString().toInt()
            )

            AlertPreferences.saveAlertEnabled(
                requireContext(),
                switchAlert.isChecked
            )

            requireActivity().onBackPressed()
        }

        // 📜 OPEN ALERT HISTORY SCREEN (THIS IS YOUR CODE)
        btnHistory.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(
                    R.id.ownerFragmentContainer,
                    AlertHistoryFragment()
                )
                .addToBackStack(null)
                .commit()
        }
    }
}
