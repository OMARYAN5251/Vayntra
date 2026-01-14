package com.example.vayntra.signup

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.example.vayntra.databinding.StepOwnerDetailsBinding // Assumes your XML is fragment_step_owner_details.xml
import com.example.vayntra.viewmodel.SignupViewModel

class StepOwnerDetailsFragment : Fragment() {

    // View Binding reference with backing property for Fragment memory safety
    private var _binding: StepOwnerDetailsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: SignupViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = StepOwnerDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    private fun showCategoryBottomSheet() {
        val bottomSheet = com.google.android.material.bottomsheet.BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.layout_category_picker, null)
        bottomSheet.setContentView(view)

        view.findViewById<View>(R.id.optionPg).setOnClickListener {
            updateCategory("PG / Hostel", bottomSheet)
        }

        view.findViewById<View>(R.id.optionFlat).setOnClickListener {
            updateCategory("Independent Flat", bottomSheet)
        }

        bottomSheet.show()
    }

    private fun updateCategory(category: String, dialog: com.google.android.material.bottomsheet.BottomSheetDialog) {
        binding.tvTypeDisplay.text = category
        binding.tvTypeDisplay.alpha = 1.0f // Make text fully visible
        viewModel.propertyType.value = category
        dialog.dismiss()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(requireActivity())[SignupViewModel::class.java]
        val signupActivity = activity as? SignupActivity ?: return

        // 🔹 Restore state using binding
        binding.etPropertyName.setText(viewModel.propertyName.value.orEmpty())
        binding.etPropertyAddress.setText(viewModel.propertyAddress.value.orEmpty())

        binding.btnNext.setOnClickListener {
            // Clear errors
            binding.tilPropertyName.error = null
            binding.tilPropertyAddress.error = null

            val name = binding.etPropertyName.text.toString().trim()
            val address = binding.etPropertyAddress.text.toString().trim()

            when {
                name.length < 3 -> {
                    binding.tilPropertyName.error = "Enter a valid property name"
                    shake(binding.tilPropertyName)
                    it.performHapticFeedback(HapticFeedbackConstants.REJECT)
                }
                address.length < 5 -> {
                    binding.tilPropertyAddress.error = "Enter complete property address"
                    shake(binding.tilPropertyAddress)
                    it.performHapticFeedback(HapticFeedbackConstants.REJECT)
                }
                else -> {
                    // Save to ViewModel
                    viewModel.propertyName.value = name
                    viewModel.propertyAddress.value = address

                    it.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)

                    // ✅ Navigate to next step
                    signupActivity.goToReview()
                }
            }
        }
    }

    private fun shake(view: View) {
        view.animate()
            .translationX(12f)
            .setDuration(60)
            .withEndAction {
                view.animate()
                    .translationX(0f)
                    .setDuration(60)
                    .start()
            }
            .start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}