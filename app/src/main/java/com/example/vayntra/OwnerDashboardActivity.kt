package com.example.vayntra

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class OwnerDashboardActivity : AppCompatActivity() {

    private lateinit var ownerWelcome: TextView
    private lateinit var addPgBtn: MaterialButton
    private lateinit var ownerPgRecycler: RecyclerView
    private lateinit var pgAdapter: PgAdapter
    private var pgList = mutableListOf<PgItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_owner_dashboard) // your XML file name

        // Initialize Views
        ownerWelcome = findViewById(R.id.ownerWelcome)
        addPgBtn = findViewById(R.id.addPgBtn)
        ownerPgRecycler = findViewById(R.id.ownerPgRecycler)

        // Set Welcome Text (you can fetch owner name dynamically)
        ownerWelcome.text = "Welcome, Owner!"

        // Setup RecyclerView
        pgAdapter = PgAdapter(pgList)
        ownerPgRecycler.layoutManager = LinearLayoutManager(this)
        ownerPgRecycler.adapter = pgAdapter

        // Load sample PG/Rooms (replace with real data from database)
        loadPgList()

        // Add PG/Room button click
        addPgBtn.setOnClickListener {
            // Open AddPGActivity (create a separate activity for adding PG/Room)
            val intent = Intent(this, RoomDetailsActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loadPgList() {
        // Sample Data
        pgList.add(PgItem("Green Valley PG", "5 Rooms", "₹50,000/month"))
        pgList.add(PgItem("Sunrise PG", "8 Rooms", "₹65,000/month"))
        pgList.add(PgItem("Happy Stay PG", "12 Rooms", "₹80,000/month"))

        // Notify adapter
        pgAdapter.notifyDataSetChanged()
    }
}
