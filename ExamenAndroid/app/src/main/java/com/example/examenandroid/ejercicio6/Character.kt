package com.example.examenandroid.ejercicio6

import com.google.gson.annotations.SerializedName

/**
 * Modelo de un personaje recibido de la API de Rick and Morty (Ejercicio 6).
 *
 * Estructura de cada elemento del array "results" del endpoint /api/character:
 *   { "id": 1, "name": "Rick Sanchez", "status": "Alive",
 *     "species": "Human", "image": "https://..." }
 *
 * Gson rellena estas propiedades emparejando por el nombre del campo.
 * Son anulables (?) por seguridad: si un campo no viniese, quedaría en null en vez de fallar.
 */
data class Character(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("species") val species: String? = null,
    @SerializedName("image") val image: String? = null
)
