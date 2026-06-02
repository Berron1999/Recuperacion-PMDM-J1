package com.example.examenandroid.ejercicio4

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ItemMovieBinding

/**
 * Adapter que muestra la lista de películas en el RecyclerView.
 * Mismo patrón que PizzaAdapter: ViewHolder con View Binding.
 */
class MovieAdapter(
    private var movies: List<Movie> = emptyList()
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    inner class MovieViewHolder(
        private val binding: ItemMovieBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /** Vuelca los datos de una película en las vistas de la fila. */
        fun bind(movie: Movie) {
            val context = binding.root.context

            binding.tvTitulo.text = movie.title
            binding.tvDescripcion.text = movie.description
            // "Género · Año": se omite la parte que falte sin dejar separadores sueltos.
            binding.tvGeneroAnio.text = listOfNotNull(
                movie.genre?.takeIf { it.isNotBlank() },
                movie.year?.toString()
            ).joinToString(" · ")
            // Valoración con una estrella, p. ej. "★ 4.5".
            binding.tvEstrellas.text = movie.stars
                ?.let { context.getString(R.string.exercise4_stars, it) }
                .orEmpty()

            // Coil descarga el póster desde la URL y lo coloca en el ImageView.
            binding.ivPoster.load(movie.imageUrl) {
                crossfade(true)
                placeholder(R.mipmap.ic_launcher)
                error(R.mipmap.ic_launcher)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(movies[position])
    }

    override fun getItemCount(): Int = movies.size

    /** Reemplaza la lista y refresca el RecyclerView. */
    fun actualizarLista(nuevas: List<Movie>) {
        movies = nuevas
        notifyDataSetChanged()
    }
}
