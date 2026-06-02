package com.example.examenandroid.ejercicio6

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ItemCharacterBinding

/**
 * Adapter que muestra la lista de personajes en el RecyclerView.
 * Mismo patrón que PizzaAdapter: ViewHolder con View Binding e imagen cargada con Coil.
 */
class CharacterAdapter(
    private var characters: List<Character> = emptyList()
) : RecyclerView.Adapter<CharacterAdapter.CharacterViewHolder>() {

    inner class CharacterViewHolder(
        private val binding: ItemCharacterBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /** Vuelca los datos de un personaje en las vistas de la fila. */
        fun bind(character: Character) {
            binding.tvNombre.text = character.name
            // "Estado · Especie": se omite la parte que falte sin dejar separadores sueltos.
            binding.tvEstadoEspecie.text = listOfNotNull(
                character.status?.takeIf { it.isNotBlank() },
                character.species?.takeIf { it.isNotBlank() }
            ).joinToString(" · ")

            // Coil descarga la imagen del personaje desde la URL y la coloca en el ImageView.
            binding.ivPersonaje.load(character.image) {
                crossfade(true)
                placeholder(R.mipmap.ic_launcher)
                error(R.mipmap.ic_launcher)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CharacterViewHolder {
        val binding = ItemCharacterBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CharacterViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CharacterViewHolder, position: Int) {
        holder.bind(characters[position])
    }

    override fun getItemCount(): Int = characters.size

    /** Reemplaza la lista y refresca el RecyclerView. */
    fun actualizarLista(nuevos: List<Character>) {
        characters = nuevos
        notifyDataSetChanged()
    }
}
