package com.example.examenandroid.ejercicio2

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Cliente Retrofit centralizado (patrón singleton con 'object').
 *
 * Crea una única instancia de Retrofit para toda la app y expone el servicio de la API.
 */
object RetrofitClient {

    // URL base del mock de Apiary de CodingPizza.
    // IMPORTANTE: debe terminar en "/". El "hash" anónimo caduca: si la app da error de red,
    // hay que entrar en https://codingpizza.docs.apiary.io/ y copiar el "Mock server" actual,
    // que tendrá la forma https://private-anon-XXXXXXXX-codingpizza.apiary-mock.com/
    private const val BASE_URL = "https://private-68a41b-codingpizza.apiary-mock.com/"

    // Cliente OkHttp con logging: muestra en el Logcat las peticiones y respuestas HTTP (útil para depurar).
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        )
        .build()

    /**
     * Instancia del servicio de la API.
     * 'by lazy' la crea solo la primera vez que se usa (y luego la reutiliza).
     */
    val api: PizzaApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            // GsonConverterFactory convierte el JSON de la respuesta en objetos Pizza.
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(PizzaApiService::class.java)
    }
}
