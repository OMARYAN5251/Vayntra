package com.example.vayntra.dashboard.tenant.proof

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.complaints.ComplaintHistoryActivity
import com.example.vayntra.dashboard.tenant.proof.rent.RentHistoryActivity

class ProofVaultHomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_proof_vault_home)

        findViewById<Button>(R.id.btnRentHistory).setOnClickListener {
            startActivity(Intent(this, RentHistoryActivity::class.java))
        }

        findViewById<Button>(R.id.btnComplaintHistory).setOnClickListener {
            startActivity(Intent(this, ComplaintHistoryActivity::class.java))
        }
    }
}
