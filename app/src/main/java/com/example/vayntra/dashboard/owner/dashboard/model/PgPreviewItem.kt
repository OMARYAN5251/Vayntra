package com.example.vayntra.dashboard.owner.dashboard.model

data class PgPreviewItem(
    val pgId: String,
    val name: String,
    val occupiedBeds: Int,
    val totalBeds: Int
) {
    val occupancyPercent: Int
        get() = if (totalBeds == 0) 0 else (occupiedBeds * 100 / totalBeds)

    val occupancyText: String
        get() = "$occupiedBeds / $totalBeds occupied"
}
