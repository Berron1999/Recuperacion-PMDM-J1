package com.example.examenandroid

import android.app.Application
import com.example.examenandroid.ejercicio3.PrefsManager

/**
 * Clase Application de la app (se ejecuta una sola vez, antes que cualquier Activity).
 *
 * La usamos para aplicar el modo oscuro guardado en preferencias al arrancar la app,
 * de forma que el tema elegido por el usuario se mantenga entre reinicios.
 *
 * Debe estar declarada en el AndroidManifest con android:name=".ExamenApp".
 */
class ExamenApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Lee la preferencia del usuario actual (si hay sesión) y aplica el tema correspondiente.
        PrefsManager.applyTheme(PrefsManager.isDarkMode(this))
    }
}
