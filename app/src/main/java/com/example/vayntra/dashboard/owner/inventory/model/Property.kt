package com.example.vayntra.dashboard.owner.inventory.model

data class Property(
    val pgName: String = "",
    val address: String = "",
    val type: String = "", // Boys, Girls, Co-living
    val rooms: List<RoomConfig> = listOf(),
    val ownerId: String = "",
    val createdAt: Long = System.currentTimeMillis()
)