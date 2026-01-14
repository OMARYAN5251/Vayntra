package com.example.vayntra.dashboard.tenant.complaints

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.complaints.repo.ComplaintRepository

class ComplaintHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_complaint_history)

        val rv = findViewById<RecyclerView>(R.id.rvComplaints)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = ComplaintHistoryAdapter(
            ComplaintRepository.getComplaints()
        )
    }
}
