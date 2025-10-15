package com.example.myapplication

import androidx.room.*

@Dao
interface NotaDao {

    @Insert
    suspend fun inserir(nota: Nota)

    @Delete
    suspend fun excluir(nota: Nota)

    @Query("SELECT * FROM notas")
    suspend fun buscarTodos(): List<Nota>
}
