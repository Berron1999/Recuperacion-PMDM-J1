package org.iesch.repasojunio2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import org.iesch.repasojunio2.databinding.ActivityMenuBinding

class MenuActivity : AppCompatActivity() {

    // ViewBinding para acceder a los botones del layout
    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Botón Empleados → navega a EmpleadosActivity
        binding.btnEmpleados.setOnClickListener {
            startActivity(Intent(this, EmpleadosActivity::class.java))
        }

        // Botón Pizzas → navega a PizzasActivity
        binding.btnPizzas.setOnClickListener {
            startActivity(Intent(this, PizzasActivity::class.java))
        }

        // Botón Preferencias → navega a PreferenciasActivity
        binding.btnPreferencias.setOnClickListener {
            startActivity(Intent(this, PreferenciasActivity::class.java))
        }
    }
}