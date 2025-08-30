package com.example.cartidecititapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NoteDao {
    @Insert
    suspend fun insertNote(note: NoteCarte)

    @Query("SELECT * FROM NoteCarte ORDER BY id DESC")
    suspend fun getAllNotes(): List<NoteCarte>
}
