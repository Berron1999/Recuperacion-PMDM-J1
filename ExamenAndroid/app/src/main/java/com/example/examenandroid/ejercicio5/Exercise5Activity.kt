package com.example.examenandroid.ejercicio5

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityExercise5Binding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * Ejercicio 5: obtiene una lista de publicaciones de la API de JSONPlaceholder con Retrofit
 * y la muestra en un RecyclerView (lista de texto). Mismo patrón que el Ejercicio 2.
 */
class Exercise5Activity : AppCompatActivity() {

    private lateinit var binding: ActivityExercise5Binding
    private lateinit var adapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityExercise5Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.exercise5Root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarRecycler()
        cargarPosts()
    }

    /** Prepara el RecyclerView con su adapter y disposición vertical (lista). */
    private fun configurarRecycler() {
        adapter = PostAdapter()
        binding.recyclerPosts.layoutManager = LinearLayoutManager(this)
        binding.recyclerPosts.adapter = adapter
    }

    /**
     * Lanza la petición GET a la API.
     *
     * enqueue() ejecuta la llamada en segundo plano (no bloquea la interfaz) y avisa por callback:
     *  - onResponse: la petición terminó (puede ser éxito 2xx o error HTTP 4xx/5xx).
     *  - onFailure:  no hubo respuesta (sin red, URL mal, timeout...).
     */
    private fun cargarPosts() {
        mostrarCargando(true)

        RetrofitClient.api.getPosts().enqueue(object : Callback<List<Post>> {
            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>) {
                mostrarCargando(false)

                if (response.isSuccessful) {
                    // body() contiene la lista de publicaciones ya convertida desde el JSON.
                    val posts = response.body() ?: emptyList()
                    adapter.actualizarLista(posts)
                    mostrarMensaje(if (posts.isEmpty()) getString(R.string.exercise5_empty) else null)
                } else {
                    // La API respondió, pero con un código de error (p. ej. 404).
                    mostrarMensaje(getString(R.string.exercise5_load_error, "HTTP ${response.code()}"))
                }
            }

            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                mostrarCargando(false)
                mostrarMensaje(getString(R.string.exercise5_load_error, t.localizedMessage))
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
