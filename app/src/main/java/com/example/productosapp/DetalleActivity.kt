package com.example.productosapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val tvNombre = findViewById<TextView>(R.id.tvNombreDetalle)
        val tvPrecio = findViewById<TextView>(R.id.tvPrecioDetalle)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        val nombre = intent.getStringExtra("nombre")
        val precio = intent.getStringExtra("precio")

        tvNombre.text = "Nombre: $nombre"
        tvPrecio.text = "Precio: $precio"

        btnVolver.setOnClickListener {
            finish()
        }
    }
}