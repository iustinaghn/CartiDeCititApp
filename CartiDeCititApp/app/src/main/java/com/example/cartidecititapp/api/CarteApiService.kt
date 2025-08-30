package com.example.cartidecititapp.api

import com.example.cartidecititapp.api.CarteApi
import retrofit2.http.GET
import retrofit2.http.Query

interface CarteApiService {
    @GET("search.json")
    suspend fun cautaCarti(@Query("q") query: String): CarteApiResponse
}

data class CarteApiResponse(
    val docs: List<CarteApi>
)
