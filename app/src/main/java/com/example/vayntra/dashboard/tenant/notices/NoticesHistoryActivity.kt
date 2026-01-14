package com.example.vayntra.dashboard.tenant.notices

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.notices.model.NoticeItem
import com.google.android.material.appbar.MaterialToolbar

class NoticeHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notices_history)

        // Back button
        findViewById<MaterialToolbar>(R.id.topBar)
            .setNavigationOnClickListener { finish() }

        val rv = findViewById<RecyclerView>(R.id.rvNotices)
        rv.layoutManager = LinearLayoutManager(this)

        val data = listOf(
            NoticeItem("Water Supply", "15 Sep 2025", "Water cut from 10AM–2PM"),
            NoticeItem("Electricity", "10 Sep 2025", "Inspection scheduled")
        )

        rv.adapter = NoticeHistoryAdapter(data)
    }
}
