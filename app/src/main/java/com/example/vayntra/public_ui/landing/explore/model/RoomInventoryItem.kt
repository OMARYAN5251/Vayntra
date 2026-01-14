package com.example.vayntra.public_ui.landing.explore.model

data class RoomInventoryItem(
    val typeName: String,
    val price: String,
    val bedsAvailable: Int,
    val includes: List<String>
)