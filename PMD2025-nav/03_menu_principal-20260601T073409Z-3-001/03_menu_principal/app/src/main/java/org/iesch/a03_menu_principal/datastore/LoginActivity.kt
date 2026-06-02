package org.iesch.a03_menu_principal.datastore

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.iesch.a03_menu_principal.MenuActivity
import org.iesch.a03_menu_principal.databinding.ActivityLoginBinding

enum class ProviderType {
    EMAILYCONTRASENA,
    GOOGLE
}

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        verificarSesionActiva()

        binding.loginButton.setOnClickListener {
            val email = binding.emailEditText.text.toString().trim()
            val password = binding.passwordEditText.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                lifecycleScope.launch {
                    LoginDataStore.saveCredentials(
                        context = applicationContext,
                        email = email,
                        password = "",
                        provider = ProviderType.EMAILYCONTRASENA.name
                    )
                    startMenuActivity()
                }
            } else {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.registerButton.setOnClickListener {
            startActivity(Intent(this, UserRegisterActivity::class.java))
        }
    }

    override fun onStart() {
        super.onStart()
        verificarSesionActiva()
    }

    private fun verificarSesionActiva() {
        lifecycleScope.launch {
            val isLogged = LoginDataStore.isLoggedFlow(applicationContext).first()
            if (isLogged) {
                startMenuActivity()
            }
        }
    }

    private fun startMenuActivity() {
        val intent = Intent(this, MenuActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}
