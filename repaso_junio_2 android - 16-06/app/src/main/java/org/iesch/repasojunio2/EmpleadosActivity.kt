package org.iesch.repasojunio2

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import org.iesch.repasojunio2.databinding.ActivityEmpleadosBinding

class EmpleadosActivity : AppCompatActivity() {

    // ViewBinding para acceder a las vistas del layout
    private lateinit var binding: ActivityEmpleadosBinding

    // Instancia de Firestore
    private val db = FirebaseFirestore.getInstance()

    // Adapter del RecyclerView
    private lateinit var adapter: EmpleadosAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmpleadosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configuramos el RecyclerView con un LinearLayoutManager
        adapter = EmpleadosAdapter(emptyList())
        binding.recyclerEmpleados.layoutManager = LinearLayoutManager(this)
        binding.recyclerEmpleados.adapter = adapter

        // Cargamos los empleados en tiempo real desde Firestore
        cargarEmpleados()

        // FAB: inserta un empleado de ejemplo aleatorio en Firestore
        binding.fab.setOnClickListener {
            insertarEmpleadoEjemplo()
        }
    }

    private fun cargarEmpleados() {
        // Suscripción en tiempo real ordenada por apellidos
        db.collection("empleados")
            .orderBy("apellidos", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->

                if (error != null) return@addSnapshotListener

                if (snapshot != null) {
                    // Convertimos los documentos en objetos Empleado
                    val lista = snapshot.documents.map { doc ->
                        Empleado(
                            id        = doc.id,
                            nombre    = doc.getString("nombre") ?: "",
                            apellidos = doc.getString("apellidos") ?: "",
                            puesto    = doc.getString("puesto") ?: "",
                            activo    = doc.getBoolean("activo") ?: false
                        )
                    }

                    // Actualizamos el adapter con la nueva lista
                    adapter.actualizarLista(lista)

                    // Mostramos mensaje si la lista está vacía
                    binding.tvVacio.visibility =
                        if (lista.isEmpty()) View.VISIBLE else View.GONE
                }
            }
    }

    private fun insertarEmpleadoEjemplo() {
        // Lista de empleados de ejemplo para insertar aleatoriamente
        val nombres = listOf("Mario", "Laura", "Carlos", "Ana", "Pedro")
        val apellidos = listOf("García", "López", "Martínez", "Sánchez", "Pérez")
        val puestos = listOf("Desarrollador", "Diseñador", "Manager", "Tester", "DevOps")

        val empleado = hashMapOf(
            "nombre"    to nombres.random(),
            "apellidos" to apellidos.random(),
            "puesto"    to puestos.random(),
            "activo"    to listOf(true, false).random()
        )

        // Insertamos el empleado en Firestore
        db.collection("empleados").add(empleado)
    }
}