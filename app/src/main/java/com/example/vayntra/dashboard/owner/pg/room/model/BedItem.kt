package com.example.vayntra.dashboard.owner.pg.room.model

data class BedItem(
    val bedId: String = "B1",
    val bedName: String = "Bed 1",
    var isOccupied: Boolean = true,
    val price: Int = 5000
)

