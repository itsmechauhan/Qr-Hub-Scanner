package com.example.qrhub.data.repository

import com.example.qrhub.data.db.ScanHistoryDao
import com.example.qrhub.data.db.ScanHistoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ScanRepository @Inject constructor(
    private val dao: ScanHistoryDao
) {

    // Get all history as Flow
    fun getAllHistory(): Flow<List<ScanHistoryEntity>> = dao.getAllHistory()

    // Insert new record
    suspend fun insert(entity: ScanHistoryEntity) = dao.insertHistory(entity)

    // Clear all
    suspend fun clearAll() = dao.clearAll()
}
