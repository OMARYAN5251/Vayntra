package com.example.vayntra.dashboard.owner.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.dashboard.model.PgPreviewItem

class PgPreviewAdapter(
    private val items: List<PgPreviewItem>,
    private val onClick: (PgPreviewItem) -> Unit
) : RecyclerView.Adapter<PgPreviewAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvPgName)
        val status: TextView = view.findViewById(R.id.tvPgStatus)
        val progress: ProgressBar = view.findViewById(R.id.progressOccupancy)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pg_preview, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val pg = items[position]

        holder.name.text = pg.name
        holder.status.text = pg.occupancyText
        holder.progress.progress = pg.occupancyPercent

        val colorRes = when {
            pg.occupancyPercent >= 75 -> R.color.green
            pg.occupancyPercent >= 40 -> R.color.orange
            else -> R.color.red
        }

        holder.progress.progressTintList =
            holder.itemView.context.getColorStateList(colorRes)

        holder.itemView.setOnClickListener {
            onClick(pg)
        }
    }

    override fun getItemCount(): Int = items.size
}
