package com.example.vayntra.dashboard.owner.pg.room

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.vayntra.dashboard.owner.pg.room.model.BedItem
import com.example.vayntra.dashboard.owner.pg.room.model.RoomItem
import com.example.vayntra.dashboard.owner.shared.OwnerSharedViewModel
import java.util.UUID

class RoomBedViewModel(
    private val ownerStatsViewModel: OwnerSharedViewModel
) : ViewModel() {

    // ---------------- ROOMS STATE ----------------

    private val _rooms = MutableLiveData<List<RoomItem>>()
    val rooms: LiveData<List<RoomItem>> = _rooms

    init {
        // TEMP initial data (replace with backend later)
        _rooms.value = mutableListOf(
            RoomItem(
                roomId = "R1",
                roomName = "Room 101",
                beds = mutableListOf(
                    BedItem(
                        bedId = "B1",
                        bedName = "Bed 1",
                        isOccupied = true,
                        price = 6000
                    ),
                    BedItem(
                        bedId = "B2",
                        bedName = "Bed 2",
                        isOccupied = false,
                        price = 6000
                    )
                )
            )
        )

        // 🔑 Initial occupancy sync
        calculateAndSyncOccupancy()
    }

    // ---------------- OCCUPANCY CALCULATION ----------------

    private fun calculateAndSyncOccupancy() {
        val rooms = _rooms.value ?: return

        val totalBeds = rooms.sumOf { it.beds.size }
        val occupiedBeds = rooms.sumOf { room ->
            room.beds.count { it.isOccupied }
        }

        ownerStatsViewModel.updateOccupancy(
            total = totalBeds,
            occupied = occupiedBeds
        )
    }

    // ➕ Add Bed
    fun addBed(roomId: String, bedName: String, price: Int) {
        val current = _rooms.value?.toMutableList() ?: return
        val room = current.find { it.roomId == roomId } ?: return

        room.beds.add(
            BedItem(
                bedId = UUID.randomUUID().toString(),
                bedName = bedName,
                isOccupied = false,
                price = price
            )
        )

        _rooms.value = current
        calculateAndSyncOccupancy()
    }

    // 🔄 Toggle Bed Occupancy
    fun toggleBed(roomId: String, bedId: String) {
        val current = _rooms.value?.toMutableList() ?: return
        val room = current.find { it.roomId == roomId } ?: return
        val bed = room.beds.find { it.bedId == bedId } ?: return

        bed.isOccupied = !bed.isOccupied
        _rooms.value = current
        calculateAndSyncOccupancy()
    }
}
