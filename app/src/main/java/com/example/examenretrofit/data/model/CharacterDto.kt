package com.example.examenretrofit.data.model


data class CharacterDto(
    val _id: String,
    val name: String,
    val description: String?,
    val price: Double?,
    val category: String?,
    val image: String?,
    val active: Boolean


)