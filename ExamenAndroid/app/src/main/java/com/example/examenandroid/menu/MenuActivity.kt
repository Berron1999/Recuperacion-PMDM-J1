package com.example.examenandroid.menu

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityMenuBinding
import com.example.examenandroid.ejercicio1.Exercise1Activity
import com.example.examenandroid.ejercicio2.Exercise2Activity
import com.example.examenandroid.ejercicio3.PrefsManager
import com.example.examenandroid.ejercicio3.UserPreferencesActivity
import com.example.examenandroid.ejercicio4.Exercise4Activity
import com.example.examenandroid.ejercicio5.Exercise5Activity
import com.example.examenandroid.ejercicio6.Exercise6Activity
import com.example.examenandroid.ejercicio7.LifecycleActivity
import com.example.examenandroid.ejercicio8.Exercise8Activity
import com.google.firebase.auth.FirebaseAuth

/**
 * Menú principal de la app, mostrado tras iniciar sesión correctamente.
 *
 * Saluda al usuario autenticado y muestra 3 tarjetas (ejercicios) en forma de rejilla.
 */
class MenuActivity : AppCompatActivity() {

    // View Binding del layout activity_menu.xml.
    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Inflamos el menú y lo ponemos como contenido de la pantalla.
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Padding para que el contenido no quede bajo las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(binding.menuRoot) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarTarjetas()
    }

    override fun onResume() {
        super.onResume()
        // Se refresca al volver (p. ej. tras cambiar el nombre en Preferencias).
        mostrarSaludo()
    }

    /**
     * Muestra "Hola <usuario>".
     * Prioridad: nombre guardado en Preferencias (Ejercicio 3) > nombre de Firebase (displayName)
     * > correo > "usuario". Así, si el usuario ha puesto su nombre en Preferencias, se ve aquí.
     */
    private fun mostrarSaludo() {
        val user = FirebaseAuth.getInstance().currentUser
        val nombre = PrefsManager.getName(this).takeIf { it.isNotBlank() }
            ?: user?.displayName?.takeIf { it.isNotBlank() }
            ?: user?.email
            ?: "usuario"
        binding.tvGreeting.text = getString(R.string.menu_greeting, nombre)
    }

    /**
     * Asigna la acción de cada tarjeta: cada una abre su ejercicio.
     */
    private fun configurarTarjetas() {
        // Ejercicio 1: abre la lista de empleados de Firestore.
        binding.cardExercise1.setOnClickListener {
            startActivity(Intent(this, Exercise1Activity::class.java))
        }
        // Ejercicio 2: abre la lista de pizzas (Retrofit).
        binding.cardExercise2.setOnClickListener {
            startActivity(Intent(this, Exercise2Activity::class.java))
        }
        // Ejercicio 3: abre la pantalla de preferencias del usuario.
        binding.cardExercise3.setOnClickListener {
            startActivity(Intent(this, UserPreferencesActivity::class.java))
        }
        // Ejercicio 4: abre la lista de películas (Retrofit).
        binding.cardExercise4.setOnClickListener {
            startActivity(Intent(this, Exercise4Activity::class.java))
        }
        // Ejercicio 5: abre la lista de publicaciones (Retrofit).
        binding.cardExercise5.setOnClickListener {
            startActivity(Intent(this, Exercise5Activity::class.java))
        }
        // Ejercicio 6: abre la lista de personajes de Rick and Morty (Retrofit).
        binding.cardExercise6.setOnClickListener {
            startActivity(Intent(this, Exercise6Activity::class.java))
        }
        // Ejercicio 7: abre la demostración del ciclo de vida de una Activity.
        binding.cardExercise7.setOnClickListener {
            startActivity(Intent(this, LifecycleActivity::class.java))
        }
        // Ejercicio 8: abre la lista de personajes de Los Simpson (Retrofit).
        binding.cardExercise8.setOnClickListener {
            startActivity(Intent(this, Exercise8Activity::class.java))
        }
    }
}
