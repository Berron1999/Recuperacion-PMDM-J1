package com.example.examenandroid.ejercicio8

import retrofit2.Call
import retrofit2.http.GET

/**
 * Define los endpoints de la API de Los Simpson.
 *
 * Retrofit genera automáticamente la implementación de esta interfaz a partir de las anotaciones.
 */
interface SimpsonApiService {

    /**
     * Petición GET a {BASE_URL}/characters.
     *
     * Devuelve un SimpsonResponse (no un array): la lista real está en su propiedad "results".
     * La llamada se lanza de forma asíncrona con enqueue() desde la Activity.
     */
    @GET("characters")
    fun getCharacters(): Call<SimpsonResponse>
}
