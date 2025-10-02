package com.example.vayntra

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Button
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class ProfileActivity : AppCompatActivity() {

    private lateinit var backButton: ImageView
    private lateinit var avatarImage: ImageView
    private lateinit var userName: TextView
    private lateinit var userEmail: TextView
    private lateinit var phoneInput: TextInputEditText
    private lateinit var addressInput: TextInputEditText
    private lateinit var saveButton: Button
    private lateinit var logoutButton: Button
    private lateinit var profileFormScrollView: ScrollView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize views
        try {
            backButton = findViewById(R.id.backButton) // Assumes this exists in your XML
            avatarImage = findViewById(R.id.avatarImage)
            userName = findViewById(R.id.userName)
            userEmail = findViewById(R.id.userEmail)
            phoneInput = findViewById(R.id.phoneInput)
            addressInput = findViewById(R.id.addressInput)
            saveButton = findViewById(R.id.saveButton)
            logoutButton = findViewById(R.id.logoutButton)
            profileFormScrollView = findViewById(R.id.profileFormScrollView) // Assumes a ScrollView with this ID
        } catch (e: Exception) {
            // Log or handle the error gracefully if a view is not found
            // This prevents a crash if the XML is slightly different
            Toast.makeText(this, "Error: View not found. Check your XML IDs.", Toast.LENGTH_LONG).show()
        }

        // Set up listeners for buttons
        setupListeners()

        // Run the entry animation
        runEnterAnimation()
    }

    private fun setupListeners() {
        backButton.setOnClickListener {
            finish() // Navigate back to the previous activity using the more direct method
        }

        saveButton.setOnClickListener {
            saveProfile()
        }

        logoutButton.setOnClickListener {
            logout()
        }
    }

    private fun saveProfile() {
        val phone = phoneInput.text.toString().trim()
        val address = addressInput.text.toString().trim()

        if (phone.isEmpty() || !isValidPhoneNumber(phone)) {
            Toast.makeText(this, "Please enter a valid phone number.", Toast.LENGTH_SHORT).show()
            return
        }

        // Here, you would implement the logic to save the data to a database
        // For example:
        // viewModel.saveUserProfile(phone, address)

        Toast.makeText(this, "Profile saved successfully!", Toast.LENGTH_SHORT).show()
    }

    private fun logout() {
        // Here, you would implement your logout logic (e.g., clear authentication token)
        Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show()

        // Navigate to the login/splash screen
        val intent = Intent(this, LoginActivity::class.java) // Replace LoginActivity with your actual login screen
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    private fun isValidPhoneNumber(phone: String): Boolean {
        // A simple check for a 10-digit number. Can be more robust with regex.
        return phone.length == 10 && phone.all { it.isDigit() }
    }

    private fun runEnterAnimation() {
        // Create an animator set to play animations together or sequentially
        val animatorSet = AnimatorSet()

        // Animate the avatar image with a scale and fade-in effect
        val avatarScaleX = ObjectAnimator.ofFloat(avatarImage, "scaleX", 0.5f, 1f)
        val avatarScaleY = ObjectAnimator.ofFloat(avatarImage, "scaleY", 0.5f, 1f)
        val avatarAlpha = ObjectAnimator.ofFloat(avatarImage, "alpha", 0f, 1f)

        // Animate the header text with a fade-in and slide-up effect
        val userNameAnimator = ObjectAnimator.ofFloat(userName, "alpha", 0f, 1f).apply {
            startDelay = 200 // Slight delay after avatar
            duration = 500
        }
        val userEmailAnimator = ObjectAnimator.ofFloat(userEmail, "alpha", 0f, 1f).apply {
            startDelay = 300
            duration = 500
        }

        // Animate the main form content to fade in and slide up
        val formAnimator = ObjectAnimator.ofFloat(profileFormScrollView, "alpha", 0f, 1f).apply {
            duration = 800
        }
        val formTranslationY = ObjectAnimator.ofFloat(profileFormScrollView, "translationY", 100f, 0f).apply {
            duration = 800
        }

        // Play the animations
        animatorSet.playTogether(
            avatarScaleX,
            avatarScaleY,
            avatarAlpha,
            userNameAnimator,
            userEmailAnimator,
            formAnimator,
            formTranslationY
        )
        animatorSet.interpolator = AccelerateDecelerateInterpolator()
        animatorSet.start()
    }
}
