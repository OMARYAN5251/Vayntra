package com.example.vayntra

import android.content.Intent
import android.os.Bundle
import android.view.animation.AlphaAnimation
import android.view.animation.Animation
import android.view.animation.AnimationSet
import android.view.animation.DecelerateInterpolator
import android.view.animation.TranslateAnimation
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_dashboard)

        // Profile image click
        val profileImage: ImageView = findViewById(R.id.profileImage)
        profileImage.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // RecyclerViews
        val categoriesRecycler: RecyclerView = findViewById(R.id.categoriesRecycler)
        val studentPgRecycler: RecyclerView = findViewById(R.id.studentPgRecycler)

        categoriesRecycler.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        studentPgRecycler.layoutManager = LinearLayoutManager(this)
        studentPgRecycler.itemAnimator = DefaultItemAnimator()

        // Animate header & search
        animateInitialViews()

        // Placeholder Adapters (replace with actual)
        setupPlaceholderAdapters(categoriesRecycler, studentPgRecycler)
    }

    private fun animateInitialViews() {
        val headerLayout = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.headerLayout)
        val studentSearchLayout = findViewById<com.google.android.material.textfield.TextInputLayout>(R.id.studentSearchLayout)

        val headerAnim = AnimationSet(true).apply {
            interpolator = DecelerateInterpolator()
            duration = 800
            startOffset = 200
            addAnimation(AlphaAnimation(0f, 1f))
            addAnimation(TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, -0.2f,
                Animation.RELATIVE_TO_SELF, 0f))
        }
        headerLayout.startAnimation(headerAnim)

        val searchAnim = AnimationSet(true).apply {
            interpolator = DecelerateInterpolator()
            duration = 800
            startOffset = 400
            addAnimation(AlphaAnimation(0f, 1f))
            addAnimation(TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0.2f,
                Animation.RELATIVE_TO_SELF, 0f))
        }
        studentSearchLayout.startAnimation(searchAnim)
    }

    private fun setupPlaceholderAdapters(categoriesRecycler: RecyclerView, studentPgRecycler: RecyclerView) {
        // TODO: Replace with real adapters
        // categoriesRecycler.adapter = CategoriesAdapter(listOf("PGs", "Rooms", "Flats"))
        // studentPgRecycler.adapter = PgAdapter(listOf(PgModel("PG 1"), PgModel("PG 2")))
    }
}
