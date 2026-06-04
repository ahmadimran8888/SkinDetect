package com.example.dermascan.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dermascan.R
import com.example.dermascan.databinding.ActivityMainBinding
import com.example.dermascan.ui.doctor.DoctorActivity
import com.example.dermascan.ui.scan.ScanActivity
import com.example.dermascan.viewmodel.HistoryViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: HistoryViewModel
    private lateinit var adapter: HistoryAdapter

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            // In a real app, we'd pass this to ScanActivity or ResultActivity for analysis
            val intent = Intent(this, ScanActivity::class.java)
            intent.putExtra("GALLERY_IMAGE_URI", it.toString())
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[HistoryViewModel::class.java]
        
        setupRecyclerView()
        setupListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = HistoryAdapter { scan ->
            // Navigate to ResultActivity to show details
        }
        binding.rvHistory.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvHistory.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnScan.setOnClickListener {
            startActivity(Intent(this, ScanActivity::class.java))
        }
        binding.btnGallery.setOnClickListener {
            galleryLauncher.launch("image/*")
        }
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_scan -> {
                    startActivity(Intent(this, ScanActivity::class.java))
                    true
                }
                R.id.nav_history -> {
                    // Navigate to history or stay if Fragment
                    true
                }
                else -> false
            }
        }
    }

    private fun observeViewModel() {
        viewModel.allScans.observe(this) { scans ->
            adapter.submitList(scans)
            binding.tvTotalScans.text = scans.size.toString()
        }
    }
}
