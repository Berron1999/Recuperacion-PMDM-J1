package org.iesch.repasojunio2

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import org.iesch.repasojunio2.databinding.ItemEmpleadoBinding

class EmpleadosAdapter(
    // Lista de empleados que se mostrará en el RecyclerView
    private var empleados: List<Empleado>
) : RecyclerView.Adapter<EmpleadosAdapter.EmpleadoViewHolder>() {

    // ViewHolder que contiene las vistas de cada tarjeta
    inner class EmpleadoViewHolder(val binding: ItemEmpleadoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmpleadoViewHolder {
        // Inflamos el layout de cada tarjeta
        val binding = ItemEmpleadoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return EmpleadoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EmpleadoViewHolder, position: Int) {
        val empleado = empleados[position]

        with(holder.binding) {
            // Nombre completo
            tvNombreCompleto.text = "${empleado.nombre} ${empleado.apellidos}"

            // Puesto
            tvPuesto.text = empleado.puesto

            // Color del indicador y texto según si está activo o no
            if (empleado.activo) {
                indicadorColor.setBackgroundColor(Color.GREEN)
                tvEstado.text = "Activo"
                tvEstado.setTextColor(Color.parseColor("#388E3C"))
            } else {
                indicadorColor.setBackgroundColor(Color.RED)
                tvEstado.text = "Inactivo"
                tvEstado.setTextColor(Color.RED)
            }
        }
    }

    override fun getItemCount() = empleados.size

    // Método para actualizar la lista desde el Activity
    fun actualizarLista(nuevaLista: List<Empleado>) {
        empleados = nuevaLista
        notifyDataSetChanged()
    }
}