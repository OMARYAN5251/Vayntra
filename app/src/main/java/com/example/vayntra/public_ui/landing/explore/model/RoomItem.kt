package com.example.vayntra.public_ui.landing.explore.model

data class RoomItem(
    val id: String,
    val title: String,
    val location: String,
    val price: String,
    val distance: String,
    val bedsAvailable: Int,
    val imageRes: Int,         // Image is the 7th parameter
    val isVerified: Boolean = true // Boolean is the 8th parameter
)