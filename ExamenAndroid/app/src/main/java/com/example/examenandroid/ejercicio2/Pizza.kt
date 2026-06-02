package com.example.examenandroid.ejercicio2

import com.google.gson.annotations.SerializedName

/**
 * Modelo de una pizza recibida de la API de CodingPizza (Ejercicio 2).
 *
 * Estructura real del endpoint /v2/pizzas:
 *   { "id": 1, "name": "Margarita", "description": "...", "image": "https://..." }
 *
 * Gson rellena estas propiedades a partir del JSON, emparejando por el nombre del campo.
 * Son anulables (?) por seguridad: si un campo no viniese, quedaría en null en vez de fallar.
 */
data class Pizza(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("image") val image: String? = null
)
