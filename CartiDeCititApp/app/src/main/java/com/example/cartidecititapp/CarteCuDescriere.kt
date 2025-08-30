package com.example.cartidecititapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cartecudescriere")
data class CarteCuDescriere(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titlu: String,
    val descriere: String
)
