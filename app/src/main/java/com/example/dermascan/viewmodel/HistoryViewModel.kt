package com.example.dermascan.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.dermascan.data.local.ScanDatabase
import com.example.dermascan.data.model.ScanResult
import com.example.dermascan.repository.ScanRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HistoryViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ScanRepository
    val allScans: LiveData<List<ScanResult>>

    init {
        val scanDao = ScanDatabase.getDatabase(application).scanDao()
        repository = ScanRepository(scanDao)
        allScans = repository.allScans
    }

    fun deleteScan(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(id)
        }
    }
}
