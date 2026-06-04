package com.example.dermascan.repository

import androidx.lifecycle.LiveData
import com.example.dermascan.data.local.ScanDao
import com.example.dermascan.data.model.ScanResult

class ScanRepository(private val scanDao: ScanDao) {
    val allScans: LiveData<List<ScanResult>> = scanDao.getAllScans()

    suspend fun insert(scanResult: ScanResult) {
        scanDao.insertScan(scanResult)
    }

    suspend fun delete(id: Long) {
        scanDao.deleteById(id)
    }
}
