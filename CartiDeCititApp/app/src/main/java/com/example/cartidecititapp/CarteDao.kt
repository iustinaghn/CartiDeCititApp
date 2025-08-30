package com.example.cartidecititapp

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.cartidecititapp.model.Carte

@Dao
interface CarteDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCarte(carte: Carte)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCarti(carti: List<Carte>)

    @Query("SELECT * FROM carti")
    suspend fun getAllCarti(): List<Carte>

    @Query("SELECT COUNT(*) FROM carti")
    suspend fun getCartiCount(): Int

    @Delete
    suspend fun deleteCarte(carte: Carte)

    @Query("SELECT * FROM carti WHERE isFavorite = 1")
    suspend fun getFavoriteCarti(): List<Carte>

    @Query("UPDATE carti SET isFavorite = 1 WHERE id = :carteId")
    suspend fun adaugaLaFavorite(carteId: Int)

    @Update
    suspend fun updateCarte(carte: Carte)



}
