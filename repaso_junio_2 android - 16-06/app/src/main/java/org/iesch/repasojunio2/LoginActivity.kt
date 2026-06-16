package org.iesch.repasojunio2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import org.iesch.repasojunio2.databinding.ActivityLoginBinding
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    // ViewBinding para acceder a las vistas del layout
    private lateinit var binding: ActivityLoginBinding

    // Instancia del servicio de autenticación
    private val authService = AuthService()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflamos el layout con ViewBinding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Si ya hay un usuario logueado, vamos directo al menú
        if (authService.usuarioActual != null) {
            navegarAlMenu()
            return
        }

        // Botón de registro en Firebase
        binding.btnRegistro.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Usamos lifecycleScope para llamar a la función suspendida
            lifecycleScope.launch {
                val usuario = authService.registroEnFirebase(email, password)
                if (usuario != null) {
                    // Registro correcto, vamos al menú
                    navegarAlMenu()
                } else {
                    // Error en el registro
                    Toast.makeText(
                        this@LoginActivity,
                        "Error al registrarse",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        // Botón de login con usuario existente
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val usuario = authService.loginEnFirebase(email, password)
                if (usuario != null) {
                    // Login correcto, vamos al menú
                    navegarAlMenu()
                } else {
                    // Error en el login
                    Toast.makeText(
                        this@LoginActivity,
                        "Error al iniciar sesión",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    // Función que navega al MenuActivity cerrando el Login
    private fun navegarAlMenu() {
        val intent = Intent(this, MenuActivity::class.java)
        startActivity(intent)
        // Cerramos el Login para que no se pueda volver atrás
        finish()
    }
}