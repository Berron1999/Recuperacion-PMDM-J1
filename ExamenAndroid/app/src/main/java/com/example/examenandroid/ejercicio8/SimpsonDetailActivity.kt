package com.example.examenandroid.ejercicio8

import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivitySimpsonDetailBinding

/**
 * Pantalla de detalle de un personaje de Los Simpson (Ejercicio 8).
 *
 * Recibe el personaje pulsado a través del Intent (como Serializable) y muestra
 * su imagen en grande junto con el nombre, la ocupación y el estado.
 */
class SimpsonDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySimpsonDetailBinding

    companion object {
        // Clave del extra del Intent con el que se recibe el personaje.
        const val EXTRA_PERSONAJE = "extra_personaje"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySimpsonDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.detailRoot) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Recuperamos el personaje del Intent (forma recomendada según la versión de Android).
        val personaje = obtenerPersonaje()
        if (personaje == null) {
            finish() // Si no llegó nada, cerramos.
            return
        }

        mostrarPersonaje(personaje)
    }

    /** Lee el personaje del Intent usando la API adecuada según la versión de Android. */
    private fun obtenerPersonaje(): SimpsonCharacter? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra(EXTRA_PERSONAJE, SimpsonCharacter::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra(EXTRA_PERSONAJE) as? SimpsonCharacter
        }
    }

    /** Vuelca los datos del personaje en las vistas del detalle. */
    private fun mostrarPersonaje(personaje: SimpsonCharacter) {
        binding.tvNombre.text = personaje.name
        binding.tvOcupacion.text = getString(R.string.exercise8_detail_occupation, personaje.occupation.orEmpty())
        binding.tvEstado.text = getString(R.string.exercise8_detail_status, personaje.status.orEmpty())

        // La edad puede venir nula; si es así, mostramos "?" para no dejar el campo vacío.
        binding.tvEdad.text = getString(R.string.exercise8_detail_age, personaje.age?.toString() ?: "?")
        binding.tvGenero.text = getString(R.string.exercise8_detail_gender, personaje.gender.orEmpty())

        // Campos opcionales: si no vienen, ocultamos la vista en lugar de mostrarla vacía.
        mostrarOpcional(binding.tvNacimiento, personaje.birthdate) {
            getString(R.string.exercise8_detail_birthdate, it)
        }

        // Descripción: ocultamos también su cabecera si no hay texto.
        val hayDescripcion = !personaje.description.isNullOrBlank()
        binding.tvDescripcionLabel.visibility = if (hayDescripcion) View.VISIBLE else View.GONE
        binding.tvDescripcion.visibility = if (hayDescripcion) View.VISIBLE else View.GONE
        binding.tvDescripcion.text = personaje.description

        // Frases célebres: una por línea con viñeta. Ocultamos la sección si no hay ninguna.
        val frases = personaje.phrases.orEmpty().filter { it.isNotBlank() }
        val hayFrases = frases.isNotEmpty()
        binding.tvFrasesLabel.visibility = if (hayFrases) View.VISIBLE else View.GONE
        binding.tvFrases.visibility = if (hayFrases) View.VISIBLE else View.GONE
        binding.tvFrases.text = frases.joinToString("\n") { "• $it" }

        binding.ivPersonaje.load(personaje.imageUrl()) {
            crossfade(true)
            placeholder(R.mipmap.ic_launcher)
            error(R.mipmap.ic_launcher)
        }
    }

    /**
     * Muestra un TextView con el valor formateado, o lo oculta si el valor está vacío.
     */
    private fun mostrarOpcional(vista: android.widget.TextView, valor: String?, formato: (String) -> String) {
        if (valor.isNullOrBlank()) {
            vista.visibility = View.GONE
        } else {
            vista.visibility = View.VISIBLE
            vista.text = formato(valor)
        }
    }
}
