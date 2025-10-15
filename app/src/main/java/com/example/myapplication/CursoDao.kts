package com.example.myapplication

import androidx.room.*

@Dao
interface CursoDao {

    @Insert
    suspend fun inserir(curso: Curso)

    @Update
    suspend fun atualizar(curso: Curso)

    @Delete
    suspend fun excluir(curso: Curso)

    @Query("SELECT * FROM cursos")
    suspend fun buscarTodos(): List<Curso>
}
