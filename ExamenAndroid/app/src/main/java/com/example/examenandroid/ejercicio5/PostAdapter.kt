package com.example.examenandroid.ejercicio5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examenandroid.databinding.ItemPostBinding

/**
 * Adapter que muestra la lista de publicaciones en el RecyclerView.
 * Versión básica: solo texto (título y cuerpo), sin imágenes.
 */
class PostAdapter(
    private var posts: List<Post> = emptyList()
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(
        private val binding: ItemPostBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /** Vuelca los datos de una publicación en las vistas de la fila. */
        fun bind(post: Post) {
            binding.tvTitulo.text = post.title
            binding.tvCuerpo.text = post.body
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(posts[position])
    }

    override fun getItemCount(): Int = posts.size

    /** Reemplaza la lista y refresca el RecyclerView. */
    fun actualizarLista(nuevas: List<Post>) {
        posts = nuevas
        notifyDataSetChanged()
    }
}
