
package com.example.myapplication.repository

import com.example.myapplication.Curso
import com.example.myapplication.CursoDao
import kotlinx.coroutines.flow.Flow

class CursoRepository(private val dao: CursoDao) {
    fun getAll(): Flow<List<Curso>> = dao.buscarTodos()
    suspend fun insert(c: Curso) = dao.inserir(c)
    suspend fun update(c: Curso) = dao.atualizar(c)
    suspend fun delete(c: Curso) = dao.excluir(c)
}
