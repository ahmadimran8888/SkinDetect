package com.example.dermascan.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.dermascan.data.model.ScanResult

@Dao
interface ScanDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScan(scanResult: ScanResult)

    @Query("SELECT * FROM scan_results ORDER BY timestamp DESC")
    fun getAllScans(): LiveData<List<ScanResult>>

    @Query("DELETE FROM scan_results WHERE id = :id")
    suspend fun deleteById(id: Long)
}
