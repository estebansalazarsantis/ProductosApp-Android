package com.example.productosapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ProductoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductoRepository
    val productos: LiveData<List<Producto>>

    init {
        val dao = AppDatabase.getDatabase(application).productoDao()
        repository = ProductoRepository(dao)
        productos = repository.productos
    }

    fun agregarProducto(producto: Producto) {
        viewModelScope.launch {
            repository.insertarProducto(producto)
        }
    }

    fun obtenerProductosDesdeApi() {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.obtenerProductos()
                if (response.isSuccessful) {
                    val productosApi = response.body()?.products ?: emptyList()

                    for (productoApi in productosApi) {
                        val producto = Producto(
                            nombre = productoApi.title,
                            precio = productoApi.price.toString()
                        )
                        repository.insertarProducto(producto)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}