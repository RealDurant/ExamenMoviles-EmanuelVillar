package com.example.examenretrofit.data.model

data class ProductsResponse(
    val page: Int,
    val per_page: Int,
    val total: Int,
    val total_pages: Int,
    val results: List<CharacterDto>
)