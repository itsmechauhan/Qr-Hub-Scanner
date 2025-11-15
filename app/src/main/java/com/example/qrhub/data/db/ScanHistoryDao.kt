package com.example.qrhub.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ScanHistoryDao {

    // Insert a new history record (scanned or generated)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(item: ScanHistoryEntity)

    // Fetch all records ordered by latest first
    @Query("SELECT * FROM scan_history ORDER BY id DESC")
    fun getAllHistory(): Flow<List<ScanHistoryEntity>>

    // Delete a single record by ID
    @Query("DELETE FROM scan_history WHERE id = :id")
    suspend fun deleteById(id: Int)

    // Clear all records
    @Query("DELETE FROM scan_history")
    suspend fun clearAll()
}
