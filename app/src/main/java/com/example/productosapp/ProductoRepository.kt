package com.example.productosapp

import androidx.lifecycle.LiveData

class ProductoRepository(private val productoDao: ProductoDao) {

    val productos: LiveData<List<Producto>> = productoDao.obtenerProductos()

    suspend fun insertarProducto(producto: Producto) {
        productoDao.insertarProducto(producto)
    }
}