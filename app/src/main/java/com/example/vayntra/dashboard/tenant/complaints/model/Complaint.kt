package com.example.vayntra.dashboard.tenant.complaints.model

data class Complaint(
    val id: String,
    val category: String,
    val description: String,
    var status: String,     // OPEN / IN_PROGRESS / RESOLVED
    val createdOn: String
)
