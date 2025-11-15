package com.example.qrhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.qrhub.data.db.ScanHistoryEntity
import com.example.qrhub.data.repository.QrRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val repository: QrRepository
) : ViewModel() {

    private val _historyList = MutableStateFlow<List<ScanHistoryEntity>>(emptyList())
    val historyList: StateFlow<List<ScanHistoryEntity>> = _historyList.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllHistory().collectLatest { items ->
                _historyList.value = items
            }
        }
    }

    fun deleteItem(id: Int) = viewModelScope.launch {
        repository.deleteHistory(id)
    }

    fun clearAll() = viewModelScope.launch {
        repository.clearAll()
    }

    fun addHistory(content: String, type: String) = viewModelScope.launch {
        repository.insertHistory(ScanHistoryEntity(content = content, type = type))
    }
}
