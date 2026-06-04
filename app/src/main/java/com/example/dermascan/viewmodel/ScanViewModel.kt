package com.example.dermascan.viewmodel

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.dermascan.data.local.ScanDatabase
import com.example.dermascan.data.model.ScanResult
import com.example.dermascan.ml.DermaScanClassifier
import com.example.dermascan.repository.ScanRepository
import com.example.dermascan.utils.DoctorMapper
import com.example.dermascan.utils.ImageUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ScanViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ScanRepository
    private val classifier: DermaScanClassifier = DermaScanClassifier(application)
    
    private val _scanResult = MutableLiveData<ScanResult>()
    val scanResult: LiveData<ScanResult> = _scanResult

    init {
        val scanDao = ScanDatabase.getDatabase(application).scanDao()
        repository = ScanRepository(scanDao)
    }

    fun analyzeImage(bitmap: Bitmap) {
        viewModelScope.launch(Dispatchers.Default) {
            val result = classifier.classifyImage(bitmap)
            val disease = result.first
            val confidence = result.second
            val severity = DoctorMapper.getSeverity(disease, confidence)
            val suggestion = DoctorMapper.getSpecialistType(disease)
            val imageUri = ImageUtils.saveBitmap(getApplication(), bitmap)

            val scanEntry = ScanResult(
                imageUri = imageUri.toString(),
                diseaseName = disease,
                confidence = confidence,
                severity = severity,
                doctorSuggestion = suggestion
            )
            _scanResult.postValue(scanEntry)
        }
    }

    fun saveResult(scanResult: ScanResult) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(scanResult)
        }
    }

    override fun onCleared() {
        super.onCleared()
        classifier.close()
    }
}
