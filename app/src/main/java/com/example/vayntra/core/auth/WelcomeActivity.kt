package com.example.vayntra.core.auth

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.example.vayntra.R
import com.example.vayntra.signup.SignupActivity
import com.google.android.material.button.MaterialButton

class WelcomeActivity : AppCompatActivity() {

    private lateinit var welcomeLogo: View
    private lateinit var getStartedBtn: MaterialButton
    private lateinit var loginText: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        welcomeLogo = findViewById(R.id.welcomeLogo)
        getStartedBtn = findViewById(R.id.getStartedBtn)
        loginText = findViewById(R.id.loginText)

        setupListeners()
        welcomeLogo.post { playEntranceAnimation() }
    }

    private fun setupListeners() {
        getStartedBtn.setOnClickListener {
            animateTap(it) {
                startActivity(Intent(this, SignupActivity::class.java))
            }
        }

        loginText.setOnClickListener {
            animateTap(it) {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }
    }

    // ---------------- TAP FEEDBACK ----------------

    private fun animateTap(target: View, onEnd: () -> Unit) {

        val upX = ObjectAnimator.ofFloat(target, "scaleX", 1f, 1.06f).apply {
            duration = 120
        }
        val upY = ObjectAnimator.ofFloat(target, "scaleY", 1f, 1.06f).apply {
            duration = 120
        }
        val downX = ObjectAnimator.ofFloat(target, "scaleX", 1.06f, 1f).apply {
            duration = 120
        }
        val downY = ObjectAnimator.ofFloat(target, "scaleY", 1.06f, 1f).apply {
            duration = 120
        }

        AnimatorSet().apply {
            play(upX).with(upY)
            play(downX).with(downY).after(upX)
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    onEnd()
                }
            })
            start()
        }
    }

    // ---------------- ENTRANCE ANIMATION ----------------

    private fun playEntranceAnimation() {
        welcomeLogo.translationY = -dpToPx(40f)
        welcomeLogo.scaleX = 0.96f
        welcomeLogo.scaleY = 0.96f

        val slideIn = ObjectAnimator.ofFloat(welcomeLogo, "translationY", 0f).apply {
            duration = 420
            interpolator = AccelerateDecelerateInterpolator()
        }

        val scaleUpX = ObjectAnimator.ofFloat(welcomeLogo, "scaleX", 1f).apply {
            duration = 360
        }

        val scaleUpY = ObjectAnimator.ofFloat(welcomeLogo, "scaleY", 1f).apply {
            duration = 360
        }

        AnimatorSet().apply {
            playTogether(slideIn, scaleUpX, scaleUpY)
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    startSubtleLoop()
                }
            })
            start()
        }
    }

    // ---------------- SUBTLE LOOP ----------------

    private fun startSubtleLoop() {

        val bob = ObjectAnimator.ofFloat(
            welcomeLogo,
            "translationY",
            0f,
            dpToPx(6f),
            0f
        ).apply {
            duration = 3000
            repeatCount = ObjectAnimator.INFINITE
        }

        val microScaleX = ObjectAnimator.ofFloat(
            welcomeLogo,
            "scaleX",
            1f,
            1.02f,
            1f
        ).apply {
            duration = 2800
            repeatCount = ObjectAnimator.INFINITE
        }

        val microScaleY = ObjectAnimator.ofFloat(
            welcomeLogo,
            "scaleY",
            1f,
            1.02f,
            1f
        ).apply {
            duration = 2800
            repeatCount = ObjectAnimator.INFINITE
        }

        AnimatorSet().apply {
            playTogether(bob, microScaleX, microScaleY)
            start()
        }
    }

    private fun dpToPx(dp: Float): Float {
        return dp * resources.displayMetrics.density
    }
}
