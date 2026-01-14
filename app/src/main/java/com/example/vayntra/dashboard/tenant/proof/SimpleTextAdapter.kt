package com.example.vayntra.dashboard.tenant.proof

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SimpleTextAdapter(
    private val items: List<String>
) : RecyclerView.Adapter<SimpleTextAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val text: TextView = v.findViewById(android.R.id.text1)
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
        return VH(
            LayoutInflater.from(p.context)
                .inflate(android.R.layout.simple_list_item_1, p, false)
        )
    }

    override fun onBindViewHolder(h: VH, i: Int) {
        h.text.text = items[i]
    }

    override fun getItemCount() = items.size
}
