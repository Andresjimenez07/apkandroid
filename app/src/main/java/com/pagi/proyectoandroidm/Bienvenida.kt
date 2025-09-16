package com.pagi.proyectoandroidm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Bienvenida : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bienvenida)

        val correo = findViewById<TextView>(R.id.correo_usuario)
        val proveedor = findViewById<TextView>(R.id.proveedor_servicio)
        val boton_salir = findViewById<Button>(R.id.boton_salir)

        val intent = intent
        correo.text = "Correo: " + intent.getStringExtra("Correo")
        proveedor.text = "Proveedor: " + intent.getStringExtra("Proveedor")

        boton_salir.setOnClickListener {
            val salirIntent = Intent(applicationContext, MainActivity::class.java)
            startActivity(salirIntent)
        }
    }
}
