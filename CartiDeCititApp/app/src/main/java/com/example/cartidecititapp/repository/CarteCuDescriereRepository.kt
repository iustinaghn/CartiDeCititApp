package com.example.cartidecititapp.repository
import com.example.cartidecititapp.model.CarteCuDescriere
import com.example.cartidecititapp.data.CarteCuDescriereDao


class CarteCuDescriereRepository(private val dao: CarteCuDescriereDao) {

    suspend fun toateCartileCuDescriere(): List<CarteCuDescriere> {
        return dao.getToateCartileCuDescriere()
    }
    suspend fun adaugaCarte(carte: CarteCuDescriere) {
        dao.insertCarte(carte)
    }

    suspend fun stergeCarte(id: Int) {
        dao.deleteCarte(id)
    }

    suspend fun cautaCarte(id: Int): CarteCuDescriere? {
        return dao.getCarteById(id)
    }
}
