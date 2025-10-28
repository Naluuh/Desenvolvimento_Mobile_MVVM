
package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapplication.NotaDatabase
import com.example.myapplication.Nota
import com.example.myapplication.repository.NotaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NotaViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: NotaRepository

    private val _uiState = MutableStateFlow(NotasUiState(isLoading = true))
    val uiState: StateFlow<NotasUiState> = _uiState.asStateFlow()

    init {
        val db = NotaDatabase.getDatabase(application)
        repository = NotaRepository(db.notaDao())

        viewModelScope.launch {
            try {
                repository.getAll().collect { lista ->
                    _uiState.value = NotasUiState(notas = lista, isLoading = false)
                }
            } catch (e: Exception) {
                _uiState.value = NotasUiState(isLoading = false, errorMessage = e.message)
            }
        }
    }

    fun insert(n: Nota) = viewModelScope.launch { repository.insert(n) }
    fun delete(n: Nota) = viewModelScope.launch { repository.delete(n) }
}

// Factory to create NotaViewModel with Application
class NotaViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotaViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
