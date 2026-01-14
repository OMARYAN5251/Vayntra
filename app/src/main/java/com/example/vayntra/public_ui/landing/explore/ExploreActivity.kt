package com.example.vayntra.public_ui.landing.explore

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.NestedScrollView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.public_ui.landing.explore.adapter.RoomAdapter
import com.example.vayntra.public_ui.landing.explore.model.RoomItem
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.button.MaterialButton
import kotlin.math.abs

class ExploreActivity : AppCompatActivity() {

    private lateinit var roomAdapter: RoomAdapter
    private lateinit var rvRooms: RecyclerView
    private lateinit var emptyState: View
    private lateinit var etSearch: EditText
    private lateinit var nestedScroll: NestedScrollView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_explore)

        // 1. Initialize Root for Window Insets
        val root = findViewById<View>(R.id.root)
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

        // 2. Initialize Views
        etSearch = findViewById(R.id.etSearch)
        rvRooms = findViewById(R.id.rvRooms)
        emptyState = findViewById(R.id.layoutEmptyState)
        nestedScroll = findViewById(R.id.nestedScroll)

        setupHeaderParallax()
        loadRoomData()
        setupSearchFiltering()
        setupResetLogic()
    }

    private fun setupHeaderParallax() {
        val appBar = findViewById<AppBarLayout>(R.id.appBar)
        val tvVibe = findViewById<TextView>(R.id.tvFindVibe)
        val profileAnchor = findViewById<View>(R.id.btnProfile)

        appBar.addOnOffsetChangedListener { appBarLayout, verticalOffset ->
            val totalRange = appBarLayout.totalScrollRange
            if (totalRange == 0) return@addOnOffsetChangedListener
            val percentage = abs(verticalOffset).toFloat() / totalRange
            tvVibe.translationY = -verticalOffset.toFloat() * 0.25f
            tvVibe.alpha = 1f - (percentage * 1.5f)
            profileAnchor.alpha = 1f - (percentage * 1.5f)
        }
    }

    private fun loadRoomData() {
        // High-performance dummy data for initial load
        val rooms = listOf(
            RoomItem("101", "Vayntra Skyline PG", "Hauz Khas, Delhi", "₹8,500", "200m", 2, R.drawable.room_sample),
            RoomItem("102", "The Scholar's Den", "Near IIT Main Gate", "₹7,000", "450m", 5, R.drawable.room_sample),
            RoomItem("103", "Elite Boys Stay", "Sector 15", "₹11,500", "1.1km", 1, R.drawable.room_sample),
            RoomItem("104", "Modern Living Hostel", "Green Park", "₹9,000", "800m", 0, R.drawable.room_sample)
        )

        roomAdapter = RoomAdapter(rooms)
        rvRooms.layoutManager = LinearLayoutManager(this)
        rvRooms.adapter = roomAdapter
        rvRooms.scheduleLayoutAnimation()
    }

    private fun setupSearchFiltering() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Live in-memory filtering for zero-lag response
                roomAdapter.filter(s.toString()) { isEmpty ->
                    if (isEmpty) {
                        rvRooms.visibility = View.GONE
                        emptyState.visibility = View.VISIBLE
                    } else {
                        rvRooms.visibility = View.VISIBLE
                        emptyState.visibility = View.GONE
                    }
                }
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupResetLogic() {
        // Find reset button inside the included layout_empty_explore
        val btnReset = emptyState.findViewById<MaterialButton>(R.id.btnResetFilters)

        btnReset?.setOnClickListener {
            etSearch.setText("") // Triggers TextWatcher to restore all rooms
            etSearch.clearFocus()

            // Smoothly scroll back to top of the 'Vayntra OS' Feed
            nestedScroll.smoothScrollTo(0, 0)
        }
    }
}