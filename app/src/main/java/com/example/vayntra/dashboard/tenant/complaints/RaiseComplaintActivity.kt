package com.example.vayntra.dashboard.tenant.complaints

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.vayntra.R
import com.example.vayntra.dashboard.tenant.complaints.repo.ComplaintRepository

class RaiseComplaintActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_raise_complaint)

        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etDesc = findViewById<EditText>(R.id.etDescription)
        val btn = findViewById<Button>(R.id.btnSubmit)

        btn.setOnClickListener {
            ComplaintRepository.addComplaint(
                category = etCategory.text.toString(),
                description = etDesc.text.toString()
            )
            Toast.makeText(this, "Complaint submitted", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
