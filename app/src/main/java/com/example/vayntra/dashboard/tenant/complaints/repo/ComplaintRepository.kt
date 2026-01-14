package com.example.vayntra.dashboard.tenant.complaints.repo

import com.example.vayntra.dashboard.tenant.complaints.model.Complaint
import java.text.SimpleDateFormat
import java.util.*

object ComplaintRepository {

    private val complaints = mutableListOf<Complaint>()

    fun addComplaint(category: String, description: String) {
        complaints.add(
            Complaint(
                id = UUID.randomUUID().toString(),
                category = category,
                description = description,
                status = "OPEN",
                createdOn = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
            )
        )
    }

    fun getComplaints(): List<Complaint> = complaints

    // Mock status update (later owner/API will do this)
    fun updateStatus(index: Int, status: String) {
        complaints[index].status = status
    }
}
