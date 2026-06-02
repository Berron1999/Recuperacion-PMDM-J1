package com.example.examenandroid.ejercicio1

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityExercise1Binding
import com.google.firebase.firestore.FirebaseFirestore

/**
 * Ejercicio 1: muestra una lista de empleados leída desde Cloud Firestore.
 *
 * Cada empleado se pinta en una tarjeta con un indicador verde (activo) o rojo (inactivo).
 * La lista se actualiza en tiempo real: cualquier cambio en Firestore se refleja al instante.
 */
class Exercise1Activity : AppCompatActivity() {

    private lateinit var binding: ActivityExercise1Binding
    private lateinit var adapter: EmpleadoAdapter

    // Referencia a la base de datos de Firestore.
    private val db = FirebaseFirestore.getInstance()

    // Nombre de la colección de Firestore donde se guardan los empleados.
    private val coleccion = "empleados"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityExercise1Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.exercise1Root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarRecycler()
        escucharEmpleados()

        // El botón flotante inserta un empleado de ejemplo para poder probar la lista.
        binding.fabAdd.setOnClickListener { anadirEmpleadoDeEjemplo() }
    }

    /** Prepara el RecyclerView con su adapter y un layout vertical (lista). */
    private fun configurarRecycler() {
        adapter = EmpleadoAdapter()
        binding.recyclerEmpleados.layoutManager = LinearLayoutManager(this)
        binding.recyclerEmpleados.adapter = adapter
    }

    /**
     * Se suscribe a la colección "empleados" de Firestore.
     * addSnapshotListener mantiene la lista sincronizada en tiempo real: cada vez que
     * cambian los datos en la nube, este bloque se vuelve a ejecutar con la lista nueva.
     */
    private fun escucharEmpleados() {
        db.collection(coleccion)
            .orderBy("apellidos")
            .addSnapshotListener { snapshot, error ->
                // Si hubo un error de lectura, avisamos y salimos.
                if (error != null) {
                    Toast.makeText(
                        this,
                        getString(R.string.exercise1_load_error, error.localizedMessage),
                        Toast.LENGTH_LONG
                    ).show()
                    return@addSnapshotListener
                }

                // Convertimos cada documento de Firestore en un objeto Empleado.
                val empleados = snapshot?.toObjects(Empleado::class.java) ?: emptyList()
                adapter.actualizarLista(empleados)

                // Mostramos el mensaje de "lista vacía" solo si no hay empleados.
                binding.tvEmpty.visibility = if (empleados.isEmpty()) View.VISIBLE else View.GONE
            }
    }

    /**
     * Inserta un empleado de ejemplo en Firestore con datos aleatorios.
     * Firestore le asigna un id automático; el SnapshotListener se encarga de refrescar la lista.
     */
    private fun anadirEmpleadoDeEjemplo() {
        val nombres = listOf("Juan", "María", "Luis", "Ana", "Carlos", "Lucía")
        val apellidos = listOf("Pérez García", "López Ruiz", "Martín Sanz", "Gómez Díaz")
        val puestos = listOf("Desarrollador", "Diseñadora", "Comercial", "Soporte")

        val empleado = Empleado(
            nombre = nombres.random(),
            apellidos = apellidos.random(),
            puesto = puestos.random(),
            activo = listOf(true, false).random()
        )

        db.collection(coleccion)
            .add(empleado)
            .addOnFailureListener { e ->
                Toast.makeText(
                    this,
                    getString(R.string.exercise1_load_error, e.localizedMessage),
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}
