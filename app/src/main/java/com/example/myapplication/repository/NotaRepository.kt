
package com.example.myapplication.repository

import com.example.myapplication.Nota
import com.example.myapplication.NotaDao
import kotlinx.coroutines.flow.Flow

class NotaRepository(private val dao: NotaDao) {
    fun getAll(): Flow<List<Nota>> = dao.buscarTodos()
    suspend fun insert(n: Nota) = dao.inserir(n)
    suspend fun delete(n: Nota) = dao.excluir(n)
}
