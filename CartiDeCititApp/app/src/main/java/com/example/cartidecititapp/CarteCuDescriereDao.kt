package com.example.cartidecititapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.cartidecititapp.model.CarteCuDescriere

@Dao
interface CarteCuDescriereDao {
    @Insert
    suspend fun insertCarte(carte: CarteCuDescriere)

    @Query("SELECT * FROM cartecudescriere")
    fun getToateCartileCuDescriere(): List<CarteCuDescriere>

    @Query("DELETE FROM cartecudescriere WHERE id = :id")
    suspend fun deleteCarte(id: Int)

    @Query("SELECT * FROM cartecudescriere WHERE id = :id")
    suspend fun getCarteById(id: Int): CarteCuDescriere?
}
