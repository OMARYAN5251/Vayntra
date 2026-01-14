package com.example.vayntra.public_ui.landing

import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.vayntra.databinding.ActivityHomePublicBinding
import com.example.vayntra.core.navigation.AppNavigator

class HomePublicActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomePublicBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        binding = ActivityHomePublicBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(0, 0, 0, systemBars.bottom)
            insets
        }

        startVayntraAnimations()

        binding.btnGetStarted.setOnClickListener {
            AppNavigator.openExplore(this)
            finish()
        }
    }

    private fun startVayntraAnimations() {
        val interpolator = DecelerateInterpolator()

        binding.backgroundImage.apply {
            scaleX = 1.15f
            scaleY = 1.15f
            animate().scaleX(1f).scaleY(1f).setDuration(2200).setInterpolator(interpolator).start()
        }

        binding.tvHeadline.animate().alpha(1f).translationY(0f).setDuration(800).setStartDelay(200).start()
        binding.tvSubheading.animate().alpha(1f).translationY(0f).setDuration(800).setStartDelay(400).start()
        binding.btnGetStarted.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(600).setStartDelay(650).start()
        binding.tvTrust.animate().alpha(1f).setDuration(1000).setStartDelay(900).start()
    }
}