package com.example.cartidecititapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "carti")
data class Carte(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val titlu: String,
    val autor: String,
    val descriere: String = "",
    val isFavorite: Boolean = false
)
