package com.example.vayntra.dashboard.owner.pg.room

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.pg.room.model.RoomItem

class RoomAdapter(
    private val onAddBed: (String) -> Unit,
    private val onToggleBed: (String, String) -> Unit
) : RecyclerView.Adapter<RoomAdapter.VH>() {

    private var rooms: List<RoomItem> = emptyList()

    fun submitList(list: List<RoomItem>) {
        rooms = list
        notifyDataSetChanged()
    }

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val roomName: TextView = view.findViewById(R.id.tvRoomName)
        val toggle: TextView = view.findViewById(R.id.tvToggle)
        val addBed: TextView = view.findViewById(R.id.tvAddBed)
        val header: View = view.findViewById(R.id.roomHeader)
        val bedsRv: RecyclerView = view.findViewById(R.id.rvBeds)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_room, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val room = rooms[position]

        holder.roomName.text = room.roomName
        holder.toggle.text = if (room.isExpanded) "▲" else "▼"

        holder.bedsRv.layoutManager =
            LinearLayoutManager(holder.itemView.context)

        holder.bedsRv.adapter =
            BedAdapter(room.beds) { bedId ->
                onToggleBed(room.roomId, bedId)
            }

        holder.bedsRv.visibility =
            if (room.isExpanded) View.VISIBLE else View.GONE

        holder.header.setOnClickListener {
            room.isExpanded = !room.isExpanded
            notifyItemChanged(position)
        }

        holder.addBed.setOnClickListener {
            onAddBed(room.roomId)
        }
    }

    override fun getItemCount() = rooms.size
}
