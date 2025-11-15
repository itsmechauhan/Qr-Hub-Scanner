package com.example.qrhub

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.airbnb.lottie.LottieAnimationView
import com.example.qrhub.data.db.ScanHistoryEntity
import com.example.qrhub.data.repository.QrRepository
import com.example.qrhub.firebase.FirebaseAnalyticsHelper
import com.example.qrhub.firebase.FirebaseSync
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: QrRepository,
    private val firebaseSync: FirebaseSync,
    private val analyticsHelper: FirebaseAnalyticsHelper
) : ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    private val _scanHistory = MutableStateFlow<List<ScanHistoryEntity>>(emptyList())
    val scanHistory = _scanHistory.asStateFlow()

    private val _scanCount = MutableStateFlow(0)
    val scanCount = _scanCount.asStateFlow()

    private val _generateCount = MutableStateFlow(0)
    val generateCount = _generateCount.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllHistory().collect {
                _scanHistory.value = it
                _scanCount.value = it.size
            }
        }

        // Splash delay simulation
        viewModelScope.launch {
            kotlinx.coroutines.delay(2000)
            _isLoading.value = false
        }
    }

    fun addScanResult(content: String, type: String) {
        viewModelScope.launch {
            val newItem = ScanHistoryEntity(
                content = content,
                type = type
                )
            repository.insertHistory(newItem)
            firebaseSync.uploadScanHistory(newItem)
            analyticsHelper.logScanEvent(type)
        }
    }

    fun addGeneratedQR(content: String) {
        viewModelScope.launch {
            val newItem = ScanHistoryEntity(
                content = content,
                type = "Generated")
            repository.insertHistory(newItem)
            firebaseSync.uploadScanHistory(newItem)
            analyticsHelper.logGenerateEvent()
            _generateCount.value += 1
        }
    }

    fun deleteAllHistory() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }

    fun syncWithFirebase() {
        viewModelScope.launch {
            firebaseSync.syncAll(_scanHistory.value)
        }
    }
}
