
package com.example.myapplication.viewmodel

data class CursosUiState(
    val cursos: List<com.example.myapplication.Curso> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
