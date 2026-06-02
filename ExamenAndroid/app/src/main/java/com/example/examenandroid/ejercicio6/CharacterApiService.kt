package com.example.examenandroid.ejercicio6

import retrofit2.Call
import retrofit2.http.GET

/**
 * Define los endpoints de la API de Rick and Morty.
 *
 * Retrofit genera automáticamente la implementación de esta interfaz a partir de las anotaciones.
 */
interface CharacterApiService {

    /**
     * Petición GET a {BASE_URL}/character.
     *
     * Devuelve un CharacterResponse (no un array): la lista real está en su propiedad "results".
     * La llamada se lanza de forma asíncrona con enqueue() desde la Activity.
     */
    @GET("character")
    fun getCharacters(): Call<CharacterResponse>
}
