package com.example.vayntra

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import java.util.*

class RoomDetailsActivity : AppCompatActivity() {

    private lateinit var roomNameInput: TextInputEditText
    private lateinit var roomTypeDropdown: AutoCompleteTextView
    private lateinit var rentInput: TextInputEditText
    private lateinit var capacityInput: TextInputEditText
    private lateinit var acGroup: RadioGroup
    private lateinit var availabilitySwitch: SwitchMaterial
    private lateinit var roomImage: ImageView
    private lateinit var uploadImageBtn: MaterialButton
    private lateinit var saveRoomBtn: MaterialButton

    private var imageUri: Uri? = null
    private val PICK_IMAGE_REQUEST = 1001

    private val db = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_room_details)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize views
        roomNameInput = findViewById(R.id.roomNameInput)
        roomTypeDropdown = findViewById(R.id.roomTypeDropdown)
        rentInput = findViewById(R.id.rentInput)
        capacityInput = findViewById(R.id.capacityInput)
        acGroup = findViewById(R.id.acGroup)
        availabilitySwitch = findViewById(R.id.availabilitySwitch)
        roomImage = findViewById(R.id.roomImage)
        uploadImageBtn = findViewById(R.id.uploadImageBtn)
        saveRoomBtn = findViewById(R.id.saveRoomBtn)

        // Setup dropdown options
        val roomTypes = listOf("Single Seater", "Double Seater", "Triple Seater", "Dormitory")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, roomTypes)
        roomTypeDropdown.setAdapter(adapter)

        // Upload Image Button
        uploadImageBtn.setOnClickListener {
            openGallery()
        }

        // Save Room Button
        saveRoomBtn.setOnClickListener {
            saveRoomDetails()
        }
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "image/*"
        startActivityForResult(intent, PICK_IMAGE_REQUEST)
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK) {
            imageUri = data?.data
            roomImage.setImageURI(imageUri)
        }
    }

    private fun saveRoomDetails() {
        val roomName = roomNameInput.text.toString().trim()
        val roomType = roomTypeDropdown.text.toString().trim()
        val rent = rentInput.text.toString().trim()
        val capacity = capacityInput.text.toString().trim()
        val acSelectedId = acGroup.checkedRadioButtonId
        val acType = if (acSelectedId != -1) findViewById<RadioButton>(acSelectedId).text.toString() else ""
        val isAvailable = availabilitySwitch.isChecked

        if (roomName.isEmpty() || roomType.isEmpty() || rent.isEmpty() || capacity.isEmpty() || acType.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (imageUri == null) {
            Toast.makeText(this, "Please upload a room image", Toast.LENGTH_SHORT).show()
            return
        }

        // Upload image to Firebase Storage
        val fileName = "rooms/${UUID.randomUUID()}.jpg"
        val storageRef = storage.reference.child(fileName)

        storageRef.putFile(imageUri!!)
            .addOnSuccessListener {
                storageRef.downloadUrl.addOnSuccessListener { uri ->
                    val roomData = hashMapOf(
                        "roomName" to roomName,
                        "roomType" to roomType,
                        "rent" to rent.toInt(),
                        "capacity" to capacity.toInt(),
                        "acType" to acType,
                        "isAvailable" to isAvailable,
                        "imageUrl" to uri.toString()
                    )

                    db.collection("rooms").add(roomData)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Room details saved!", Toast.LENGTH_SHORT).show()
                            clearFields()
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Image upload failed", Toast.LENGTH_SHORT).show()
            }
    }

    private fun clearFields() {
        roomNameInput.setText("")
        roomTypeDropdown.setText("")
        rentInput.setText("")
        capacityInput.setText("")
        acGroup.clearCheck()
        availabilitySwitch.isChecked = false
        roomImage.setImageResource(R.drawable.outline_image_24)
        imageUri = null
    }
}
