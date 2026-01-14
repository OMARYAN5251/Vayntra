package com.example.vayntra.signup

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.example.vayntra.viewmodel.SignupViewModel
import com.google.android.material.textfield.TextInputLayout

class StepSecurityFragment : Fragment(R.layout.step_security) {

    private lateinit var viewModel: SignupViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[SignupViewModel::class.java]

        val etPass = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etPassword)
        val etConfirm = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etConfirmPassword)
        val tilPass = view.findViewById<TextInputLayout>(R.id.tilPassword)
        val tilConfirm = view.findViewById<TextInputLayout>(R.id.tilConfirmPassword)
        val btnContinue = view.findViewById<View>(R.id.btnContinue)
        val tvStrength = view.findViewById<TextView>(R.id.tvStrengthLabel)

        etPass.doAfterTextChanged {
            val pass = it.toString()
            updateStrengthUI(view, tvStrength, pass)
            tilPass.error = null
        }

        etConfirm.doAfterTextChanged { tilConfirm.error = null }

        btnContinue.setOnClickListener {
            val pass = etPass.text.toString()
            val confirm = etConfirm.text.toString()

            when {
                pass.length < 8 -> {
                    tilPass.error = "Security requires at least 8 characters"
                    it.performHapticFeedback(HapticFeedbackConstants.REJECT)
                }
                pass != confirm -> {
                    tilConfirm.error = "Passwords do not match"
                    it.performHapticFeedback(HapticFeedbackConstants.REJECT)
                }
                else -> {
                    it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                    viewModel.password.value = pass
                    (activity as? SignupActivity)?.goToDetailsBasedOnRole()
                }
            }
        }
    }

    private fun updateStrengthUI(view: View, label: TextView, pass: String) {
        val bars = listOf(
            view.findViewById<View>(R.id.v1),
            view.findViewById<View>(R.id.v2),
            view.findViewById<View>(R.id.v3),
            view.findViewById<View>(R.id.v4)
        )

        val strength = when {
            pass.isEmpty() -> 0
            pass.length >= 10 && pass.any { it.isDigit() } && pass.any { !it.isLetterOrDigit() } -> 4
            pass.length >= 8 && pass.any { it.isDigit() } -> 3
            pass.length >= 6 -> 2
            else -> 1
        }

        val (color, text) = when (strength) {
            1 -> Color.parseColor("#FF4B4B") to "Weak"
            2 -> Color.parseColor("#FFB800") to "Fair"
            3 -> Color.parseColor("#00C2FF") to "Good"
            4 -> Color.parseColor("#00E096") to "Strong"
            else -> Color.LTGRAY to "Empty"
        }

        label.text = "Strength: $text"
        label.setTextColor(color)

        bars.forEachIndexed { index, bar ->
            bar.setBackgroundColor(if (index < strength) color else Color.parseColor("#F5F5F5"))
        }
    }
}