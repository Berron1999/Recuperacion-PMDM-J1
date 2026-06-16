package org.iesch.repasojunio2

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import org.iesch.repasojunio2.databinding.ActivityPizzasBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PizzasActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPizzasBinding
    private lateinit var adapter: PizzasAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPizzasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarRecycler()
        cargarPizzas()
    }

    private fun configurarRecycler() {
        adapter = PizzasAdapter()
        binding.recyclerPizzas.layoutManager = LinearLayoutManager(this)
        binding.recyclerPizzas.adapter = adapter
    }

    private fun cargarPizzas() {
        mostrarCargando(true)

        RetrofitClient.api.getPizzas().enqueue(object : Callback<List<Pizza>> {
            override fun onResponse(call: Call<List<Pizza>>, response: Response<List<Pizza>>) {
                mostrarCargando(false)
                if (response.isSuccessful) {
                    val pizzas = response.body() ?: emptyList()
                    adapter.actualizarLista(pizzas)
                    mostrarMensaje(if (pizzas.isEmpty()) "No hay pizzas disponibles" else null)
                } else {
                    mostrarMensaje("Error al cargar los datos: HTTP ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<Pizza>>, t: Throwable) {
                mostrarCargando(false)
                mostrarMensaje("Error al cargar los datos: ${t.localizedMessage}")
            }
        })
    }

    private fun mostrarCargando(cargando: Boolean) {
        binding.progressBar.visibility = if (cargando) View.VISIBLE else View.GONE
    }

    private fun mostrarMensaje(texto: String?) {
        if (texto == null) {
            binding.tvError.visibility = View.GONE
        } else {
            binding.tvError.text = texto
            binding.tvError.visibility = View.VISIBLE
        }
    }
}
