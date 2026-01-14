package com.example.vayntra.dashboard.owner.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "owner_table")
data class OwnerEntity(
    @PrimaryKey val ownerId: Int = 1,

    val ownerName: String,
    val isVerified: Boolean,

    val businessName: String,
    val location: String,

    val totalBeds: Int,
    val occupiedBeds: Int,

    val monthlyIncome: Int,
    val pendingAmount: Int
)
