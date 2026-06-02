package org.iesch.a03_menu_principal.API

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.prepexam.Pizza
import com.example.prepexam.PizzaAdapter
import com.example.prepexam.PizzaApiService
import kotlinx.coroutines.launch
import org.iesch.a03_menu_principal.R




class PizzasMain : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PizzaAdapter
    private val apiService = PizzaApiService.create()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pizzas_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        recyclerView = findViewById(R.id.pizzaRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = PizzaAdapter(emptyList())
        recyclerView.adapter = adapter

        loadMenu()
    }
    private fun loadMenu() {
        lifecycleScope.launch {
            try {
                // API returns List<Pizza> directly
                val pizzas = apiService.getMenu()

                // Filter only Pizza category items (API returns all items)

                adapter.updateData(pizzas)
            } catch (e: Exception) {
                Toast.makeText(
                    this@PizzasMain,
                    "Error al cargar el menú: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }




}
