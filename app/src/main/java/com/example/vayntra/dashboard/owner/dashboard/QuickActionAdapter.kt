package com.example.vayntra.dashboard.owner.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.dashboard.model.QuickActionItem

class QuickActionAdapter(
    private val items: List<QuickActionItem>,
    private val onClick: (QuickActionItem) -> Unit
) : RecyclerView.Adapter<QuickActionAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.actionTitle)
        val icon: ImageView = view.findViewById(R.id.actionIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_quick_action, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]

        holder.title.text = item.title

        // 🎯 ICON MAPPING (SAFE & CLEAN)
        holder.icon.setImageResource(
            when (item.title) {
                "Add PG" -> R.drawable.ic_home
                "Add Room" -> R.drawable.ic_bed
                "Requests" -> R.drawable.ic_requests
                "Payments" -> R.drawable.payment
                else -> R.drawable.ic_add_24
            }
        )

        // ✨ PREMIUM MICRO-INTERACTION
        holder.itemView.setOnClickListener { view ->
            view.animate()
                .scaleX(0.94f)
                .scaleY(0.94f)
                .setDuration(90)
                .withEndAction {
                    view.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(90)
                        .start()

                    onClick(item)
                }
                .start()
        }
    }

    override fun getItemCount(): Int = items.size
}
