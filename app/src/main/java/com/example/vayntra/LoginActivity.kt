package com.example.vayntra

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.animation.ObjectAnimator
import android.animation.AnimatorSet
import android.animation.ValueAnimator
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    private lateinit var emailEt: TextInputEditText
    private lateinit var passwordEt: TextInputEditText
    private lateinit var loginBtn: MaterialButton
    private lateinit var signupTv: TextView
    private lateinit var logoImage: ImageView
    private lateinit var titleText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Your XML file is assumed to be `activity_login_professional_v2.xml`
        setContentView(R.layout.activity_login)

        // Initialize Views
        emailEt = findViewById(R.id.emailEt)
        passwordEt = findViewById(R.id.passwordEt)
        loginBtn = findViewById(R.id.loginBtn)
        signupTv = findViewById(R.id.signupTv)
        logoImage = findViewById(R.id.logoImage)
        titleText = findViewById(R.id.titleText)
        val emailLayout = findViewById<TextInputLayout>(R.id.emailLayout)
        val passwordLayout = findViewById<TextInputLayout>(R.id.passwordLayout)

        // --- Logo Animation Start ---
        val scaleXAnimator = ObjectAnimator.ofFloat(logoImage, "scaleX", 1.0f, 1.1f).apply {
            duration = 1000
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
        }

        val scaleYAnimator = ObjectAnimator.ofFloat(logoImage, "scaleY", 1.0f, 1.1f).apply {
            duration = 1000
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
        }

        val logoAnimatorSet = AnimatorSet().apply {
            playTogether(scaleXAnimator, scaleYAnimator)
            interpolator = AccelerateDecelerateInterpolator()
        }
        logoAnimatorSet.start()
        // --- Logo Animation End ---

        // --- Title Text Animation Start ---
        // Initially set the view to be invisible and slightly scaled down
        titleText.alpha = 0f
        titleText.scaleX = 0.8f
        titleText.scaleY = 0.8f

        val titleAnimatorSet = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(titleText, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(titleText, "scaleX", 0.8f, 1.0f),
                ObjectAnimator.ofFloat(titleText, "scaleY", 0.8f, 1.0f)
            )
            duration = 400
            startDelay = 200 // Start shortly after the logo animation begins
            interpolator = AccelerateDecelerateInterpolator()
        }
        titleAnimatorSet.start()
        // --- Title Text Animation End ---

        // --- Text Field and Button Animation Start ---
        // Initially set the views to be invisible and off-screen
        emailLayout.alpha = 0f
        passwordLayout.alpha = 0f
        loginBtn.alpha = 0f
        signupTv.alpha = 0f
        emailLayout.translationY = 200f
        passwordLayout.translationY = 200f
        loginBtn.translationY = 200f
        signupTv.translationY = 200f

        // Animate the email field to fade in and slide up
        val emailAnimatorSet = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(emailLayout, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(emailLayout, "translationY", 200f, 0f)
            )
            duration = 500
            startDelay = 500 // Delay the start to allow the logo and title animations to run
        }

        // Animate the password field
        val passwordAnimatorSet = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(passwordLayout, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(passwordLayout, "translationY", 200f, 0f)
            )
            duration = 500
            startDelay = 700 // A slightly longer delay for a staggered effect
        }

        // Animate the login button
        val loginButtonAnimatorSet = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(loginBtn, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(loginBtn, "translationY", 200f, 0f)
            )
            duration = 500
            startDelay = 900 // Staggered after the password field
        }

        // Animate the sign-up text
        val signupTextAnimatorSet = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(signupTv, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(signupTv, "translationY", 200f, 0f)
            )
            duration = 500
            startDelay = 1100 // Staggered after the button
        }

        // Start the animations
        emailAnimatorSet.start()
        passwordAnimatorSet.start()
        loginButtonAnimatorSet.start()
        signupTextAnimatorSet.start()
        // --- Text Field and Button Animation End ---

        // Login Button Click
        loginBtn.setOnClickListener {
            val email = emailEt.text.toString().trim()
            val password = passwordEt.text.toString().trim()
            if (validateInput(email, password)) {
                loginUser(email, password)
            }
        }

        // Navigate to Signup Screen
        signupTv.setOnClickListener {
            val intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validateInput(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            emailEt.error = "Please enter email"
            emailEt.requestFocus()
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEt.error = "Enter a valid email"
            emailEt.requestFocus()
            return false
        }
        if (password.isEmpty()) {
            passwordEt.error = "Please enter password"
            passwordEt.requestFocus()
            return false
        }
        if (password.length < 6) {
            passwordEt.error = "Password must be at least 6 characters"
            passwordEt.requestFocus()
            return false
        }
        return true
    }

    private fun loginUser(email: String, password: String) {
        // TODO: Replace with real authentication logic
        if (email == "test@vayntra.com" && password == "123456") {
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, OwnerDashboardActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
        }
    }
}
