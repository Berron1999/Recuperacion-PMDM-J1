package com.example.examenandroid.ejercicio5

import retrofit2.Call
import retrofit2.http.GET

/**
 * Define los endpoints de la API de JSONPlaceholder.
 *
 * Retrofit genera automáticamente la implementación de esta interfaz a partir de las anotaciones.
 */
interface PostApiService {

    /**
     * Petición GET a {BASE_URL}/posts.
     *
     * Devuelve un Call: la llamada está preparada pero NO ejecutada todavía;
     * en la Activity se lanza de forma asíncrona con enqueue().
     *
     * La API devuelve directamente un array de publicaciones (sin envoltorio).
     */
    @GET("posts")
    fun getPosts(): Call<List<Post>>
}
