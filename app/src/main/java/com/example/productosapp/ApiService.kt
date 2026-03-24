package com.example.productosapp

import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun obtenerProductos(): Response<ProductosApiResponse>
}