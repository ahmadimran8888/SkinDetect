package com.example.dermascan.ui.doctor

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dermascan.databinding.ActivityDoctorBinding
import com.example.dermascan.utils.DoctorMapper

class DoctorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDoctorBinding
    private lateinit var adapter: DoctorAdapter
    private var allDoctors: List<com.example.dermascan.data.model.Doctor> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDoctorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val specialization = intent.getStringExtra("SPECIALIZATION") ?: "Dermatologist"
        allDoctors = DoctorMapper.getDoctorsBySpecialization(this, specialization)

        setupRecyclerView()
        setupSearch()
    }

    private fun setupRecyclerView() {
        adapter = DoctorAdapter(allDoctors)
        binding.rvDoctors.layoutManager = LinearLayoutManager(this)
        binding.rvDoctors.adapter = adapter
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener { text ->
            val query = text.toString().lowercase()
            val filtered = allDoctors.filter {
                it.name.lowercase().contains(query) || it.hospital.lowercase().contains(query)
            }
            adapter.updateList(filtered)
        }
    }
}
