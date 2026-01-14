package com.example.vayntra.core.auth

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.vayntra.dashboard.owner.OwnerDashboardActivity
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.dashboard.TenantDashboardActivity
import com.example.vayntra.signup.SignupActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {
    private lateinit var emailEt: TextInputEditText
    private lateinit var passwordEt: TextInputEditText
    private lateinit var loginBtn: MaterialButton
    private lateinit var signupTv: TextView
    private lateinit var logoImage: ImageView
    private lateinit var loginTitle: TextView
    private lateinit var emailLayout: TextInputLayout
    private lateinit var passwordLayout: TextInputLayout
    private lateinit var forgotPasswordTv: TextView

    companion object {
        private const val OWNER_EMAIL = "owner@vayntra.com"
        private const val OWNER_PASS = "owner123"

        private const val STUDENT_EMAIL = "student@vayntra.com"
        private const val STUDENT_PASS = "student123"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        bindViews()
        startAnimations()
        setupListeners()
    }

    // ---------------- VIEW BINDING ----------------

    private fun bindViews() {
        emailEt = findViewById(R.id.emailEt)
        passwordEt = findViewById(R.id.passwordEt)
        loginBtn = findViewById(R.id.loginBtn)
        signupTv = findViewById(R.id.signupTv)
        logoImage = findViewById(R.id.logoImage)
        loginTitle = findViewById(R.id.loginTitle)
        emailLayout = findViewById(R.id.emailLayout)
        passwordLayout = findViewById(R.id.passwordLayout)
        forgotPasswordTv = findViewById(R.id.forgotPasswordTv)
    }

    // ---------------- ANIMATIONS ----------------

    private fun startAnimations() {
        startLogoAnimation()
        startContentAnimation()
    }

    private fun startLogoAnimation() {
        val scaleX = ObjectAnimator.ofFloat(logoImage, "scaleX", 1f, 1.1f).apply {
            duration = 1000
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
        }

        val scaleY = ObjectAnimator.ofFloat(logoImage, "scaleY", 1f, 1.1f).apply {
            duration = 1000
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
        }

        AnimatorSet().apply {
            playTogether(scaleX, scaleY)
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }


    private fun startContentAnimation() {
        val views = listOf(emailLayout, passwordLayout, loginBtn, signupTv)

        views.forEach {
            it.alpha = 0f
            it.translationY = 200f
        }

        val animators = views.mapIndexed { index, view ->
            AnimatorSet().apply {
                playTogether(
                    ObjectAnimator.ofFloat(view, "alpha", 0f, 1f),
                    ObjectAnimator.ofFloat(view, "translationY", 200f, 0f)
                )
                duration = 450
                startDelay = (400 + index * 150).toLong()
            }
        }

        AnimatorSet().apply {
            playTogether(animators)
            start()
        }
    }

    // ---------------- LISTENERS ----------------

    private fun setupListeners() {
        loginBtn.setOnClickListener {
            val email = emailEt.text.toString().trim()
            val password = passwordEt.text.toString().trim()

            if (validateInput(email, password)) {
                loginUser(email, password)
            }
        }

        signupTv.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        forgotPasswordTv.setOnClickListener {
            Toast.makeText(this, "Forgot password flow coming soon", Toast.LENGTH_SHORT).show()
        }
    }

    // ---------------- VALIDATION ----------------

    private fun validateInput(email: String, password: String): Boolean {
        emailLayout.error = null
        passwordLayout.error = null

        return when {
            email.isEmpty() -> {
                emailLayout.error = "Enter email"
                false
            }
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                emailLayout.error = "Invalid email"
                false
            }
            password.length < 6 -> {
                passwordLayout.error = "Password must be at least 6 characters"
                false
            }
            else -> true
        }
    }

    // ---------------- LOGIN LOGIC ----------------

    private fun loginUser(email: String, password: String) {
        when {
            email.equals(OWNER_EMAIL, true) && password == OWNER_PASS -> {
                Toast.makeText(this, "Owner login successful", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, OwnerDashboardActivity::class.java))
                finish()
            }

            email.equals(STUDENT_EMAIL, true) && password == STUDENT_PASS -> {
                Toast.makeText(this, "Student login successful", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, TenantDashboardActivity::class.java))
                finish()
            }

            else -> {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
