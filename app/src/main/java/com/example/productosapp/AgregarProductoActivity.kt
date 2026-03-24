package com.example.productosapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AgregarProductoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_producto)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etPrecio = findViewById<EditText>(R.id.etPrecio)

        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnBorrar = findViewById<Button>(R.id.btnBorrar)

        btnGuardar.setOnClickListener {

            val nombre = etNombre.text.toString()
            val precio = etPrecio.text.toString()

            if (nombre.isEmpty() || precio.isEmpty()) {
                Toast.makeText(
                    this,
                    "Debe ingresar nombre y precio",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val intent = Intent()
            intent.putExtra("nombre", nombre)
            intent.putExtra("precio", precio)

            setResult(Activity.RESULT_OK, intent)
            finish()
        }

        btnBorrar.setOnClickListener {
            etNombre.setText("")
            etPrecio.setText("")
        }
    }
}