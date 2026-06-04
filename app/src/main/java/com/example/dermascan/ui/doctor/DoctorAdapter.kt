package com.example.dermascan.ui.doctor

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dermascan.data.model.Doctor
import com.example.dermascan.databinding.ItemDoctorBinding

class DoctorAdapter(private var doctors: List<Doctor>) : RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder>() {

    class DoctorViewHolder(val binding: ItemDoctorBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoctorViewHolder {
        val binding = ItemDoctorBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DoctorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DoctorViewHolder, position: Int) {
        val doctor = doctors[position]
        holder.binding.tvDoctorName.text = doctor.name
        holder.binding.tvDoctorSpecialization.text = doctor.specialization
        holder.binding.tvDoctorHospital.text = doctor.hospital
        holder.binding.ratingBar.rating = doctor.rating
    }

    override fun getItemCount(): Int = doctors.size

    fun updateList(newList: List<Doctor>) {
        doctors = newList
        notifyDataSetChanged()
    }
}
