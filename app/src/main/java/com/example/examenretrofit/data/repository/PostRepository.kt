package com.example.examenretrofit.data.repository

import com.example.examenretrofit.data.model.CharacterDto
import com.example.examenretrofit.data.remote.ProductosApi


class PostRepository(
    private val api: ProductosApi
) {
    suspend fun getProducts(): List<CharacterDto> = api.getProducts().results

}