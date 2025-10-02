package com.example.vayntra

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PgAdapter(private var pgList: List<PgItem>) : RecyclerView.Adapter<PgAdapter.PgViewHolder>() {

    inner class PgViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val pgName: TextView = itemView.findViewById(R.id.pgName)
        val pgAddress: TextView = itemView.findViewById(R.id.pgAddress)
        val pgRent: TextView = itemView.findViewById(R.id.pgRent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PgViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pg, parent, false)
        return PgViewHolder(view)
    }

    override fun onBindViewHolder(holder: PgViewHolder, position: Int) {
        val item = pgList[position]
        holder.pgName.text = item.name
        holder.pgAddress.text = item.rooms      // use 'rooms' instead of 'address'
        holder.pgRent.text = item.price         // use 'price' instead of 'rent'
    }


    override fun getItemCount(): Int = pgList.size

    fun updateList(newList: List<PgItem>) {
        pgList = newList
        notifyDataSetChanged()
    }
}
