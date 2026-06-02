package com.example.examenandroid.ejercicio2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ItemPizzaBinding

/**
 * Adapter que muestra la lista de pizzas en el RecyclerView.
 * Mismo patrón que EmpleadoAdapter: ViewHolder con View Binding.
 */
class PizzaAdapter(
    private var pizzas: List<Pizza> = emptyList()
) : RecyclerView.Adapter<PizzaAdapter.PizzaViewHolder>() {

    inner class PizzaViewHolder(
        private val binding: ItemPizzaBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /** Vuelca los datos de una pizza en las vistas de la fila. */
        fun bind(pizza: Pizza) {
            binding.tvNombre.text = pizza.name
            binding.tvDescripcion.text = pizza.description

            // Coil descarga la imagen desde la URL y la coloca en el ImageView.
            // crossfade: aparición suave; placeholder/error: imagen mientras carga o si falla.
            binding.ivPizza.load(pizza.image) {
                crossfade(true)
                placeholder(R.mipmap.ic_launcher)
                error(R.mipmap.ic_launcher)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PizzaViewHolder {
        val binding = ItemPizzaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PizzaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PizzaViewHolder, position: Int) {
        holder.bind(pizzas[position])
    }

    override fun getItemCount(): Int = pizzas.size

    /** Reemplaza la lista y refresca el RecyclerView. */
    fun actualizarLista(nuevas: List<Pizza>) {
        pizzas = nuevas
        notifyDataSetChanged()
    }
}
