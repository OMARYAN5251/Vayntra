package com.example.vayntra.dashboard.tenant.requests

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.google.android.material.button.MaterialButton

class TenantRequestsActivity : AppCompatActivity() {

    data class Request(
        val name: String,
        val room: String,
        var status: String = "Pending"
    )

    private val requests = mutableListOf(
        Request("Aman Kumar", "Single Room"),
        Request("Neha Singh", "Double Sharing"),
        Request("Rahul Verma", "Triple Sharing")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tenant_requests)

        val recycler = findViewById<RecyclerView>(R.id.requestsRecycler)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = RequestsAdapter(requests)
    }

    class RequestsAdapter(private val list: List<Request>) :
        RecyclerView.Adapter<RequestsAdapter.VH>() {

        class VH(v: View) : RecyclerView.ViewHolder(v) {
            val name: TextView = v.findViewById(R.id.tvName)
            val details: TextView = v.findViewById(R.id.tvDetails)
            val status: TextView = v.findViewById(R.id.tvStatus)
            val approve: MaterialButton = v.findViewById(R.id.btnApprove)
            val reject: MaterialButton = v.findViewById(R.id.btnReject)
        }

        override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
            val view = LayoutInflater.from(p.context)
                .inflate(R.layout.item_tenant_request, p, false)
            return VH(view)
        }

        override fun getItemCount() = list.size

        override fun onBindViewHolder(h: VH, i: Int) {
            val r = list[i]
            h.name.text = r.name
            h.details.text = "Requested for ${r.room}"
            h.status.text = r.status

            h.approve.setOnClickListener {
                r.status = "Approved"
                notifyItemChanged(i)
            }

            h.reject.setOnClickListener {
                r.status = "Rejected"
                notifyItemChanged(i)
            }
        }
    }
}