package com.example.cartidecititapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class NoteCarte(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val carteId: Int,
    val titluCarte: String,
    val dataFinalizarii: String,
    val impresii: String,
    val citate: String
)
