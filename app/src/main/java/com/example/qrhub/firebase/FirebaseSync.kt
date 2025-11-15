package com.example.qrhub.firebase

import com.example.qrhub.data.db.HistoryItem
import javax.inject.Inject
import javax.inject.Singleton
import com.example.qrhub.data.db.ScanHistoryEntity
@Singleton
class FirebaseSync @Inject constructor() {
    suspend fun uploadScanHistory(item: ScanHistoryEntity) {
        // TODO: Upload item to Firestore
    }

    suspend fun syncAll(history: List<ScanHistoryEntity>){

    }

}
