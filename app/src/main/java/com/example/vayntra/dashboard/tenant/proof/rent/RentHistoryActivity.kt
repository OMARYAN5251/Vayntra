package com.example.vayntra.dashboard.tenant.proof.rent

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.proof.rent.model.RentRecord

class RentHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rent_history)

        val data = listOf(
            RentRecord("Jan 2025", 6000, "05 Jan 2025"),
            RentRecord("Feb 2025", 6000, "05 Feb 2025")
        )

        val rv = findViewById<RecyclerView>(R.id.rvRent)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = RentHistoryAdapter(data)
    }
}
