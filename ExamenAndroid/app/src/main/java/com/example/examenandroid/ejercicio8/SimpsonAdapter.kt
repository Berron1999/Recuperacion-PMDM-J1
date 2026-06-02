package com.example.examenandroid.ejercicio8

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ItemSimpsonBinding

/**
 * Adapter que muestra la lista de personajes de Los Simpson en una rejilla.
 *
 * Estética: cada celda es SOLO la imagen del personaje. Al pulsar una celda se invoca
 * el callback onClick, que la Activity usa para abrir la pantalla de detalle.
 *
 * @param onClick acción a ejecutar al pulsar un personaje.
 */
class SimpsonAdapter(
    private var personajes: List<SimpsonCharacter> = emptyList(),
    private val onClick: (SimpsonCharacter) -> Unit
) : RecyclerView.Adapter<SimpsonAdapter.SimpsonViewHolder>() {

    inner class SimpsonViewHolder(
        private val binding: ItemSimpsonBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /** Vuelca la imagen del personaje y configura el clic de la celda. */
        fun bind(personaje: SimpsonCharacter) {
            // Coil descarga la imagen (URL completa construida con el CDN) y la coloca en el ImageView.
            binding.ivPersonaje.load(personaje.imageUrl()) {
                crossfade(true)
                placeholder(R.mipmap.ic_launcher)
                error(R.mipmap.ic_launcher)
            }
            binding.ivPersonaje.contentDescription = personaje.name

            // Al pulsar la imagen, avisamos a la Activity con el personaje pulsado.
            binding.root.setOnClickListener { onClick(personaje) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SimpsonViewHolder {
        val binding = ItemSimpsonBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return SimpsonViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SimpsonViewHolder, position: Int) {
        holder.bind(personajes[position])
    }

    override fun getItemCount(): Int = personajes.size

    /** Reemplaza la lista y refresca el RecyclerView. */
    fun actualizarLista(nuevos: List<SimpsonCharacter>) {
        personajes = nuevos
        notifyDataSetChanged()
    }
}
