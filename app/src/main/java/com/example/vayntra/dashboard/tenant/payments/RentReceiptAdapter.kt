package com.example.vayntra.dashboard.tenant.payments

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.payments.model.RentReceipt
import com.example.vayntra.dashboard.tenant.payments.util.PdfUtil

class RentReceiptAdapter(
    private val list: List<RentReceipt>
) : RecyclerView.Adapter<RentReceiptAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val month: TextView = view.findViewById(R.id.tvMonth)
        val amount: TextView = view.findViewById(R.id.tvAmount)
        val paidOn: TextView = view.findViewById(R.id.tvPaidOn)
        val download: TextView = view.findViewById(R.id.btnDownload)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_rent_receipt, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = list[position]

        holder.month.text = item.month
        holder.amount.text = "Amount: ₹${item.amount}"
        holder.paidOn.text = "Paid on: ${item.paidOn}"

        holder.download.setOnClickListener {

            val file = PdfUtil.generateRentReceipt(
                holder.itemView.context,
                item.month,
                item.paidOn,
                item.amount
            )

            Toast.makeText(
                holder.itemView.context,
                "Receipt saved:\n${file.absolutePath}",
                Toast.LENGTH_LONG
            ).show()
        }
    }


    override fun getItemCount() = list.size
}
