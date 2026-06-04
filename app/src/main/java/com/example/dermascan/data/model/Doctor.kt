package com.example.dermascan.data.model

data class Doctor(
    val id: Int,
    val name: String,
    val specialization: String,
    val hospital: String,
    val rating: Float,
    val phone: String
)
