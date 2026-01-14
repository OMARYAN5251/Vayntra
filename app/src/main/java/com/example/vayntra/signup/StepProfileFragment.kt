package com.example.vayntra.signup

import android.net.Uri
import android.os.Bundle
import android.util.Patterns
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.databinding.StepProfileBinding
import com.example.vayntra.viewmodel.SignupViewModel

class StepProfileFragment : Fragment() {

    private var _binding: StepProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: SignupViewModel

    // Photo Picker Logic
    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            binding.ivProfile.setImageURI(uri)
            binding.ivProfile.scaleType = ImageView.ScaleType.CENTER_CROP
            viewModel.profileImageUri.value = uri
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = StepProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[SignupViewModel::class.java]

        // Enable Image Click
        binding.cardProfileImage.setOnClickListener {
            it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        // Restore State
        binding.etFullName.setText(viewModel.fullName.value.orEmpty())
        binding.etPhone.setText(viewModel.phone.value.orEmpty())
        binding.etEmail.setText(viewModel.email.value.orEmpty())
        viewModel.profileImageUri.value?.let {
            binding.ivProfile.setImageURI(it)
            binding.ivProfile.scaleType = ImageView.ScaleType.CENTER_CROP
        }

        binding.btnNext.setOnClickListener {
            if (validateForm()) {
                it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                saveAndNavigate()
            } else {
                it.performHapticFeedback(HapticFeedbackConstants.REJECT)
            }
        }
    }

    private fun validateForm(): Boolean {
        var isValid = true
        val name = binding.etFullName.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()

        if (name.isEmpty()) { binding.tilFullName.error = "Required"; isValid = false }
        if (phone.length != 10) { binding.tilPhone.error = "Invalid Number"; isValid = false }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) { binding.tilEmail.error = "Invalid Email"; isValid = false }

        return isValid
    }

    private fun saveAndNavigate() {
        viewModel.fullName.value = binding.etFullName.text.toString()
        viewModel.phone.value = binding.etPhone.text.toString()
        viewModel.email.value = binding.etEmail.text.toString()
        (activity as? SignupActivity)?.goToStep3()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}