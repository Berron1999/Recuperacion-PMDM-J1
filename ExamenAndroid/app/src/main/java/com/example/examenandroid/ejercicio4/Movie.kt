package com.example.examenandroid.ejercicio4

import com.google.gson.annotations.SerializedName

/**
 * Modelo de una película recibida de la API de DevsAPIHub (Ejercicio 4).
 *
 * Estructura real del endpoint https://devsapihub.com/api-movies:
 *   { "id": 1, "title": "...", "description": "...", "year": 1994,
 *     "image_url": "https://...", "genre": "Drama", "stars": 4.5 }
 *
 * Gson rellena estas propiedades emparejando por el nombre del campo (@SerializedName).
 * Son anulables (?) por seguridad: si un campo no viniese, quedaría en null en vez de fallar.
 */
data class Movie(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("year") val year: Int? = null,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("genre") val genre: String? = null,
    @SerializedName("stars") val stars: Double? = null
)
