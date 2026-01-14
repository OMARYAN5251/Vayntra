package com.example.vayntra.dashboard.tenant.payments

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.payments.model.RentReceipt

class RentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rent_history)

        val recyclerView = findViewById<RecyclerView>(R.id.rvRent)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // ✅ ONLY 3 PARAMETERS (month, paidOn, amount)
        val receipts = listOf(
            RentReceipt("January 2025", "5 Jan 2025", 6000),
            RentReceipt("February 2025", "5 Feb 2025", 6000),
            RentReceipt("March 2025", "5 Mar 2025", 6000)
        )

        recyclerView.adapter = RentReceiptAdapter(receipts)
    }
}
