package com.example.productosapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var btnAgregar: Button
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: ProductoAdapter
    private lateinit var viewModel: ProductoViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnAgregar = findViewById(R.id.btnAgregar)
        recycler = findViewById(R.id.recyclerProductos)

        adapter = ProductoAdapter(mutableListOf())
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        viewModel = ViewModelProvider(this)[ProductoViewModel::class.java]

        btnAgregar.setOnClickListener {
            val intent = Intent(this, AgregarProductoActivity::class.java)
            startActivityForResult(intent, 1)
        }

        viewModel.productos.observe(this) { lista ->
            adapter.actualizarLista(lista)
        }
        viewModel.obtenerProductosDesdeApi()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 1 && resultCode == Activity.RESULT_OK && data != null) {

            val nombre = data.getStringExtra("nombre") ?: ""
            val precio = data.getStringExtra("precio") ?: ""

            if (nombre.isNotEmpty() && precio.isNotEmpty()) {
                val producto = Producto(nombre = nombre, precio = precio)
                viewModel.agregarProducto(producto)
            }
        }
    }
}