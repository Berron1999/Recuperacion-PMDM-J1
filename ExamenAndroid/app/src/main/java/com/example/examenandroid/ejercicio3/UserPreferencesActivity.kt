package com.example.examenandroid.ejercicio3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityUserPreferencesBinding

/**
 * Ejercicio 3: pantalla de preferencias del usuario.
 *
 * Permite editar el nombre, el modo oscuro y las notificaciones; todo se guarda en
 * SharedPreferences (por usuario) a través de PrefsManager.
 */
class UserPreferencesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserPreferencesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityUserPreferencesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.prefsRoot) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        cargarPreferencias()
        configurarAcciones()
    }

    /** Carga en la interfaz los valores guardados previamente. */
    private fun cargarPreferencias() {
        binding.etName.setText(PrefsManager.getName(this))
        binding.switchDarkMode.isChecked = PrefsManager.isDarkMode(this)
        binding.switchNotifications.isChecked = PrefsManager.areNotificationsEnabled(this)
    }

    /** Configura los listeners para guardar cada preferencia cuando el usuario la cambia. */
    private fun configurarAcciones() {
        // Guardar el nombre al pulsar el botón.
        binding.btnSaveName.setOnClickListener {
            val nombre = binding.etName.text?.toString()?.trim().orEmpty()
            PrefsManager.setName(this, nombre)
            Toast.makeText(this, R.string.pref_saved, Toast.LENGTH_SHORT).show()
        }

        // Modo oscuro: guardar la preferencia y aplicar el tema al momento.
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            PrefsManager.setDarkMode(this, isChecked)
            // applyTheme recrea la Activity para reflejar el cambio de tema inmediatamente.
            PrefsManager.applyTheme(isChecked)
        }

        // Notificaciones: solo guardamos la preferencia.
        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            PrefsManager.setNotifications(this, isChecked)
        }
    }
}
