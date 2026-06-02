package com.example.examenandroid.ejercicio5

import com.google.gson.annotations.SerializedName

/**
 * Modelo de una publicación recibida de la API de JSONPlaceholder (Ejercicio 5).
 *
 * Estructura real del endpoint https://jsonplaceholder.typicode.com/posts:
 *   { "userId": 1, "id": 1, "title": "...", "body": "..." }
 *
 * Gson rellena estas propiedades emparejando por el nombre del campo.
 * Son anulables (?) por seguridad: si un campo no viniese, quedaría en null en vez de fallar.
 */
data class Post(
    @SerializedName("userId") val userId: Int? = null,
    @SerializedName("id") val id: Int? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("body") val body: String? = null
)
