package com.example.vayntra.dashboard.tenant.dashboard

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.complaints.RaiseComplaintActivity
import com.example.vayntra.dashboard.tenant.notices.NoticeHistoryActivity
import com.example.vayntra.dashboard.tenant.payments.RentActivity
import com.example.vayntra.dashboard.tenant.proof.ProofVaultHomeActivity
import com.google.android.material.card.MaterialCardView

class TenantDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tenant_dashboard)

        // Cards (ONLY those which exist in XML)
        val cardPayRent = findViewById<MaterialCardView>(R.id.cardPayRent)
        val cardComplaint = findViewById<MaterialCardView>(R.id.cardComplaint)
        val cardNotices = findViewById<MaterialCardView>(R.id.cardNotices)
        val cardHistory = findViewById<MaterialCardView>(R.id.cardHistory)
        val cardRentStatus = findViewById<MaterialCardView>(R.id.cardRentStatus)

        // Pay Rent
        cardPayRent.setOnClickListener {
            startActivity(Intent(this, RentActivity::class.java))
        }

        // Raise Complaint
        cardComplaint.setOnClickListener {
            startActivity(Intent(this, RaiseComplaintActivity::class.java))
        }

        // Notices
        cardNotices.setOnClickListener {
            startActivity(Intent(this, NoticeHistoryActivity::class.java))
        }

        // Proof / History (Rent + Complaint receipts)
        cardHistory.setOnClickListener {
            startActivity(Intent(this, ProofVaultHomeActivity::class.java))
        }

        // Rent status click → Rent screen
        cardRentStatus.setOnClickListener {
            startActivity(Intent(this, RentActivity::class.java))
        }
    }
}
