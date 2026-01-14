package com.example.vayntra.dashboard.owner.payments

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.payments.model.PaymentItem

class PaymentsAdapter(
    private val onMarkPaid: (String) -> Unit
) : RecyclerView.Adapter<PaymentsAdapter.VH>() {

    private var payments: List<PaymentItem> = emptyList()

    fun submitList(list: List<PaymentItem>) {
        payments = list
        notifyDataSetChanged()
    }

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val amount: TextView = view.findViewById(R.id.tvAmount)
        val status: TextView = view.findViewById(R.id.tvStatus)
        val action: TextView = view.findViewById(R.id.tvAction)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_payment, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val payment = payments[position]

        holder.amount.text = "₹${payment.amount}"
        holder.status.text = if (payment.isPaid) "Paid" else "Pending"

        if (payment.isPaid) {
            holder.action.visibility = View.GONE
        } else {
            holder.action.visibility = View.VISIBLE
            holder.action.text = "Mark Paid"
            holder.action.setOnClickListener {
                onMarkPaid(payment.paymentId)
            }
        }
    }

    override fun getItemCount() = payments.size
}
