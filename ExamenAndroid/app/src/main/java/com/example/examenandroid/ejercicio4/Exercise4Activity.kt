package com.example.examenandroid.ejercicio4

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityExercise4Binding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * Ejercicio 4: obtiene una lista de películas de la API de DevsAPIHub con Retrofit
 * y la muestra en un RecyclerView. Mismo patrón que el Ejercicio 2 (pizzas).
 */
class Exercise4Activity : AppCompatActivity() {

    private lateinit var binding: ActivityExercise4Binding
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityExercise4Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.exercise4Root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarRecycler()
        cargarPeliculas()
    }

    /** Prepara el RecyclerView con su adapter y disposición vertical (lista). */
    private fun configurarRecycler() {
        adapter = MovieAdapter()
        binding.recyclerMovies.layoutManager = LinearLayoutManager(this)
        binding.recyclerMovies.adapter = adapter
    }

    /**
     * Lanza la petición GET a la API.
     *
     * enqueue() ejecuta la llamada en segundo plano (no bloquea la interfaz) y avisa por callback:
     *  - onResponse: la petición terminó (puede ser éxito 2xx o error HTTP 4xx/5xx).
     *  - onFailure:  no hubo respuesta (sin red, URL mal, timeout...).
     */
    private fun cargarPeliculas() {
        mostrarCargando(true)

        RetrofitClient.api.getMovies().enqueue(object : Callback<List<Movie>> {
            override fun onResponse(call: Call<List<Movie>>, response: Response<List<Movie>>) {
                mostrarCargando(false)

                if (response.isSuccessful) {
                    // body() contiene la lista de películas ya convertida desde el JSON.
                    val movies = response.body() ?: emptyList()
                    adapter.actualizarLista(movies)
                    mostrarMensaje(if (movies.isEmpty()) getString(R.string.exercise4_empty) else null)
                } else {
                    // La API respondió, pero con un código de error (p. ej. 404).
                    mostrarMensaje(getString(R.string.exercise4_load_error, "HTTP ${response.code()}"))
                }
            }

            override fun onFailure(call: Call<List<Movie>>, t: Throwable) {
                mostrarCargando(false)
                mostrarMensaje(getString(R.string.exercise4_load_error, t.localizedMessage))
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
