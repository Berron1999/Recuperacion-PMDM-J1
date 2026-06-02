package com.example.examenandroid.ejercicio6

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityExercise6Binding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * Ejercicio 6: obtiene una lista de personajes de la API de Rick and Morty con Retrofit
 * y la muestra en un RecyclerView.
 *
 * Particularidad: la respuesta viene envuelta en un objeto (CharacterResponse); la lista
 * de personajes está en su propiedad "results".
 */
class Exercise6Activity : AppCompatActivity() {

    private lateinit var binding: ActivityExercise6Binding
    private lateinit var adapter: CharacterAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityExercise6Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.exercise6Root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarRecycler()
        cargarPersonajes()
    }

    /** Prepara el RecyclerView con su adapter y disposición vertical (lista). */
    private fun configurarRecycler() {
        adapter = CharacterAdapter()
        binding.recyclerCharacters.layoutManager = LinearLayoutManager(this)
        binding.recyclerCharacters.adapter = adapter
    }

    /**
     * Lanza la petición GET a la API.
     *
     * enqueue() ejecuta la llamada en segundo plano (no bloquea la interfaz) y avisa por callback:
     *  - onResponse: la petición terminó (puede ser éxito 2xx o error HTTP 4xx/5xx).
     *  - onFailure:  no hubo respuesta (sin red, URL mal, timeout...).
     */
    private fun cargarPersonajes() {
        mostrarCargando(true)

        RetrofitClient.api.getCharacters().enqueue(object : Callback<CharacterResponse> {
            override fun onResponse(
                call: Call<CharacterResponse>,
                response: Response<CharacterResponse>
            ) {
                mostrarCargando(false)

                if (response.isSuccessful) {
                    // La lista real está dentro de "results" del objeto de respuesta.
                    val personajes = response.body()?.results ?: emptyList()
                    adapter.actualizarLista(personajes)
                    mostrarMensaje(if (personajes.isEmpty()) getString(R.string.exercise6_empty) else null)
                } else {
                    // La API respondió, pero con un código de error (p. ej. 404).
                    mostrarMensaje(getString(R.string.exercise6_load_error, "HTTP ${response.code()}"))
                }
            }

            override fun onFailure(call: Call<CharacterResponse>, t: Throwable) {
                mostrarCargando(false)
                mostrarMensaje(getString(R.string.exercise6_load_error, t.localizedMessage))
            }
        })
    }

    /** Muestra u oculta la barra de progreso. */
    private fun mostrarCargando(cargando: Boolean) {
        binding.progressBar.visibility = if (cargando) View.VISIBLE else View.GONE
    }

    /** Muestra un mensaje (error o vacío) o lo oculta si se le pasa null. */
    private fun mostrarMensaje(texto: String?) {
        if (texto == null) {
            binding.tvMensaje.visibility = View.GONE
        } else {
            binding.tvMensaje.text = texto
            binding.tvMensaje.visibility = View.VISIBLE
        }
    }
}
