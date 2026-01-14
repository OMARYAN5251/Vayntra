package com.example.vayntra.public_ui.landing.explore.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.public_ui.landing.explore.RoomDetailActivity
import com.example.vayntra.public_ui.landing.explore.model.RoomItem
import com.google.android.material.chip.Chip

class RoomAdapter(
    private var rooms: List<RoomItem>
) : RecyclerView.Adapter<RoomAdapter.RoomVH>() {

    // Preserve the original data for filtering
    private var fullList: List<RoomItem> = rooms
    private var displayList: List<RoomItem> = rooms

    inner class RoomVH(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgRoom)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val location: TextView = view.findViewById(R.id.tvLocation)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val distance: TextView = view.findViewById(R.id.tvDistance)
        val chipStatus: Chip? = view.findViewById(R.id.chipLiveStatus)
    }

    // High-performance filtering logic
    fun filter(query: String, onResult: (Boolean) -> Unit) {
        displayList = if (query.isEmpty()) {
            fullList
        } else {
            fullList.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.location.contains(query, ignoreCase = true)
            }
        }
        notifyDataSetChanged()
        onResult(displayList.isEmpty()) // Callback to toggle Empty State
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoomVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_room_card, parent, false)
        return RoomVH(view)
    }

    override fun onBindViewHolder(holder: RoomVH, position: Int) {
        val room = displayList[position]

        holder.img.setImageResource(room.imageRes)
        holder.title.text = room.title
        holder.location.text = room.location
        holder.price.text = room.price
        holder.distance.text = room.distance

        holder.chipStatus?.text = if (room.bedsAvailable > 0)
            "${room.bedsAvailable} Beds Left" else "Fully Occupied"

        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, RoomDetailActivity::class.java).apply {
                putExtra("image", room.imageRes)
                putExtra("title", room.title)
                putExtra("location", room.location)
                putExtra("price", room.price)
                putExtra("beds", room.bedsAvailable)
            }
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount() = displayList.size
}