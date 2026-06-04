package com.example.dermascan.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scan_results")
data class ScanResult(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val imageUri: String,
    val diseaseName: String,
    val confidence: Float,
    val severity: String,
    val doctorSuggestion: String,
    val timestamp: Long = System.currentTimeMillis()
)
