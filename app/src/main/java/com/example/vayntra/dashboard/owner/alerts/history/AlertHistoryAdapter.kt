package com.example.vayntra.dashboard.owner.alerts.history

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import java.text.SimpleDateFormat
import java.util.*

class AlertHistoryAdapter(
    private val items: List<AlertHistoryItem>
) : RecyclerView.Adapter<AlertHistoryAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvTitle)
        val message: TextView = view.findViewById(R.id.tvMessage)
        val time: TextView = view.findViewById(R.id.tvTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_alert_history, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]

        holder.title.text = item.title
        holder.message.text = item.message

        val sdf = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
        holder.time.text = sdf.format(Date(item.timestamp))
    }

    override fun getItemCount() = items.size
}
