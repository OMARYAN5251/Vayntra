package com.example.vayntra.dashboard.owner

import android.content.Intent
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vayntra.R
import com.example.vayntra.dashboard.owner.dashboard.SnapshotAdapter
import com.example.vayntra.dashboard.owner.dashboard.QuickActionAdapter
import com.example.vayntra.dashboard.owner.dashboard.PgPreviewAdapter
import com.example.vayntra.dashboard.owner.dashboard.model.SnapshotItem
import com.example.vayntra.dashboard.owner.dashboard.model.QuickActionItem
import com.example.vayntra.dashboard.owner.dashboard.model.PgPreviewItem
import com.example.vayntra.dashboard.owner.inventory.AddPgActivity
import com.example.vayntra.dashboard.owner.inventory.AddRoomsActivity
import com.example.vayntra.dashboard.owner.payments.OwnerPaymentsFragment
import com.example.vayntra.dashboard.owner.requests.OwnerRequestsFragment
import com.example.vayntra.dashboard.owner.pg.PgDetailActivity
import com.example.vayntra.dashboard.owner.shared.OwnerSharedViewModel

class OwnerDashboardFragment : Fragment(R.layout.fragment_owner_dashboard) {

    // 🔑 SINGLE SOURCE OF TRUTH
    private lateinit var ownerVM: OwnerSharedViewModel

    private lateinit var snapshotAdapter: SnapshotAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ownerVM = ViewModelProvider(requireActivity())
            .get(OwnerSharedViewModel::class.java)

        setupSnapshot(view)
        setupQuickActions(view)
        setupPgPreview(view)
        observeDashboardData()
    }


    /* ---------------- SNAPSHOT ---------------- */

    private fun setupSnapshot(view: View) {
        val snapshotRv = view.findViewById<RecyclerView>(R.id.rvSnapshot)
        snapshotRv.layoutManager = GridLayoutManager(requireContext(), 2)
        snapshotRv.isNestedScrollingEnabled = false

        snapshotAdapter = SnapshotAdapter(emptyList())
        snapshotRv.adapter = snapshotAdapter

        updateSnapshot()
    }

    private fun observeDashboardData() {
        ownerVM.totalBeds.observe(viewLifecycleOwner) { updateSnapshot() }
        ownerVM.occupiedBeds.observe(viewLifecycleOwner) { updateSnapshot() }
        ownerVM.monthlyIncome.observe(viewLifecycleOwner) { updateSnapshot() }
        ownerVM.pendingAmount.observe(viewLifecycleOwner) { updateSnapshot() }
    }

    private fun updateSnapshot() {
        val total = ownerVM.totalBeds.value ?: 0
        val occupied = ownerVM.occupiedBeds.value ?: 0
        val vacant = ownerVM.vacantBeds.value ?: (total - occupied)
        val income = ownerVM.monthlyIncome.value ?: 0
        val pending = ownerVM.pendingAmount.value ?: 0

        val snapshot = listOf(
            SnapshotItem("Occupancy", "$occupied / $total"),
            SnapshotItem("Vacant Beds", vacant.toString()),
            SnapshotItem("This Month Income", "₹$income"),
            SnapshotItem("Pending Payments", "₹$pending")
        )

        snapshotAdapter.submitList(snapshot)
    }

    /* ---------------- QUICK ACTIONS ---------------- */

    private fun setupQuickActions(view: View) {
        val actionRv = view.findViewById<RecyclerView>(R.id.rvQuickActions)
        actionRv.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        actionRv.adapter = QuickActionAdapter(getQuickActions()) { action ->
            view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            handleQuickActionClick(action)
        }
    }

    private fun handleQuickActionClick(action: QuickActionItem) {
        when (action.title) {
            "Add PG" -> startActivity(
                Intent(requireContext(), AddPgActivity::class.java)
            )

            "Add Room" -> startActivity(
                Intent(requireContext(), AddRoomsActivity::class.java)
            )

            "Requests" -> navigateToFragment(OwnerRequestsFragment())
            "Payments" -> navigateToFragment(OwnerPaymentsFragment())
        }
    }

    private fun navigateToFragment(fragment: Fragment) {
        parentFragmentManager.beginTransaction()
            .setCustomAnimations(
                R.anim.slide_in_fade,
                R.anim.fade_in,
                R.anim.fade_in,
                R.anim.layout_anim_fade_slide
            )
            .replace(R.id.ownerFragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    /* ---------------- PG PREVIEW ---------------- */

    private fun setupPgPreview(view: View) {
        val pgRv = view.findViewById<RecyclerView>(R.id.rvPgPreview)
        pgRv.layoutManager = LinearLayoutManager(requireContext())
        pgRv.isNestedScrollingEnabled = false

        pgRv.adapter = PgPreviewAdapter(getPgPreviewList()) { pg ->
            openPgDetail(pg)
        }
    }

    private fun openPgDetail(pg: PgPreviewItem) {
        val intent = Intent(requireContext(), PgDetailActivity::class.java).apply {
            putExtra(PgDetailActivity.EXTRA_PG_ID, pg.pgId)
            putExtra(PgDetailActivity.EXTRA_PG_NAME, pg.name)
        }
        startActivity(intent)
    }

    /* ---------------- DATA ---------------- */

    private fun getQuickActions() = listOf(
        QuickActionItem("Add PG"),
        QuickActionItem("Add Room"),
        QuickActionItem("Requests"),
        QuickActionItem("Payments")
    )

    private fun getPgPreviewList() = listOf(
        PgPreviewItem("PG_001", "Vayntra PG – Delhi", 18, 24),
        PgPreviewItem("PG_002", "Green Stay – Noida", 10, 12)
    )
}
