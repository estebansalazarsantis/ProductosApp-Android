package com.example.productosapp

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ProductoDao {

    @Insert
    suspend fun insertarProducto(producto: Producto)

    @Query("SELECT * FROM productos ORDER BY id DESC")
    fun obtenerProductos(): LiveData<List<Producto>>
}