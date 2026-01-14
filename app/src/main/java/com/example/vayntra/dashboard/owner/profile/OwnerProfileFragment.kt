package com.example.vayntra.dashboard.owner.profile

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.shared.OwnerSharedViewModel
import com.example.vayntra.databinding.FragmentOwnerProfileBinding
import com.example.vayntra.databinding.ItemProfileRowBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText

class OwnerProfileFragment : Fragment(R.layout.fragment_owner_profile) {

    private var _binding: FragmentOwnerProfileBinding? = null
    private val binding get() = _binding!!

    private lateinit var ownerVM: OwnerSharedViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentOwnerProfileBinding.bind(view)

        ownerVM = ViewModelProvider(requireActivity())
            .get(OwnerSharedViewModel::class.java)

        observeOwnerData()
        setupBusinessSection()
        setupDocumentsSection()
        setupSecuritySection()
        setupPreferencesSection()
        setupLegalSection()
        setupLogoutLogic()
    }

    /* ================= OWNER HEADER ================= */

    private fun observeOwnerData() {
        ownerVM.ownerName.observe(viewLifecycleOwner) {
            binding.tvOwnerNameLarge.text = it
        }

        ownerVM.isVerified.observe(viewLifecycleOwner) { verified ->
            binding.tvAccountStatus.text =
                if (verified) "● Verified Owner" else "● Not Verified"
        }

        binding.tvOwnerNameLarge.setOnClickListener {
            showSingleInputDialog(
                title = "Edit Owner Name",
                hint = "Owner Name"
            ) { name ->
                ownerVM.updateOwnerName(name)
            }
        }

        binding.ivOwnerLarge.setOnClickListener {
            showToast("Update profile photo (future)")
        }
    }

    /* ================= BUSINESS INFO ================= */

    private fun setupBusinessSection() {

        bindRow(R.id.rowBusinessName).apply {
            rowTitle.text = ownerVM.businessName.value
            rowIcon.setImageResource(R.drawable.ic_work)

            root.setOnClickListener {
                showSingleInputDialog(
                    title = "Edit Business / PG Name",
                    hint = "Business Name"
                ) { name ->
                    ownerVM.updateBusiness(
                        name,
                        ownerVM.location.value ?: ""
                    )
                }
            }
        }

        bindRow(R.id.rowTotalProperties).apply {
            rowTitle.text = "Beds & Occupancy"
            rowIcon.setImageResource(R.drawable.ic_home)

            root.setOnClickListener {
                showTwoNumberDialog(
                    title = "Update Beds",
                    hint1 = "Total Beds",
                    hint2 = "Occupied Beds"
                ) { total, occupied ->
                    ownerVM.updateOccupancy(total, occupied)
                }
            }
        }

        bindRow(R.id.rowBusinessLocation).apply {
            rowTitle.text = ownerVM.location.value
            rowIcon.setImageResource(R.drawable.ic_location)

            root.setOnClickListener {
                showSingleInputDialog(
                    title = "Edit Location",
                    hint = "City / Location"
                ) { city ->
                    ownerVM.updateBusiness(
                        ownerVM.businessName.value ?: "",
                        city
                    )
                }
            }
        }
    }

    /* ================= DOCUMENTS ================= */

    private fun setupDocumentsSection() {

        bindRow(R.id.rowIdProof).apply {
            rowTitle.text = "ID Proof (Verified)"
            rowIcon.setImageResource(R.drawable.ic_verified_user)

            ivArrow.setImageResource(R.drawable.ic_check_circle)
            ivArrow.imageTintList =
                ColorStateList.valueOf(Color.parseColor("#2E7D32"))
        }

        bindRow(R.id.rowBankDetails).apply {
            rowTitle.text = "Update Income / Pending"
            rowIcon.setImageResource(R.drawable.ic_payments)

            root.setOnClickListener {
                showTwoNumberDialog(
                    title = "Update Payments",
                    hint1 = "Monthly Income",
                    hint2 = "Pending Amount"
                ) { income, pending ->
                    ownerVM.updatePayments(income, pending)
                }
            }
        }
    }

    /* ================= SECURITY ================= */

    private fun setupSecuritySection() {

        bindRow(R.id.rowChangePassword).apply {
            rowTitle.text = "Change Password"
            rowIcon.setImageResource(R.drawable.ic_lock)
        }

        bindRow(R.id.rowUpdateEmail).apply {
            rowTitle.text = "Update Mobile / Email"
            rowIcon.setImageResource(R.drawable.ic_chat)
        }

        bindRow(R.id.rowDeleteAccount).apply {
            rowTitle.text = "Delete Account"
            rowIcon.setImageResource(R.drawable.ic_delete)
        }
    }

    /* ================= PREFERENCES ================= */

    private fun setupPreferencesSection() {

        bindRow(R.id.rowNotifications).apply {
            rowTitle.text = "Notifications ON / OFF"
            rowIcon.setImageResource(R.drawable.ic_notifications)
        }

        bindRow(R.id.rowLanguage).apply {
            rowTitle.text = "App Language"
            rowIcon.setImageResource(R.drawable.ic_language)
        }
    }

    /* ================= SUPPORT ================= */

    private fun setupLegalSection() {

        bindRow(R.id.rowHelpSupport).apply {
            rowTitle.text = "Help / Support"
            rowIcon.setImageResource(R.drawable.ic_support)
        }

        bindRow(R.id.rowPrivacyPolicy).apply {
            rowTitle.text = "Privacy Policy"
            rowIcon.setImageResource(R.drawable.ic_policy)
        }
    }

    /* ================= LOGOUT ================= */

    private fun setupLogoutLogic() {
        binding.btnLogout.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Sign Out")
                .setMessage("Are you sure you want to logout from Vayntra?")
                .setPositiveButton("Logout") { _, _ ->
                    showToast("Logged out successfully")
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    /* ================= DIALOG HELPERS ================= */

    private fun showSingleInputDialog(
        title: String,
        hint: String,
        onSave: (String) -> Unit
    ) {
        val input = TextInputEditText(requireContext())
        input.hint = hint

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(title)
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val value = input.text?.toString()?.trim()
                if (!value.isNullOrEmpty()) onSave(value)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showTwoNumberDialog(
        title: String,
        hint1: String,
        hint2: String,
        onSave: (Int, Int) -> Unit
    ) {
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 16, 32, 0)
        }

        val input1 = TextInputEditText(requireContext())
        input1.hint = hint1
        input1.inputType = android.text.InputType.TYPE_CLASS_NUMBER

        val input2 = TextInputEditText(requireContext())
        input2.hint = hint2
        input2.inputType = android.text.InputType.TYPE_CLASS_NUMBER

        layout.addView(input1)
        layout.addView(input2)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(title)
            .setView(layout)
            .setPositiveButton("Save") { _, _ ->
                val v1 = input1.text.toString().toIntOrNull()
                val v2 = input2.text.toString().toIntOrNull()
                if (v1 != null && v2 != null) onSave(v1, v2)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    /* ================= HELPERS ================= */

    private fun bindRow(rowId: Int): ItemProfileRowBinding {
        val view = binding.root.findViewById<View>(rowId)
        return ItemProfileRowBinding.bind(view)
    }

    private fun showToast(msg: String) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
