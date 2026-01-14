package com.example.vayntra.dashboard.tenant.proof.rent

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.proof.rent.model.RentRecord

class RentHistoryAdapter(
    private val list: List<RentRecord>
) : RecyclerView.Adapter<RentHistoryAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val month: TextView = v.findViewById(R.id.tvMonth)
        val amount: TextView = v.findViewById(R.id.tvAmount)
        val paidOn: TextView = v.findViewById(R.id.tvPaidOn)
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
        val view = LayoutInflater.from(p.context)
            .inflate(R.layout.item_rent, p, false)
        return VH(view)
    }

    override fun onBindViewHolder(h: VH, i: Int) {
        val r = list[i]
        h.month.text = "Month: ${r.month}"
        h.amount.text = "Amount: ₹${r.amount}"
        h.paidOn.text = "Paid on: ${r.paidOn}"
    }

    override fun getItemCount() = list.size
}
