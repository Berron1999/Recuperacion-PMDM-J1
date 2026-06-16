package org.iesch.repasojunio2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import org.iesch.repasojunio2.databinding.ItemPizzaBinding

class PizzasAdapter(
    private var pizzas: List<Pizza> = emptyList()
) : RecyclerView.Adapter<PizzasAdapter.PizzaViewHolder>() {

    inner class PizzaViewHolder(
        private val binding: ItemPizzaBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(pizza: Pizza) {
            binding.tvNombre.text = pizza.name
            binding.tvDescripcion.text = pizza.description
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

    fun actualizarLista(nuevas: List<Pizza>) {
        pizzas = nuevas
        notifyDataSetChanged()
    }
}
