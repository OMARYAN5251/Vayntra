package com.example.vayntra.dashboard.owner.inventory.model
import java.io.Serializable

data class RoomConfig(
    var roomNumber: String,
    var sharing: String,
    var price: String,
    var roomImageUri: String? = null, // Path for individual room photo
    var hasWashroom: Boolean = false,
    var hasBalcony: Boolean = false
) : Serializable