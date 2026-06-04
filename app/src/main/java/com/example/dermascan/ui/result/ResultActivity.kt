package com.example.dermascan.ui.result

import android.content.Intent
import android.content.res.ColorStateList
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.dermascan.R
import com.example.dermascan.data.model.ScanResult
import com.example.dermascan.databinding.ActivityResultBinding
import com.example.dermascan.ui.doctor.DoctorActivity
import com.example.dermascan.viewmodel.ScanViewModel

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    private lateinit var viewModel: ScanViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[ScanViewModel::class.java]

        val disease = intent.getStringExtra("DISEASE_NAME") ?: "Unknown"
        val confidence = intent.getFloatExtra("CONFIDENCE", 0f)
        val severity = intent.getStringExtra("SEVERITY") ?: "LOW"
        val imageUri = intent.getStringExtra("IMAGE_URI") ?: ""
        val suggestion = intent.getStringExtra("SUGGESTION") ?: ""

        displayResults(disease, confidence, severity, imageUri, suggestion)

        binding.btnSave.setOnClickListener {
            val scanResult = ScanResult(
                diseaseName = disease,
                confidence = confidence,
                severity = severity,
                imageUri = imageUri,
                doctorSuggestion = suggestion
            )
            viewModel.saveResult(scanResult)
            finish()
        }

        binding.btnBook.setOnClickListener {
            val intent = Intent(this, DoctorActivity::class.java)
            intent.putExtra("SPECIALIZATION", suggestion)
            startActivity(intent)
        }

        binding.btnShare.setOnClickListener {
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "I just scanned my skin with DermaScan! Result: $disease ($severity risk)")
                type = "text/plain"
            }
            startActivity(Intent.createChooser(shareIntent, "Share Result"))
        }
    }

    private fun displayResults(disease: String, confidence: Float, severity: String, imageUri: String, suggestion: String) {
        binding.tvDiseaseName.text = disease
        binding.tvConfidence.text = "${(confidence * 100).toInt()}%"
        binding.progressConfidence.setProgressWithAnimation(confidence * 100)
        binding.tvSpecialist.text = suggestion
        
        binding.chipSeverity.text = severity
        val colorRes = when (severity) {
            "HIGH" -> R.color.severity_high
            "MEDIUM" -> R.color.severity_medium
            else -> R.color.severity_low
        }
        binding.chipSeverity.chipBackgroundColor = ColorStateList.valueOf(ContextCompat.getColor(this, colorRes))

        Glide.with(this).load(Uri.parse(imageUri)).into(binding.ivCaptured)
    }
}
