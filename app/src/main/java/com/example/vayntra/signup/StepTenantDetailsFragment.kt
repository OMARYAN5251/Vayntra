package com.example.vayntra.signup

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.View
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.example.vayntra.databinding.StepTenantDetailsBinding
import com.example.vayntra.viewmodel.SignupViewModel
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.slider.RangeSlider
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

class StepTenantDetailsFragment : Fragment(R.layout.step_tenant_details) {

    private var _binding: StepTenantDetailsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: SignupViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = StepTenantDetailsBinding.bind(view)
        viewModel = ViewModelProvider(requireActivity())[SignupViewModel::class.java]

        setupCityDropdown()
        setupBudgetSlider()
        setupDatePicker()

        binding.btnNext.setOnClickListener {
            handleNavigation(it)
        }
    }

    // ---------------- CITY ----------------

    private fun setupCityDropdown() {
        val cities = arrayOf(
            "Delhi",
            "Noida",
            "Gurugram",
            "Bangalore",
            "Mumbai",
            "Pune"
        )

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            cities
        )
        binding.etCity.setAdapter(adapter)
    }

    // ---------------- BUDGET ----------------

    private fun setupBudgetSlider() {
        val formatter = NumberFormat.getCurrencyInstance(Locale("en", "IN")).apply {
            maximumFractionDigits = 0
        }

        binding.budgetSlider.addOnChangeListener { slider: RangeSlider, _, _ ->
            val min = slider.values[0].toInt()
            val max = slider.values[1].toInt()

            binding.tvBudgetValue.text =
                "Budget: ${formatter.format(min)} – ${formatter.format(max)}"

            slider.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
        }
    }

    // ---------------- DATE ----------------

    private fun setupDatePicker() {
        binding.etDate.setOnClickListener {

            val picker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select Move-in Date")
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build()

            picker.addOnPositiveButtonClickListener { selection ->
                val sdf = SimpleDateFormat("dd MMM, yyyy", Locale.getDefault())
                binding.etDate.text = sdf.format(Date(selection))
            }

            picker.show(childFragmentManager, "MOVE_IN_DATE")
        }
    }

    // ---------------- NEXT ----------------

    private fun handleNavigation(view: View) {
        val city = binding.etCity.text.toString()
        val date = binding.etDate.text.toString()

        if (city.isEmpty() || date.isEmpty()) {
            view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
            return
        }

        viewModel.apply {
            tenantCity.value = city
            moveInDate.value = date
            budgetMin.value = binding.budgetSlider.values[0]
            budgetMax.value = binding.budgetSlider.values[1]

        }

        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
        (activity as? SignupActivity)?.goToReview()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
