package com.example.vayntra.dashboard.owner

import android.os.Bundle
import android.view.HapticFeedbackConstants
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.alerts.AlertSettingsFragment
import com.example.vayntra.dashboard.owner.alerts.SmartAlertObserver
import com.example.vayntra.dashboard.owner.profile.OwnerProfileFragment
import com.example.vayntra.dashboard.owner.requests.OwnerRequestsFragment
import com.example.vayntra.dashboard.owner.shared.OwnerSharedViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView

class OwnerDashboardActivity : AppCompatActivity() {

    private lateinit var ownerVM: OwnerSharedViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_owner_dashboard)

        // ✅ Activity scoped ViewModel
        ownerVM = ViewModelProvider(this)[OwnerSharedViewModel::class.java]

        // ✅ VERY IMPORTANT (ONLY ONCE)
        ownerVM.init(applicationContext)

        // 🔔 Optional alerts
        SmartAlertObserver(
            context = this,
            statsVM = ownerVM,
            lifecycleOwner = this
        )

        val bottomNav = findViewById<BottomNavigationView>(R.id.ownerBottomNav)

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                replace(R.id.ownerFragmentContainer, OwnerDashboardFragment())
            }
            bottomNav.selectedItemId = R.id.nav_dashboard
        }

        bottomNav.setOnItemSelectedListener { item ->
            bottomNav.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

            when (item.itemId) {
                R.id.nav_dashboard -> { loadFragment(OwnerDashboardFragment()); true }
                R.id.nav_chat -> { loadFragment(OwnerRequestsFragment()); true }
                R.id.nav_profile -> { loadFragment(OwnerProfileFragment()); true }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.commit {
            setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out,
                android.R.anim.slide_in_left,
                android.R.anim.slide_out_right
            )
            replace(R.id.ownerFragmentContainer, fragment)
        }
    }

    fun openAlertSettings() {
        supportFragmentManager.commit {
            setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left,
                R.anim.slide_in_left,
                R.anim.slide_out_right
            )
            replace(R.id.ownerFragmentContainer, AlertSettingsFragment())
            addToBackStack(null)
        }
    }
}
