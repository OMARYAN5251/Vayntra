package com.example.vayntra.dashboard.owner.inventory

import android.content.Intent
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.vayntra.dashboard.owner.inventory.model.RoomConfig
import com.example.vayntra.databinding.ActivityAddRoomsBinding

class AddRoomsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddRoomsBinding
    private val roomList = mutableListOf<RoomConfig>()
    private lateinit var adapter: RoomConfigAdapter
    private var currentPickPosition: Int = -1

    // 📷 Image Picker for specific rooms
    private val pickRoomImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null && currentPickPosition != -1) {
            roomList[currentPickPosition].roomImageUri = uri.toString()
            adapter.notifyItemChanged(currentPickPosition)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddRoomsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupSharingDropdown()
        setupRecyclerView()

        binding.btnGenerate.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            generateRooms()
        }

        binding.btnFinalize.setOnClickListener {
            if (roomList.isNotEmpty()) {
                val intent = Intent(this, FacilitiesActivity::class.java).apply {
                    putExtra("ROOM_DATA", ArrayList(roomList))
                    putExtra("PG_NAME", intent.getStringExtra("PG_NAME"))
                }
                startActivity(intent)
            } else {
                Toast.makeText(this, "Generate rooms first", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupRecyclerView() {
        // 🔥 Fix: Passing the callback here
        adapter = RoomConfigAdapter(roomList) { position ->
            currentPickPosition = position
            pickRoomImage.launch("image/*")
        }
        binding.rvRoomConfigs.layoutManager = LinearLayoutManager(this)
        binding.rvRoomConfigs.adapter = adapter
    }

    private fun setupSharingDropdown() {
        val sharingOptions = arrayOf("Single", "Double", "Triple", "Four")
        val arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, sharingOptions)
        binding.spinnerDefaultSharing.setAdapter(arrayAdapter)
    }

    private fun generateRooms() {
        val startStr = binding.etStartRange.text.toString()
        val endStr = binding.etEndRange.text.toString()
        if (startStr.isNotEmpty() && endStr.isNotEmpty()) {
            roomList.clear()
            for (i in startStr.toInt()..endStr.toInt()) {
                roomList.add(
                    RoomConfig(
                        i.toString(),
                        binding.spinnerDefaultSharing.text.toString(),
                        binding.etDefaultPrice.text.toString()
                    )
                )
            }
            adapter.notifyDataSetChanged()
        }
    }
}