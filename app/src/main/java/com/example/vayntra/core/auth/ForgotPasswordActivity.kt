package com.example.vayntra.core.auth

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.vayntra.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.android.material.textfield.TextInputEditText

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var etEmail: TextInputEditText
    private lateinit var btnSendLink: MaterialButton
    private lateinit var btnSendOtp: MaterialButton
    private lateinit var progress: CircularProgressIndicator
    private lateinit var successContainer: View
    private val simulatedDelay = 1200L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Use edge-to-edge with status bar color matching header feel
        WindowCompat.setDecorFitsSystemWindows(window, true)
        setContentView(R.layout.activity_forgot_password)

        // set status bar to match header primary-ish (safe)
        window.statusBarColor = ContextCompat.getColor(this, R.color.header_status)
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = false

        // bind
        etEmail = findViewById(R.id.et_fp_email)
        btnSendLink = findViewById(R.id.btn_send_link)
        btnSendOtp = findViewById(R.id.btn_send_otp)
        progress = findViewById(R.id.progressSending)
        successContainer = findViewById(R.id.successContainer)

        // back button
        findViewById<View>(R.id.btnBack).setOnClickListener { onBackPressed() }

        btnSendLink.setOnClickListener { attemptSend(link = true) }
        btnSendOtp.setOnClickListener { attemptSend(link = false) }

        // handle keyboard action
        etEmail.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                attemptSend(link = true)
                true
            } else false
        }
    }

    private fun attemptSend(link: Boolean) {
        val input = etEmail.text?.toString()?.trim().orEmpty()
        if (TextUtils.isEmpty(input)) {
            etEmail.error = getString(R.string.error_empty)
            return
        }
        // hide success if visible
        successContainer.visibility = View.GONE

        // simulate network: show progress, disable buttons
        progress.visibility = View.VISIBLE
        btnSendLink.isEnabled = false
        btnSendOtp.isEnabled = false

        etEmail.postDelayed({
            progress.visibility = View.GONE
            btnSendLink.isEnabled = true
            btnSendOtp.isEnabled = true

            // show success container
            successContainer.visibility = View.VISIBLE
            val toastMsg = if (link) getString(R.string.toast_link_sent) else getString(R.string.toast_otp_sent)
            Toast.makeText(this, toastMsg, Toast.LENGTH_SHORT).show()
        }, simulatedDelay)
    }
}