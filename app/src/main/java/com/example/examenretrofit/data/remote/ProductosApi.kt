package com.example.examenretrofit.data.remote

import com.example.examenretrofit.data.model.CharacterDto
import com.example.examenretrofit.data.model.ProductsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductosApi {
    @GET("products")
    suspend fun getProducts(): ProductsResponse
}