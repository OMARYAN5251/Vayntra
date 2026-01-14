package com.example.vayntra.dashboard.owner.inventory

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.vayntra.databinding.ActivityAddPgBinding

class AddPgActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddPgBinding
    private var pgImageUri: Uri? = null

    // 📷 Image Picker logic
    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            pgImageUri = uri
            binding.ivPgMainImage.setImageURI(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPgBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Trigger picker on card click
        binding.cardImagePicker.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnNext.setOnClickListener {
            val name = binding.etPgName.text.toString().trim()
            val address = binding.etAddress.text.toString().trim()

            if (name.isEmpty() || address.isEmpty() || pgImageUri == null) {
                Toast.makeText(this, "Please fill all details and upload a photo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

            // Pass basic details to the next step
            val intent = Intent(this, AddRoomsActivity::class.java).apply {
                putExtra("PG_NAME", name)
                putExtra("PG_ADDRESS", address)
                putExtra("PG_IMAGE", pgImageUri.toString())
            }
            startActivity(intent)
        }
    }
}