package org.iesch.repasojunio2

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.firebase.auth.FirebaseAuth
import org.iesch.repasojunio2.databinding.ActivityPreferenciasBinding

class PreferenciasActivity : AppCompatActivity() {

    // ViewBinding para acceder a las vistas del layout
    private lateinit var binding: ActivityPreferenciasBinding

    // SharedPreferences con el uid del usuario como nombre del archivo
    // Así las preferencias son únicas por usuario
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPreferenciasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtenemos el uid del usuario logueado para las preferencias personalizadas
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "anonimo"

        // Creamos el archivo de SharedPreferences con el uid del usuario
        prefs = getSharedPreferences("prefs_$uid", Context.MODE_PRIVATE)

        // Cargamos los valores guardados previamente
        cargarPreferencias()

        // Botón guardar nombre
        binding.btnGuardarNombre.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            // Guardamos el nombre en SharedPreferences
            prefs.edit().putString("nombre", nombre).apply()
        }

        // Switch modo oscuro
        binding.switchModoOscuro.setOnCheckedChangeListener { _, isChecked ->
            // Guardamos la preferencia
            prefs.edit().putBoolean("modo_oscuro", isChecked).apply()

            // Aplicamos el tema oscuro o claro inmediatamente en toda la app
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Switch notificaciones: solo guardamos la preferencia
        binding.switchNotificaciones.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("notificaciones", isChecked).apply()
        }
    }

    // Cargamos los valores guardados y los mostramos en la UI
    private fun cargarPreferencias() {
        // Cargamos el nombre guardado
        binding.etNombre.setText(prefs.getString("nombre", ""))

        // Cargamos el estado del modo oscuro
        binding.switchModoOscuro.isChecked = prefs.getBoolean("modo_oscuro", false)

        // Cargamos el estado de las notificaciones
        binding.switchNotificaciones.isChecked = prefs.getBoolean("notificaciones", false)
    }
}