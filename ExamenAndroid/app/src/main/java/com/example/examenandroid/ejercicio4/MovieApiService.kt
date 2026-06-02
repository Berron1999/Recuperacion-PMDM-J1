package com.example.examenandroid.ejercicio4

import retrofit2.Call
import retrofit2.http.GET

/**
 * Define los endpoints de la API de películas (DevsAPIHub).
 *
 * Retrofit genera automáticamente la implementación de esta interfaz a partir de las anotaciones.
 */
interface MovieApiService {

    /**
     * Petición GET a {BASE_URL}/api-movies.
     *
     * Devuelve un Call: la llamada está preparada pero NO ejecutada todavía;
     * en la Activity se lanza de forma asíncrona con enqueue().
     *
     * La API devuelve directamente un array de películas (sin envoltorio).
     */
    @GET("api-movies")
    fun getMovies(): Call<List<Movie>>
}
