
package com.example.myapplication.viewmodel

data class NotasUiState(
    val notas: List<com.example.myapplication.Nota> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
