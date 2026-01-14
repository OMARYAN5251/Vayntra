package com.example.vayntra.dashboard.tenant.complaints

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.complaints.model.Complaint

class ComplaintHistoryAdapter(
    private val list: List<Complaint>
) : RecyclerView.Adapter<ComplaintHistoryAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val category: TextView = v.findViewById(R.id.tvCategory)
        val desc: TextView = v.findViewById(R.id.tvDesc)
        val status: TextView = v.findViewById(R.id.tvStatus)
        val date: TextView = v.findViewById(R.id.tvDate)
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
        val view = LayoutInflater.from(p.context)
            .inflate(R.layout.item_complaint, p, false)
        return VH(view)
    }

    override fun onBindViewHolder(h: VH, i: Int) {
        val c = list[i]
        h.category.text = c.category
        h.desc.text = c.description
        h.status.text = "Status: ${c.status}"
        h.date.text = "Created: ${c.createdOn}"
    }

    override fun getItemCount() = list.size
}
