package com.example.vayntra.dashboard.owner.inventory

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.vayntra.databinding.ActivityFacilitiesBinding
import com.example.vayntra.dashboard.owner.inventory.model.RoomConfig
import com.google.android.material.chip.Chip

class FacilitiesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFacilitiesBinding
    private var receivedRooms = ArrayList<RoomConfig>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFacilitiesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar Setup
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Receive Data from AddRoomsActivity
        receivedRooms = intent.getSerializableExtra("ROOM_DATA") as? ArrayList<RoomConfig> ?: arrayListOf()

        binding.btnSaveFacilities.setOnClickListener {
            // Confirm Haptic Feedback
            it.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
            saveAndFinish()
        }
    }

    private fun saveAndFinish() {
        val selectedAmenities = mutableListOf<String>()

        // Loop through ChipGroup to get selected items
        for (i in 0 until binding.chipGroupFacilities.childCount) {
            val chip = binding.chipGroupFacilities.getChildAt(i) as Chip
            if (chip.isChecked) {
                selectedAmenities.add(chip.text.toString())
            }
        }

        if (selectedAmenities.isEmpty()) {
            Toast.makeText(this, "Please select at least one amenity", Toast.LENGTH_SHORT).show()
            return
        }

        // TODO: Save 'receivedRooms' and 'selectedAmenities' to Firebase/Database

        Toast.makeText(this, "Vayntra PG is now Live!", Toast.LENGTH_LONG).show()

        // Clear activity stack and return to Dashboard
        finishAffinity()
    }
}