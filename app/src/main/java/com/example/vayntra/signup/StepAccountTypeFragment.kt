package com.example.vayntra.signup

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.example.vayntra.viewmodel.SignupViewModel
import com.google.android.material.card.MaterialCardView

class StepAccountTypeFragment : Fragment(R.layout.step_account_type) {

    private lateinit var viewModel: SignupViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize ViewModel scoped to Activity so data persists across steps
        viewModel = ViewModelProvider(requireActivity())[SignupViewModel::class.java]

        val cardTenant = view.findViewById<MaterialCardView>(R.id.cardTenant)
        val cardOwner = view.findViewById<MaterialCardView>(R.id.cardOwner)
        val btnHelp = view.findViewById<View>(R.id.btnNeedHelp)

        // Handle Tenant Selection
        cardTenant.setOnClickListener {
            selectAccountType("TENANT", it)
        }

        // Handle Owner Selection
        cardOwner.setOnClickListener {
            selectAccountType("OWNER", it)
        }

        // Handle Help Button
        btnHelp.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            // Optional: Show a BottomSheet or Dialog explaining the roles
        }
    }

    private fun selectAccountType(type: String, view: View) {
        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

        viewModel.accountType.value = type

        view.postDelayed({
            (activity as? SignupActivity)?.goToProfile()
        }, 200)
    }
}