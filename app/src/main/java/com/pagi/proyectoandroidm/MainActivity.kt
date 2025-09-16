package com.pagi.proyectoandroidm

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val correo = findViewById<EditText>(R.id.edittext_correo)
        val pass = findViewById<EditText>(R.id.edittext_pass)
        val boton_login = findViewById<Button>(R.id.boton_logear)
        val boton_crear_cuenta = findViewById<Button>(R.id.boton_crear_cuenta)

        boton_login.setOnClickListener {
            if (pass.text.toString().isNotEmpty()) {
                if (correo.text.toString().isNotEmpty() &&
                    Patterns.EMAIL_ADDRESS.matcher(correo.text.toString()).matches()
                ) {
                    login_firebase(correo.text.toString(), pass.text.toString())
                } else {
                    Toast.makeText(
                        applicationContext,
                        "Formato de correo incorrecto.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } else {
                Toast.makeText(
                    applicationContext,
                    "Escriba la contraseña.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        boton_crear_cuenta.setOnClickListener {
            DialogoCrearCuenta().show(supportFragmentManager, null)
        }
    }

    private fun login_firebase(correo: String, pass: String) {
        FirebaseAuth.getInstance().signInWithEmailAndPassword(correo, pass)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val intent = Intent(applicationContext, Bienvenida::class.java)
                    intent.putExtra("Correo", task.result.user?.email)
                    intent.putExtra("Proveedor", "Usuario/contraseña")
                    startActivity(intent)
                } else {
                    Toast.makeText(
                        applicationContext,
                        "Usuario/contraseña incorrectos",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }
}
