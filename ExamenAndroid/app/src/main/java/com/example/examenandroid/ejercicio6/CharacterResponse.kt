package com.example.examenandroid.ejercicio6

import com.google.gson.annotations.SerializedName

/**
 * Envoltorio de la respuesta del endpoint /api/character de Rick and Morty.
 *
 * A diferencia de las otras APIs (que devuelven el array directo), esta envuelve
 * la lista de personajes dentro de la propiedad "results" (junto a info de paginación).
 * Por eso necesitamos esta clase intermedia para que Gson sepa dónde está la lista.
 */
data class CharacterResponse(
    @SerializedName("results") val results: List<Character> = emptyList()
)
