package com.example.vayntra.dashboard.owner.inventory

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.inventory.model.RoomConfig
import com.example.vayntra.databinding.ItemRoomConfigBinding

class RoomConfigAdapter(
    private val rooms: List<RoomConfig>,
    private val onImagePickClick: (Int) -> Unit // 🔥 Callback for Activity
) : RecyclerView.Adapter<RoomConfigAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemRoomConfigBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRoomConfigBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val room = rooms[position]

        holder.binding.apply {
            // 1. Text Data Display
            tvRoomLabel.text = "Room ${room.roomNumber}" // Label for owner
            etRoomPrice.setText(room.price)

            // 2. Image Handling
            if (room.roomImageUri != null) {
                ivRoomImage.setImageURI(Uri.parse(room.roomImageUri))
            } else {
                ivRoomImage.setImageResource(R.drawable.ic_add_a_photo) // Default placeholder
            }

            // Click to pick image
            cardRoomImage.setOnClickListener { onImagePickClick(position) }

            // 3. Accuracy Switches (Washroom & Balcony)
            chipWashroom.isChecked = room.hasWashroom
            chipBalcony.isChecked = room.hasBalcony

            chipWashroom.setOnCheckedChangeListener { _, isChecked ->
                room.hasWashroom = isChecked
            }
            chipBalcony.setOnCheckedChangeListener { _, isChecked ->
                room.hasBalcony = isChecked
            }

            // 4. Rent Update
            etRoomPrice.doAfterTextChanged {
                room.price = it.toString()
            }

            // 5. Sharing Display (Non-editable inside list to avoid mess)
            tvSharingType.text = "${room.sharing} Sharing"
        }
    }

    override fun getItemCount() = rooms.size
}