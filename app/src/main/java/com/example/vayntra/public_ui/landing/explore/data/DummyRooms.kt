package com.example.vayntra.public_ui.landing.explore.data

import com.example.vayntra.R
import com.example.vayntra.public_ui.landing.explore.model.RoomItem

object DummyRooms {
    fun getRooms(): List<RoomItem> {
        return listOf(
            RoomItem(
                "1",
                "Vayntra Skyline PG",
                "Hauz Khas, Delhi",
                "₹8,500",
                "200m",
                2,                  // bedsAvailable (Int)
                R.drawable.room_sample, // imageRes (Int)
                true                // isVerified (Boolean)
            ),
            RoomItem(
                "2",
                "The Scholar's Den",
                "Near IIT Main Gate",
                "₹7,000",
                "450m",
                5,
                R.drawable.room_sample,
                true
            ),
            RoomItem(
                "3",
                "Elite Boys Stay",
                "Sector 15",
                "₹11,500",
                "1.1km",
                1,
                R.drawable.room_sample,
                false
            )
            // Add more items following this same pattern
        )
    }
}