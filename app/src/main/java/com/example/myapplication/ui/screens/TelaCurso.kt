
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
import com.example.myapplication.viewmodel.CursoViewModel
import com.example.myapplication.viewmodel.CursoViewModelFactory
import androidx.compose.ui.platform.LocalContext

@Composable
fun TelaCursos() {
    val context = LocalContext.current.applicationContext as android.app.Application
    val factory = CursoViewModelFactory(context)
    val vm: CursoViewModel = viewModel(factory = factory)
    val uiState = vm.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Cursos (MVVM)")
        Button(onClick = {
            // exemplo: inserir um curso de demonstração
            vm.insert(com.example.myapplication.Curso(nome = "Novo Curso", descricao = "Descrição", concluido = false))
        }, modifier = Modifier.padding(vertical = 8.dp)) {
            Text("Adicionar Curso Exemplo")
        }

        if (uiState.value.isLoading) {
            Text(text = "Carregando...")
        } else if (uiState.value.errorMessage != null) {
            Text(text = "Erro: ${'$'}{uiState.value.errorMessage}")
        } else {
            LazyColumn {
                items(uiState.value.cursos) { curso ->
                    Text(text = "${'$'}{curso.id}: ${'$'}{curso.nome} - ${'$'}{curso.descricao}", modifier = Modifier.padding(4.dp))
                }
            }
        }
    }
}
