package com.example.vayntra.common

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
import com.example.vayntra.R
import com.example.vayntra.core.auth.LoginActivity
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

        bindViews()
        setupListeners()
        runEnterAnimation()
    }

    // ---------------- VIEW BINDING ----------------

    private fun bindViews() {
        backButton = findViewById(R.id.backButton)
        avatarImage = findViewById(R.id.avatarImage)
        userName = findViewById(R.id.userName)
        userEmail = findViewById(R.id.userEmail)
        phoneInput = findViewById(R.id.phoneInput)
        addressInput = findViewById(R.id.addressInput)
        saveButton = findViewById(R.id.saveButton)
        logoutButton = findViewById(R.id.logoutButton)
        profileFormScrollView = findViewById(R.id.profileFormScrollView)
    }

    // ---------------- LISTENERS ----------------

    private fun setupListeners() {

        backButton.setOnClickListener {
            finish()
        }

        saveButton.setOnClickListener {
            saveProfile()
        }

        logoutButton.setOnClickListener {
            logout()
        }
    }

    // ---------------- PROFILE ACTIONS ----------------

    private fun saveProfile() {
        val phone = phoneInput.text?.toString()?.trim().orEmpty()
        val address = addressInput.text?.toString()?.trim().orEmpty()

        if (!isValidPhoneNumber(phone)) {
            Toast.makeText(this, "Enter a valid 10-digit phone number", Toast.LENGTH_SHORT).show()
            return
        }

        // TODO: Save profile to backend / ViewModel later
        Toast.makeText(this, "Profile saved successfully", Toast.LENGTH_SHORT).show()
    }

    private fun logout() {
        Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show()

        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    private fun isValidPhoneNumber(phone: String): Boolean {
        return phone.length == 10 && phone.all { it.isDigit() }
    }

    // ---------------- ENTER ANIMATION ----------------

    private fun runEnterAnimation() {

        val animatorSet = AnimatorSet()

        val avatarScaleX =
            ObjectAnimator.ofFloat(avatarImage, "scaleX", 0.5f, 1f).apply {
                duration = 400
            }

        val avatarScaleY =
            ObjectAnimator.ofFloat(avatarImage, "scaleY", 0.5f, 1f).apply {
                duration = 400
            }

        val avatarAlpha =
            ObjectAnimator.ofFloat(avatarImage, "alpha", 0f, 1f).apply {
                duration = 400
            }

        val userNameFade =
            ObjectAnimator.ofFloat(userName, "alpha", 0f, 1f).apply {
                startDelay = 200
                duration = 500
            }

        val userEmailFade =
            ObjectAnimator.ofFloat(userEmail, "alpha", 0f, 1f).apply {
                startDelay = 300
                duration = 500
            }

        val formFade =
            ObjectAnimator.ofFloat(profileFormScrollView, "alpha", 0f, 1f).apply {
                duration = 800
            }

        val formSlide =
            ObjectAnimator.ofFloat(profileFormScrollView, "translationY", 100f, 0f).apply {
                duration = 800
            }

        animatorSet.playTogether(
            avatarScaleX,
            avatarScaleY,
            avatarAlpha,
            userNameFade,
            userEmailFade,
            formFade,
            formSlide
        )

        animatorSet.interpolator = AccelerateDecelerateInterpolator()
        animatorSet.start()
    }
}
