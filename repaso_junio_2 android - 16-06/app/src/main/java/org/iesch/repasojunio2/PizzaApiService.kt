package org.iesch.repasojunio2

import retrofit2.Call
import retrofit2.http.GET

interface PizzaApiService {

    @GET("v2/pizzas")
    fun getPizzas(): Call<List<Pizza>>
}
