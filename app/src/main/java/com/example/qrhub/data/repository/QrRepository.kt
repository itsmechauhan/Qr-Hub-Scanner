package com.example.qrhub.data.repository

import com.example.qrhub.data.db.ScanHistoryDao
import com.example.qrhub.data.db.ScanHistoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton  // ✅ Add this
class QrRepository @Inject constructor(
    private val dao: ScanHistoryDao
) {
    fun getAllHistory(): Flow<List<ScanHistoryEntity>> = dao.getAllHistory()

    suspend fun insertHistory(item: ScanHistoryEntity) = dao.insertHistory(item)

    suspend fun deleteHistory(id: Int) = dao.deleteById(id)

    suspend fun clearAll() = dao.clearAll()
}
