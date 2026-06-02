package com.example.examenandroid.ejercicio8

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityExercise8Binding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * Ejercicio 8: obtiene una lista de personajes de Los Simpson con Retrofit
 * y la muestra en un RecyclerView.
 *
 * Como en Rick and Morty, la respuesta viene envuelta en un objeto (SimpsonResponse);
 * la lista de personajes está en su propiedad "results".
 */
class Exercise8Activity : AppCompatActivity() {

    private lateinit var binding: ActivityExercise8Binding
    private lateinit var adapter: SimpsonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityExercise8Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.exercise8Root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarRecycler()
        cargarPersonajes()
    }

    /**
     * Prepara el RecyclerView como rejilla de 3 columnas.
     * Al pulsar un personaje, abre la pantalla de detalle pasándoselo en el Intent.
     */
    private fun configurarRecycler() {
        adapter = SimpsonAdapter(onClick = { personaje -> abrirDetalle(personaje) })
        binding.recyclerSimpsons.layoutManager = GridLayoutManager(this, 3)
        binding.recyclerSimpsons.adapter = adapter
    }

    /** Abre la pantalla de detalle con el personaje seleccionado. */
    private fun abrirDetalle(personaje: SimpsonCharacter) {
        val intent = Intent(this, SimpsonDetailActivity::class.java)
        intent.putExtra(SimpsonDetailActivity.EXTRA_PERSONAJE, personaje)
        startActivity(intent)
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

        RetrofitClient.api.getCharacters().enqueue(object : Callback<SimpsonResponse> {
            override fun onResponse(
                call: Call<SimpsonResponse>,
                response: Response<SimpsonResponse>
            ) {
                mostrarCargando(false)

                if (response.isSuccessful) {
                    // La lista real está dentro de "results" del objeto de respuesta.
                    val personajes = response.body()?.results ?: emptyList()
                    adapter.actualizarLista(personajes)
                    mostrarMensaje(if (personajes.isEmpty()) getString(R.string.exercise8_empty) else null)
                } else {
                    // La API respondió, pero con un código de error (p. ej. 404).
                    mostrarMensaje(getString(R.string.exercise8_load_error, "HTTP ${response.code()}"))
                }
            }

            override fun onFailure(call: Call<SimpsonResponse>, t: Throwable) {
                mostrarCargando(false)
                mostrarMensaje(getString(R.string.exercise8_load_error, t.localizedMessage))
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
