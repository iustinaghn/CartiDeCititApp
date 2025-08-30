package com.example.cartidecititapp.repository

import com.example.cartidecititapp.NoteCarte
import com.example.cartidecititapp.NoteDao

class NoteRepository(private val noteDao: NoteDao) {
    suspend fun insertNote(note: NoteCarte) = noteDao.insertNote(note)
    suspend fun getAllNotes(): List<NoteCarte> = noteDao.getAllNotes()
}
