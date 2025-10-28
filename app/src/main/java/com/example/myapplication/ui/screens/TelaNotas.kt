
package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.viewmodel.NotaViewModel
import com.example.myapplication.viewmodel.NotaViewModelFactory
import androidx.compose.ui.platform.LocalContext

@Composable
fun TelaNotas() {
    val context = LocalContext.current.applicationContext as android.app.Application
    val factory = NotaViewModelFactory(context)
    val vm: NotaViewModel = viewModel(factory = factory)
    val uiState = vm.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Notas (MVVM)")
        Button(onClick = {
            vm.insert(com.example.myapplication.Nota(titulo = "Nova Nota", descricao = "Descrição", isProva = false))
        }, modifier = Modifier.padding(vertical = 8.dp)) {
            Text("Adicionar Nota Exemplo")
        }

        if (uiState.value.isLoading) {
            Text(text = "Carregando...")
        } else if (uiState.value.errorMessage != null) {
            Text(text = "Erro: ${'$'}{uiState.value.errorMessage}")
        } else {
            LazyColumn {
                items(uiState.value.notas) { nota ->
                    Text(text = "${'$'}{nota.id}: ${'$'}{nota.titulo} - ${'$'}{nota.descricao}", modifier = Modifier.padding(4.dp))
                }
            }
        }
    }
}
