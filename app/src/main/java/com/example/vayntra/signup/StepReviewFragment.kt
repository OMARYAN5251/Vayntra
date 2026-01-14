package com.example.vayntra.signup

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.databinding.StepReviewBinding
import com.example.vayntra.viewmodel.SignupViewModel

class StepReviewFragment : Fragment() {

    private var _binding: StepReviewBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: SignupViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = StepReviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[SignupViewModel::class.java]

        setupReviewData()

        binding.btnSubmit.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            processFinalRegistration()
        }
    }

    private fun setupReviewData() {
        // Personal Info
        binding.rowName.tvLabel.text = "Full Name"
        binding.rowName.tvValue.text = viewModel.fullName.value

        binding.rowEmail.tvLabel.text = "Email Address"
        binding.rowEmail.tvValue.text = viewModel.email.value

        binding.rowRole.tvLabel.text = "Account Type"
        binding.rowRole.tvValue.text = viewModel.accountType.value

        // Conditional Property/Preference Display
        if (viewModel.accountType.value == "Property Owner") {
            binding.rowProperty.tvLabel.text = "Property Name"
            binding.rowProperty.tvValue.text = viewModel.propertyName.value

            binding.rowAddress.tvLabel.text = "Location"
            binding.rowAddress.tvValue.text = viewModel.propertyAddress.value
        } else {
            binding.rowProperty.tvLabel.text = "Preferred City"
            binding.rowProperty.tvValue.text = viewModel.tenantCity.value

            binding.rowAddress.tvLabel.text = "Budget Range"
            binding.rowAddress.tvValue.text = "₹${viewModel.budgetMin.value?.toInt()} - ₹${viewModel.budgetMax.value?.toInt()}"
        }
    }

    private fun processFinalRegistration() {
        // Trigger your API call here
        // On Success:
        (activity as? SignupActivity)?.showSuccessAnimation()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}