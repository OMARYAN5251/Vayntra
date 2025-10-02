package com.example.vayntra

import android.animation.Animator
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    private lateinit var welcomeLogo: ImageView
    private lateinit var getStartedBtn: Button
    private lateinit var loginText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // Initialize views
        welcomeLogo = findViewById(R.id.welcomeLogo)
        getStartedBtn = findViewById(R.id.getStartedBtn)
        loginText = findViewById(R.id.loginText)

        setupListeners()

        // Animate logo after layout is drawn
        welcomeLogo.post { animateLogo() }
    }

    private fun setupListeners() {
        getStartedBtn.setOnClickListener {
            animateViewClick(it) {
                startActivity(Intent(this, SignupActivity::class.java))
            }
        }

        loginText.setOnClickListener {
            animateViewClick(it) {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }
    }

    // Button/text click animation
    private fun animateViewClick(view: View, onAnimationEnd: () -> Unit) {
        val scaleUpX = ObjectAnimator.ofFloat(view, "scaleX", 1.1f)
        val scaleUpY = ObjectAnimator.ofFloat(view, "scaleY", 1.1f)
        val scaleDownX = ObjectAnimator.ofFloat(view, "scaleX", 1.0f)
        val scaleDownY = ObjectAnimator.ofFloat(view, "scaleY", 1.0f)

        scaleUpX.duration = 150
        scaleUpY.duration = 150
        scaleDownX.duration = 150
        scaleDownY.duration = 150

        val animatorSet = AnimatorSet()
        animatorSet.play(scaleUpX).with(scaleUpY).before(scaleDownX)
        animatorSet.play(scaleDownX).with(scaleDownY)

        animatorSet.addListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) {}
            override fun onAnimationEnd(animation: Animator) { onAnimationEnd() }
            override fun onAnimationCancel(animation: Animator) {}
            override fun onAnimationRepeat(animation: Animator) {}
        })

        animatorSet.start()
    }

    // Logo entrance animation
    private fun animateLogo() {
        welcomeLogo.translationY = -600f

        val fastMove = ObjectAnimator.ofFloat(welcomeLogo, "translationY", 0f).apply { duration = 300 }
        val slowMove = ObjectAnimator.ofFloat(welcomeLogo, "translationY", 100f).apply { duration = 500 }
        val jumpInX = ObjectAnimator.ofFloat(welcomeLogo, "scaleX", 1.2f).apply { duration = 150 }
        val jumpInY = ObjectAnimator.ofFloat(welcomeLogo, "scaleY", 1.2f).apply { duration = 150 }
        val jumpOutX = ObjectAnimator.ofFloat(welcomeLogo, "scaleX", 1.0f).apply { duration = 150 }
        val jumpOutY = ObjectAnimator.ofFloat(welcomeLogo, "scaleY", 1.0f).apply { duration = 150 }

        val entranceSet = AnimatorSet()
        entranceSet.playSequentially(fastMove, slowMove)
        entranceSet.play(jumpInX).with(jumpInY).after(slowMove)
        entranceSet.play(jumpOutX).with(jumpOutY).after(jumpInX)

        entranceSet.addListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) {}
            override fun onAnimationEnd(animation: Animator) {
                startLogoCircularAnimation()
            }
            override fun onAnimationCancel(animation: Animator) {}
            override fun onAnimationRepeat(animation: Animator) {}
        })

        entranceSet.start()
    }

    // Subtle floating circular animation
    private fun startLogoCircularAnimation() {
        val rotateX = ObjectAnimator.ofFloat(welcomeLogo, "rotationX", 0f, 10f, -10f, 0f)
        val rotateY = ObjectAnimator.ofFloat(welcomeLogo, "rotationY", 0f, 10f, -10f, 0f)
        val translateY = ObjectAnimator.ofFloat(welcomeLogo, "translationY", 100f, 110f, 100f)

        rotateX.duration = 3000
        rotateY.duration = 4000
        translateY.duration = 3500

        rotateX.repeatCount = ObjectAnimator.INFINITE
        rotateY.repeatCount = ObjectAnimator.INFINITE
        translateY.repeatCount = ObjectAnimator.INFINITE

        val circularSet = AnimatorSet()
        circularSet.playTogether(rotateX, rotateY, translateY)
        circularSet.start()
    }
}
