package com.example.vayntra

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import android.animation.ObjectAnimator
import android.animation.AnimatorSet
import android.animation.ValueAnimator
import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class SignupActivity : AppCompatActivity() {

    private lateinit var rbStudent: RadioButton
    private lateinit var rbOwner: RadioButton
    private lateinit var ownerFields: LinearLayout
    private lateinit var fullNameInput: TextInputEditText
    private lateinit var emailInput: TextInputEditText
    private lateinit var passwordInput: TextInputEditText
    private lateinit var confirmPasswordInput: TextInputEditText
    private lateinit var pgNameInput: TextInputEditText
    private lateinit var pgAddressInput: TextInputEditText
    private lateinit var signupButton: MaterialButton
    private lateinit var signinText: TextView
    private lateinit var logoImage: ImageView
    private lateinit var titleText: TextView
    private lateinit var signupCard: androidx.cardview.widget.CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        // Initialize Views
        rbStudent = findViewById(R.id.rbStudent)
        rbOwner = findViewById(R.id.rbOwner)
        ownerFields = findViewById(R.id.ownerFields)
        fullNameInput = findViewById(R.id.fullNameInput)
        emailInput = findViewById(R.id.emailInput)
        passwordInput = findViewById(R.id.passwordInput)
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput)
        pgNameInput = findViewById(R.id.pgNameInput)
        pgAddressInput = findViewById(R.id.pgAddressInput)
        signupButton = findViewById(R.id.signupButton)
        signinText = findViewById(R.id.signinText)
        logoImage = findViewById(R.id.logoImage)
        titleText = findViewById(R.id.titleText)
        signupCard = findViewById(R.id.signupCard)

        // --- Initial Animations Setup ---
        logoImage.alpha = 0f
        titleText.alpha = 0f
        signupCard.alpha = 0f
        signupCard.translationY = 200f

        // Logo Animation
        val logoAnimatorSet = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(logoImage, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(logoImage, "scaleX", 0.8f, 1.0f),
                ObjectAnimator.ofFloat(logoImage, "scaleY", 0.8f, 1.0f)
            )
            duration = 400
            startDelay = 200
        }

        // Logo Pulse Animation
        val pulseXAnimator = ObjectAnimator.ofFloat(logoImage, "scaleX", 1.0f, 1.1f).apply {
            duration = 1000
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
        }

        val pulseYAnimator = ObjectAnimator.ofFloat(logoImage, "scaleY", 1.0f, 1.1f).apply {
            duration = 1000
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
        }

        val logoPulseSet = AnimatorSet().apply {
            playTogether(pulseXAnimator, pulseYAnimator)
            startDelay = 600
            interpolator = AccelerateDecelerateInterpolator()
        }

        logoAnimatorSet.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                logoPulseSet.start()
            }
        })

        // Title Text Animation
        val titleAnimatorSet = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(titleText, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(titleText, "scaleX", 0.8f, 1.0f),
                ObjectAnimator.ofFloat(titleText, "scaleY", 0.8f, 1.0f)
            )
            duration = 400
            startDelay = 400
            interpolator = AccelerateDecelerateInterpolator()
        }

        // Signup Card Animation
        val signupCardAnimatorSet = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(signupCard, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(signupCard, "translationY", 200f, 0f)
            )
            duration = 600
            startDelay = 600
            interpolator = AccelerateDecelerateInterpolator()
        }

        // Start all animations
        logoAnimatorSet.start()
        titleAnimatorSet.start()
        signupCardAnimatorSet.start()

        // --- Show/Hide Owner Fields ---
        rbStudent.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) ownerFields.visibility = LinearLayout.GONE
        }

        rbOwner.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) ownerFields.visibility = LinearLayout.VISIBLE
        }

        // --- Signup Button Click ---
        signupButton.setOnClickListener {
            val fullName = fullNameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()
            val confirmPassword = confirmPasswordInput.text.toString().trim()
            val isOwner = rbOwner.isChecked
            val pgName = pgNameInput.text.toString().trim()
            val pgAddress = pgAddressInput.text.toString().trim()

            if (validateInput(fullName, email, password, confirmPassword, isOwner, pgName, pgAddress)) {
                Toast.makeText(this, "Signup Successful!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }

        // Navigate to Login
        signinText.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun validateInput(
        fullName: String,
        email: String,
        password: String,
        confirmPassword: String,
        isOwner: Boolean,
        pgName: String,
        pgAddress: String
    ): Boolean {
        if (fullName.isEmpty()) {
            fullNameInput.error = "Please enter full name"
            fullNameInput.requestFocus()
            return false
        }

        if (email.isEmpty()) {
            emailInput.error = "Please enter email"
            emailInput.requestFocus()
            return false
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.error = "Enter a valid email"
            emailInput.requestFocus()
            return false
        }

        if (password.isEmpty()) {
            passwordInput.error = "Please enter password"
            passwordInput.requestFocus()
            return false
        }

        if (password.length < 6) {
            passwordInput.error = "Password must be at least 6 characters"
            passwordInput.requestFocus()
            return false
        }

        if (confirmPassword != password) {
            confirmPasswordInput.error = "Passwords do not match"
            confirmPasswordInput.requestFocus()
            return false
        }

        if (isOwner) {
            if (pgName.isEmpty()) {
                pgNameInput.error = "Enter PG/Room Name"
                pgNameInput.requestFocus()
                return false
            }

            if (pgAddress.isEmpty()) {
                pgAddressInput.error = "Enter PG Address"
                pgAddressInput.requestFocus()
                return false
            }
        }

        return true
    }
}
