package com.example.vayntra.dashboard.owner.pg.room

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.pg.room.model.BedItem

class BedAdapter(
    private val beds: List<BedItem>,
    private val onBedClick: (String) -> Unit
) : RecyclerView.Adapter<BedAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val bedName: TextView = view.findViewById(R.id.tvBedName)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val status: TextView = view.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_bed, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val bed = beds[position]

        holder.bedName.text = bed.bedName
        holder.price.text = "₹${bed.price}"
        holder.status.text = if (bed.isOccupied) "Occupied" else "Available"

        holder.status.setTextColor(
            if (bed.isOccupied) 0xFFD32F2F.toInt() else 0xFF388E3C.toInt()
        )

        holder.itemView.setOnClickListener {
            onBedClick(bed.bedId)
        }
    }

    override fun getItemCount() = beds.size
}
