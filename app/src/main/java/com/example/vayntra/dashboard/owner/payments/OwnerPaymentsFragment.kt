package com.example.vayntra.dashboard.owner.payments

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.shared.OwnerSharedViewModel

class OwnerPaymentsFragment : Fragment(R.layout.fragment_owner_payments) {

    private lateinit var paymentsViewModel: PaymentsViewModel
    private lateinit var paymentsAdapter: PaymentsAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 🔑 Shared stats VM (for income & pending sync)
        val ownerStatsVM =
            ViewModelProvider(requireActivity())[OwnerSharedViewModel::class.java]

        // 🔑 Payments VM with factory
        val factory = PaymentsViewModelFactory(ownerStatsVM)
        paymentsViewModel =
            ViewModelProvider(this, factory)[PaymentsViewModel::class.java]

        // ---------------- RecyclerView ----------------
        val rv = view.findViewById<RecyclerView>(R.id.rvPayments)
        rv.layoutManager = LinearLayoutManager(requireContext())

        paymentsAdapter = PaymentsAdapter { paymentId ->
            paymentsViewModel.markPaymentPaid(paymentId)
        }
        rv.adapter = paymentsAdapter

        // ---------------- Month Spinner ----------------
        val spinner = view.findViewById<Spinner>(R.id.spinnerMonth)
        val months = paymentsViewModel.getAvailableMonths()

        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            months
        )
        spinnerAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spinner.adapter = spinnerAdapter

        spinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    paymentsViewModel.loadPaymentsForMonth(months[position])
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    // no-op
                }
            }

        // ---------------- Observe payments ----------------
        paymentsViewModel.payments.observe(viewLifecycleOwner) { list ->
            paymentsAdapter.submitList(list)
        }
    }
}
