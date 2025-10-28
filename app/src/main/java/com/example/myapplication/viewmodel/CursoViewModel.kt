
package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapplication.CursoDatabase
import com.example.myapplication.Curso
import com.example.myapplication.repository.CursoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CursoViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: CursoRepository

    private val _uiState = MutableStateFlow(CursosUiState(isLoading = true))
    val uiState: StateFlow<CursosUiState> = _uiState.asStateFlow()

    init {
        val db = CursoDatabase.getDatabase(application)
        repository = CursoRepository(db.cursoDao())

        viewModelScope.launch {
            try {
                repository.getAll().collect { lista ->
                    _uiState.value = CursosUiState(cursos = lista, isLoading = false)
                }
            } catch (e: Exception) {
                _uiState.value = CursosUiState(isLoading = false, errorMessage = e.message)
            }
        }
    }

    fun insert(c: Curso) = viewModelScope.launch { repository.insert(c) }
    fun update(c: Curso) = viewModelScope.launch { repository.update(c) }
    fun delete(c: Curso) = viewModelScope.launch { repository.delete(c) }
}

// Factory to create CursoViewModel with Application
class CursoViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CursoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CursoViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
