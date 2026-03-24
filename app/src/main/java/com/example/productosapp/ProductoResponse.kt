package com.example.productosapp

data class ProductoResponse(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val thumbnail: String
)