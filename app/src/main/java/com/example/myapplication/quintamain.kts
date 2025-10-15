package com.example.myapplication

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

class quintamain : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = CursoDatabase.getDatabase(this)
        val dao = db.cursoDao()

        setContent {
            TelaCursos(dao)
        }
    }
}

@Composable
fun TelaCursos(dao: CursoDao) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var nome by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var concluido by remember { mutableStateOf(false) }

    var listaCursos by remember { mutableStateOf(listOf<Curso>()) }
    var editingId by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(Unit) {
        listaCursos = dao.buscarTodos()
    }

    Scaffold(
            topBar = {
                TopAppBar(
                        title = { Text("Meus Cursos") },
                        navigationIcon = {
                            IconButton(onClick = { (context as? Activity)?.finish() }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                            }
                        }
                )
            }
    ) { paddingValues ->
        Column(
                modifier = Modifier
                        .padding(paddingValues)
                        .padding(16.dp)
        ) {
            OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it },
                    label = { Text("Nome do curso") },
                    modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                    value = descricao,
                    onValueChange = { descricao = it },
                    label = { Text("Descrição (opcional)") },
                    modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                        checked = concluido,
                        onCheckedChange = { concluido = it }
                )
                Text("Concluído?")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                if (editingId == null) {
                    Button(
                            onClick = {
                                if (nome.isNotBlank()) {
                                    val novo = Curso(0, nome.trim(), descricao.trim(), concluido)
                                    scope.launch {
                                        dao.inserir(novo)
                                        listaCursos = dao.buscarTodos()
                                    }
                                    nome = ""
                                    descricao = ""
                                    concluido = false
                                    Toast.makeText(context, "Curso adicionado", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(context, "Preencha o nome do curso", Toast.LENGTH_SHORT).show()
                                }
                            }
                    ) {
                        Text("Salvar Curso")
                    }
                } else {
                    Button(
                            onClick = {
                                val id = editingId
                                if (id != null && nome.isNotBlank()) {
                                    scope.launch {
                                        dao.atualizar(Curso(id, nome.trim(), descricao.trim(), concluido))
                                        listaCursos = dao.buscarTodos()
                                        editingId = null
                                    }
                                    nome = ""
                                    descricao = ""
                                    concluido = false
                                    Toast.makeText(context, "Curso atualizado", Toast.LENGTH_SHORT).show()
                                }
                            }
                    ) {
                        Text("Atualizar")
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    OutlinedButton(
                            onClick = {
                                editingId = null
                                nome = ""
                                descricao = ""
                                concluido = false
                            }
                    ) {
                        Text("Cancelar")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(listaCursos) { curso ->
                    Card(
                            modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                    containerColor = if (curso.concluido) Color(0xFFDDEED6) else Color(0xFFEAF3FF)
                            )
                    ) {
                        Row(
                                modifier = Modifier
                                        .padding(12.dp)
                                        .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                    modifier = Modifier
                                            .weight(1f)
                                            .clickable {
                                                editingId = curso.id
                                                nome = curso.nome
                                                descricao = curso.descricao
                                                concluido = curso.concluido
                                            }
                            ) {
                                Text(curso.nome, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                if (curso.descricao.isNotBlank()) {
                                    Text(curso.descricao, fontSize = 14.sp)
                                }
                                if (curso.concluido) {
                                    Text("✔️ Concluído", fontSize = 12.sp, color = Color(0xFF2E7D32))
                                }
                            }

                            IconButton(onClick = {
                                editingId = curso.id
                                nome = curso.nome
                                descricao = curso.descricao
                                concluido = curso.concluido
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Editar")
                            }

                            IconButton(onClick = {
                                scope.launch {
                                    dao.excluir(curso)
                                    listaCursos = dao.buscarTodos()
                                }
                                if (editingId == curso.id) {
                                    editingId = null
                                    nome = ""
                                    descricao = ""
                                    concluido = false
                                }
                                Toast.makeText(context, "Curso excluído", Toast.LENGTH_SHORT).show()
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = "Excluir", tint = Color.Red)
                            }
                        }
                    }
                }
            }
        }
    }
}
