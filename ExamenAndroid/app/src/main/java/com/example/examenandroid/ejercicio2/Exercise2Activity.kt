package com.example.examenandroid.ejercicio2

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityExercise2Binding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * Ejercicio 2 (PizzasMain): obtiene una lista de pizzas de una API REST con Retrofit
 * y la muestra en un RecyclerView.
 */
class Exercise2Activity : AppCompatActivity() {

    private lateinit var binding: ActivityExercise2Binding
    private lateinit var adapter: PizzaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityExercise2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.exercise2Root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarRecycler()
        cargarPizzas()
    }

    /** Prepara el RecyclerView con su adapter y disposición vertical (lista). */
    private fun configurarRecycler() {
        adapter = PizzaAdapter()
        binding.recyclerPizzas.layoutManager = LinearLayoutManager(this)
        binding.recyclerPizzas.adapter = adapter
    }

    /**
     * Lanza la petición GET a la API.
     *
     * enqueue() ejecuta la llamada en segundo plano (no bloquea la interfaz) y avisa por callback:
     *  - onResponse: la petición terminó (puede ser éxito 2xx o error HTTP 4xx/5xx).
     *  - onFailure:  no hubo respuesta (sin red, URL mal, timeout...).
     */
    private fun cargarPizzas() {
        mostrarCargando(true)

        RetrofitClient.api.getPizzas().enqueue(object : Callback<List<Pizza>> {
            override fun onResponse(call: Call<List<Pizza>>, response: Response<List<Pizza>>) {
                mostrarCargando(false)

                if (response.isSuccessful) {
                    // body() contiene la lista de pizzas ya convertida desde el JSON.
                    val pizzas = response.body() ?: emptyList()
                    adapter.actualizarLista(pizzas)
                    mostrarMensaje(if (pizzas.isEmpty()) getString(R.string.exercise2_empty) else null)
                } else {
                    // La API respondió, pero con un código de error (p. ej. 404).
                    mostrarMensaje(getString(R.string.exercise2_load_error, "HTTP ${response.code()}"))
                }
            }

            override fun onFailure(call: Call<List<Pizza>>, t: Throwable) {
                mostrarCargando(false)
                mostrarMensaje(getString(R.string.exercise2_load_error, t.localizedMessage))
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
