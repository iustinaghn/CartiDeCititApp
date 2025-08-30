package com.example.cartidecititapp.api

import com.example.cartidecititapp.model.Carte
import com.example.cartidecititapp.api.CarteApi

fun CarteApi.toCarte(): Carte {
    return Carte(
        titlu = this.title,
        autor = this.author_name?.joinToString(", ") ?: "Autor necunoscut",
        descriere = "Publicată în ${this.first_publish_year ?: "?"}"
    )
}
