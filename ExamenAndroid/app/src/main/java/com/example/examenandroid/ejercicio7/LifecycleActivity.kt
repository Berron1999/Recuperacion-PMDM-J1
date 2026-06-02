package com.example.examenandroid.ejercicio7

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examenandroid.databinding.ActivityLifecycleBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Ejercicio 7: demostración del CICLO DE VIDA de una Activity.
 *
 * Sobrescribe todos los métodos del ciclo de vida (onCreate, onStart, onResume,
 * onPause, onStop, onRestart, onDestroy). Cada uno deja constancia de su llamada:
 *  - en el Logcat (Log.d con la etiqueta TAG), y
 *  - en un registro visible en pantalla.
 *
 * Para verlo: gira la pantalla, pulsa Inicio (Home) y vuelve, o pulsa Atrás.
 * Cada acción provoca una secuencia distinta de llamadas.
 */
class LifecycleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLifecycleBinding

    companion object {
        // Etiqueta para filtrar los mensajes en el Logcat.
        private const val TAG = "CicloDeVida"

        /**
         * Registro de eventos GUARDADO de forma estática (a nivel de proceso).
         * Así sobrevive a la recreación de la Activity (p. ej. al girar la pantalla),
         * lo que permite VER en pantalla la secuencia onPause→onStop→onDestroy→onCreate...
         */
        private val eventos = mutableListOf<String>()

        private val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    }

    /**
     * Registra un evento del ciclo de vida: lo escribe en el Logcat y en pantalla.
     */
    private fun registrar(metodo: String) {
        Log.d(TAG, metodo)
        eventos.add("${hora.format(Date())}  →  $metodo")
        // Si la vista ya está inflada, refrescamos el texto en pantalla.
        if (::binding.isInitialized) {
            pintarRegistro()
        }
    }

    /** Vuelca todos los eventos en el TextView y baja el scroll al último. */
    private fun pintarRegistro() {
        binding.tvLog.text = eventos.joinToString("\n")
        binding.scrollLog.post {
            binding.scrollLog.fullScroll(android.view.View.FOCUS_DOWN)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLifecycleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.lifecycleRoot) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // El botón vacía el registro para empezar a observar desde cero.
        binding.btnLimpiar.setOnClickListener {
            eventos.clear()
            pintarRegistro()
        }

        registrar("onCreate()")
        pintarRegistro()
    }

    override fun onStart() {
        super.onStart()
        registrar("onStart()")
    }

    override fun onResume() {
        super.onResume()
        registrar("onResume()")
    }

    override fun onPause() {
        super.onPause()
        registrar("onPause()")
    }

    override fun onStop() {
        super.onStop()
        registrar("onStop()")
    }

    override fun onRestart() {
        super.onRestart()
        registrar("onRestart()")
    }

    override fun onDestroy() {
        super.onDestroy()
        registrar("onDestroy()")
    }
}
