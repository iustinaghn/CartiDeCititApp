package com.example.cartidecititapp.repository

import androidx.lifecycle.LiveData
import com.example.cartidecititapp.CarteDao
import com.example.cartidecititapp.model.Carte

class CarteRepository(private val dao: CarteDao) {
    suspend fun insertCarte(carte: Carte) = dao.insertCarte(carte)
    suspend fun insertCarti(carti: List<Carte>) = dao.insertCarti(carti)
    suspend fun getAllCarti(): List<Carte> = dao.getAllCarti()
    suspend fun getCartiCount(): Int = dao.getCartiCount()
    suspend fun getFavoriteCarti(): List<Carte> = dao.getFavoriteCarti()
    suspend fun adaugaLaFavorite(carteId: Int) = dao.adaugaLaFavorite(carteId)
    suspend fun stergeCarte(carte: Carte) = dao.deleteCarte(carte)
    suspend fun updateCarte(carte: Carte) = dao.updateCarte(carte)




}
