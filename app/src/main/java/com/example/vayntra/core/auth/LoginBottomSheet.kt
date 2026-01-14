package com.example.vayntra.public_ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.vayntra.R
import com.example.vayntra.core.navigation.ActionType
import com.example.vayntra.core.session.SessionManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class LoginBottomSheet(
    private val actionType: ActionType,
    private val onSuccess: () -> Unit
) : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.bottomsheet_login, container, false)

        val phone = view.findViewById<TextInputEditText>(R.id.etPhone)
        val btn = view.findViewById<MaterialButton>(R.id.btnLogin)

        btn.setOnClickListener {
            if (phone.text.isNullOrEmpty()) {
                Toast.makeText(requireContext(), "Enter mobile number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ✅ Simulate login success (OTP later)
            SessionManager(requireContext()).saveLogin()

            dismiss()
            onSuccess()
        }

        return view
    }
}
