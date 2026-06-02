package com.example.examenandroid.ejercicio1

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ItemEmpleadoBinding

/**
 * Adapter que conecta la lista de empleados con el RecyclerView.
 *
 * Usa View Binding para acceder a las vistas de cada fila (item_empleado.xml).
 */
class EmpleadoAdapter(
    // Lista de empleados a mostrar. Se actualiza con actualizarLista().
    private var empleados: List<Empleado> = emptyList()
) : RecyclerView.Adapter<EmpleadoAdapter.EmpleadoViewHolder>() {

    /**
     * ViewHolder: guarda las vistas de una fila para no tener que buscarlas cada vez.
     * Recibe el binding ya inflado de item_empleado.xml.
     */
    inner class EmpleadoViewHolder(
        private val binding: ItemEmpleadoBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /** Vuelca los datos de un empleado en las vistas de la fila. */
        fun bind(empleado: Empleado) {
            val context = binding.root.context

            binding.tvNombreCompleto.text = "${empleado.nombre} ${empleado.apellidos}"
            binding.tvPuesto.text = empleado.puesto

            // Según el booleano elegimos color (verde/rojo) y texto (Activo/Inactivo).
            val colorRes = if (empleado.activo) R.color.status_active else R.color.status_inactive
            val textoEstado = if (empleado.activo) {
                R.string.exercise1_status_active
            } else {
                R.string.exercise1_status_inactive
            }
            val color = ContextCompat.getColor(context, colorRes)

            // Aplicamos el color a la barra indicadora y al texto de estado.
            binding.viewStatus.setBackgroundColor(color)
            binding.tvEstado.setText(textoEstado)
            binding.tvEstado.setTextColor(color)
        }
    }

    // Crea una fila nueva inflando el layout con View Binding.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmpleadoViewHolder {
        val binding = ItemEmpleadoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return EmpleadoViewHolder(binding)
    }

    // Rellena la fila de la posición indicada.
    override fun onBindViewHolder(holder: EmpleadoViewHolder, position: Int) {
        holder.bind(empleados[position])
    }

    // Número total de filas.
    override fun getItemCount(): Int = empleados.size

    /**
     * Reemplaza la lista y refresca el RecyclerView.
     * Para listas grandes sería mejor usar DiffUtil, pero para este ejercicio es suficiente.
     */
    fun actualizarLista(nuevos: List<Empleado>) {
        empleados = nuevos
        notifyDataSetChanged()
    }
}
