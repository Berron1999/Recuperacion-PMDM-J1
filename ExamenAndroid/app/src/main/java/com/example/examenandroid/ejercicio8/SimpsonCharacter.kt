package com.example.examenandroid.ejercicio8

import com.google.gson.annotations.SerializedName
import java.io.Serializable

/**
 * Modelo de un personaje recibido de la API de Los Simpson (Ejercicio 8).
 *
 * Estructura de cada elemento del array "results" del endpoint /api/characters:
 *   { "id": 1, "name": "Homer Simpson", "occupation": "...",
 *     "status": "Alive", "portrait_path": "/character/1.webp" }
 *
 * Importante: "portrait_path" es una ruta RELATIVA. La URL completa de la imagen
 * se construye anteponiendo el CDN (ver Companion.imageUrl()).
 *
 * Implementa Serializable para poder enviarlo de una Activity a otra dentro de un Intent
 * (de la lista a la pantalla de detalle).
 */
data class SimpsonCharacter(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("occupation") val occupation: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("portrait_path") val portraitPath: String? = null,
    @SerializedName("age") val age: Int? = null,
    @SerializedName("gender") val gender: String? = null,
    @SerializedName("birthdate") val birthdate: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("phrases") val phrases: List<String>? = null
) : Serializable {
    companion object {
        // Base del CDN de imágenes (500 = tamaño). Se le añade el portrait_path.
        private const val IMAGE_CDN = "https://cdn.thesimpsonsapi.com/500"
    }

    /** Devuelve la URL completa de la imagen, o null si el personaje no tiene foto. */
    fun imageUrl(): String? = portraitPath?.let { IMAGE_CDN + it }
}
