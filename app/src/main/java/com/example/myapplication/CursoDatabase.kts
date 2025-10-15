package com.example.myapplication

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Curso::class], version = 1)
abstract class CursoDatabase : RoomDatabase() {

    abstract fun cursoDao(): CursoDao

    companion object {
        @Volatile
        private var INSTANCE: CursoDatabase? = null

        fun getDatabase(context: Context): CursoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                        context.applicationContext,
                        CursoDatabase::class.java,
                        "curso_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
