package com.example.examenandroid.ejercicio4

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Cliente Retrofit del Ejercicio 4 (películas), independiente del Ejercicio 2.
 *
 * Crea una única instancia de Retrofit (patrón singleton con 'object') y expone el servicio.
 */
object RetrofitClient {

    // URL base de DevsAPIHub. IMPORTANTE: debe terminar en "/".
    // La API es pública: no requiere registro ni token.
    private const val BASE_URL = "https://devsapihub.com/"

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
    val api: MovieApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            // GsonConverterFactory convierte el JSON de la respuesta en objetos Movie.
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(MovieApiService::class.java)
    }
}
