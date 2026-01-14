package com.example.vayntra.dashboard.owner.pg.room.model

data class RoomItem(
    val roomId: String,
    val roomName: String,
    val beds: MutableList<BedItem>,
    var isExpanded: Boolean = false
)
