package com.example.vayntra.dashboard.owner.alerts.history

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.google.android.material.button.MaterialButton

class AlertHistoryFragment :
    Fragment(R.layout.fragment_alert_history) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rv = view.findViewById<RecyclerView>(R.id.rvAlertHistory)
        val btnClear = view.findViewById<MaterialButton>(R.id.btnClearHistory)

        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter =
            AlertHistoryAdapter(AlertHistoryStore.getAll(requireContext()))

        btnClear.setOnClickListener {
            AlertHistoryStore.clear(requireContext())
            rv.adapter =
                AlertHistoryAdapter(emptyList())
        }
    }
}
