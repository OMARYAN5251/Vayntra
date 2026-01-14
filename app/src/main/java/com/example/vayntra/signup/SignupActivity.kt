package com.example.vayntra.signup

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.OwnerDashboardActivity
import com.example.vayntra.dashboard.tenant.dashboard.TenantDashboardActivity
import com.example.vayntra.viewmodel.SignupViewModel

class SignupActivity : AppCompatActivity() {

    private lateinit var viewModel: SignupViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        viewModel = ViewModelProvider(this)[SignupViewModel::class.java]

        // --- MIGRATION: OnBackPressedDispatcher ---
        // Register a callback to handle the back button/gesture
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (supportFragmentManager.backStackEntryCount > 0) {
                    supportFragmentManager.popBackStack()
                } else {
                    // Disable this callback and call onBackPressed again to finish the activity
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                replace(R.id.fragmentContainer, StepAccountTypeFragment())
            }
        }
    }

    // --- SUCCESS & NAVIGATION METHODS ---

    fun showSuccessAnimation() {
        Toast.makeText(this, "Welcome to Vayntra! 🎉", Toast.LENGTH_LONG).show()
        Handler(Looper.getMainLooper()).postDelayed({
            submitSignup()
        }, 1500)
    }

    fun goToProfile() = navigate(StepProfileFragment())
    fun goToStep3() = navigate(StepSecurityFragment())
    fun goToSecurity() = navigate(StepSecurityFragment())

    fun goToDetailsBasedOnRole() {
        when (viewModel.accountType.value) {
            "OWNER" -> navigate(StepOwnerDetailsFragment())
            else -> navigate(StepTenantDetailsFragment())
        }
    }

    fun goToReview() = navigate(StepReviewFragment())

    fun submitSignup() {
        if (viewModel.accountType.value == "OWNER") goToOwnerDashboard() else goToTenantDashboard()
    }

    private fun navigate(fragment: Fragment) {
        supportFragmentManager.commit {
            setCustomAnimations(
                R.anim.slide_in_right, R.anim.slide_out_left,
                R.anim.slide_in_left, R.anim.slide_out_right
            )
            setReorderingAllowed(true)
            replace(R.id.fragmentContainer, fragment)
            addToBackStack(null)
        }
    }

    fun goToTenantDashboard() {
        val intent = Intent(this, TenantDashboardActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }

    fun goToOwnerDashboard() {
        val intent = Intent(this, OwnerDashboardActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }
}