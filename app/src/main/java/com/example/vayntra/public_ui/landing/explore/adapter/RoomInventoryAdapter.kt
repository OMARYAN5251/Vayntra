package com.example.vayntra.public_ui.landing.explore.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.public_ui.landing.explore.model.RoomInventoryItem

class RoomInventoryAdapter(
    private val inventory: List<RoomInventoryItem>
) : RecyclerView.Adapter<RoomInventoryAdapter.InventoryVH>() {

    class InventoryVH(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvRoomTypeName)
        val tvPrice: TextView = view.findViewById(R.id.tvRoomPrice)
        val tvStatus: TextView = view.findViewById(R.id.tvBedStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InventoryVH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_room_type, parent, false)
        return InventoryVH(v)
    }

    override fun onBindViewHolder(holder: InventoryVH, position: Int) {
        val item = inventory[position]
        holder.tvName.text = item.typeName
        holder.tvPrice.text = "₹${item.price}/mo"

        // Vayntra OS: Smart Status Logic
        if (item.bedsAvailable > 0) {
            holder.tvStatus.text = "🟢 ${item.bedsAvailable} Bed Available"
            holder.tvStatus.setTextColor(android.graphics.Color.parseColor("#16A34A"))
        } else {
            holder.tvStatus.text = "🔴 Fully Occupied"
            holder.tvStatus.setTextColor(android.graphics.Color.parseColor("#DC2626"))
        }
    }

    override fun getItemCount() = inventory.size
}