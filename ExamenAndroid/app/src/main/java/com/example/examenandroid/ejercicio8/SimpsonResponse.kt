package com.example.examenandroid.ejercicio8

import com.google.gson.annotations.SerializedName

/**
 * Envoltorio de la respuesta del endpoint /api/characters de Los Simpson.
 *
 * Igual que en Rick and Morty, la lista de personajes no viene como array directo,
 * sino dentro de la propiedad "results" (junto a la info de paginación).
 */
data class SimpsonResponse(
    @SerializedName("results") val results: List<SimpsonCharacter> = emptyList()
)
