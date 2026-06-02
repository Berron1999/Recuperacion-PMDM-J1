package org.iesch.a03_menu_principal

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.iesch.a03_menu_principal.API.PizzasMain

import org.iesch.a03_menu_principal.databinding.ActivityMenuBinding
import org.iesch.a03_menu_principal.datastore.LoginActivity
import org.iesch.a03_menu_principal.datastore.LoginDataStore
import org.iesch.a03_menu_principal.preferences.UserPreferencesActivity
import org.iesch.a03_menu_principal.preferences.UserPreferencesManager

class MenuActivity : AppCompatActivity() {
    lateinit var binding: ActivityMenuBinding
    private var currentUserEmail: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        // Aplicar tema antes de crear la vista
        lifecycleScope.launch {
            currentUserEmail = LoginDataStore.getEmailFlow(applicationContext).first()
            currentUserEmail?.let { email ->
                val isDarkMode = UserPreferencesManager.getDarkModeFlow(applicationContext, email).first()
                val mode = if (isDarkMode) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
                AppCompatDelegate.setDefaultNightMode(mode)
                delegate.applyDayNight()
            }
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Verificar sesión y mostrar bienvenida
        lifecycleScope.launch {
            val logged = LoginDataStore.isLoggedFlow(applicationContext).first()
            if (!logged) {
                // Si no hay sesión, redirigir a LoginActivity
                startActivity(Intent(this@MenuActivity, LoginActivity::class.java))
                finish()
                return@launch
            }
            // Si está logueado, mostrar el email/nombre guardado
            val email = LoginDataStore.getEmailFlow(applicationContext).first() ?: "usuario"
            binding.TVBienvenida.text = "Hola $email"
        }


        binding.btnUserPreferences.setOnClickListener {
            irAUserPreferences()
        }
        binding.btnAny.setOnClickListener {
            iraApi()
        }

        // LOGOUT: Limpia SOLO credenciales, NO preferencias
        // Las preferencias de tema, idioma, etc. se mantienen en UserPreferencesManager

    }

    override fun onResume() {
        super.onResume()
        // Recargar el tema cuando volvemos de Settings o UserPreferences
        lifecycleScope.launch {
            currentUserEmail?.let { email ->
                val isDarkMode = UserPreferencesManager.getDarkModeFlow(applicationContext, email).first()
                val mode = if (isDarkMode) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
                AppCompatDelegate.setDefaultNightMode(mode)
            }
        }
    }



    private fun irAUserPreferences() {
        startActivity(Intent(this, UserPreferencesActivity::class.java))
    }
    private fun iraApi(){
        startActivity(Intent(this, PizzasMain::class.java))
    }
}