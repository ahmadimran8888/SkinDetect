package com.example.dermascan.utils

import android.content.Context
import com.example.dermascan.data.model.Doctor
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object DoctorMapper {
    fun getSpecialistType(disease: String): String {
        return when (disease) {
            "Melanoma" -> "Oncologist + Dermatologist"
            "Basal Cell Carcinoma", "Actinic Keratoses" -> "Dermatologist"
            else -> "General Dermatologist"
        }
    }

    fun getSeverity(disease: String, confidence: Float): String {
        return when (disease) {
            "Melanoma", "Basal Cell Carcinoma" -> "HIGH"
            "Actinic Keratoses" -> "MEDIUM"
            else -> "LOW"
        }
    }

    fun getDoctorsBySpecialization(context: Context, specialization: String): List<Doctor> {
        val json = context.assets.open("doctors.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<Doctor>>() {}.type
        val allDoctors: List<Doctor> = Gson().fromJson(json, type)
        
        return allDoctors.filter { it.specialization.contains(specialization, ignoreCase = true) || specialization.contains(it.specialization, ignoreCase = true) }
    }
}
