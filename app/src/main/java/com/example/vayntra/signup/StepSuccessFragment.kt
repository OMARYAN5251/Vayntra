package com.example.vayntra.signup

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.example.vayntra.viewmodel.SignupViewModel
import com.google.android.material.button.MaterialButton

class StepSuccessFragment : Fragment(R.layout.step_success) {

    private lateinit var viewModel: SignupViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(requireActivity())[SignupViewModel::class.java]

        val btnContinue = view.findViewById<MaterialButton>(R.id.btnContinue)

        btnContinue.setOnClickListener {
            val activity = activity as? SignupActivity ?: return@setOnClickListener

            // Route based on role
            when (viewModel.accountType.value) {
                "OWNER" -> activity.goToOwnerDashboard()
                else -> activity.goToTenantDashboard()
            }
        }
    }
}