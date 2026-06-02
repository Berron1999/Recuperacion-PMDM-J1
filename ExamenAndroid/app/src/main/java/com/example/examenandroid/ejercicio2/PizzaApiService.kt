package com.example.examenandroid.ejercicio2

import retrofit2.Call
import retrofit2.http.GET

/**
 * Define los endpoints de la API de pizzas.
 *
 * Retrofit genera automáticamente la implementación de esta interfaz a partir de las anotaciones.
 */
interface PizzaApiService {

    /**
     * Petición GET a {BASE_URL}/v2/pizzas.
     *
     * Devuelve un Call: la llamada está preparada pero NO ejecutada todavía;
     * en la Activity se lanza de forma asíncrona con enqueue().
     *
     * Endpoint real de la API de CodingPizza: /v2/pizzas (incluye imagen).
     */
    @GET("v2/pizzas")
    fun getPizzas(): Call<List<Pizza>>
}
