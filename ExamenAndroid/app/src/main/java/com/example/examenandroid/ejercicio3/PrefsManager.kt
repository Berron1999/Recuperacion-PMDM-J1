package com.example.examenandroid.ejercicio3

import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import com.google.firebase.auth.FirebaseAuth

/**
 * Gestor centralizado de las preferencias del usuario (Ejercicio 3).
 *
 * Usa SharedPreferences para guardar de forma persistente: nombre, modo oscuro y notificaciones.
 *
 * "Por usuario": el nombre del archivo de preferencias incluye el uid del usuario autenticado
 * en Firebase, de modo que cada cuenta tiene sus propias preferencias.
 */
object PrefsManager {

    // Claves de cada preferencia dentro del archivo.
    private const val KEY_NAME = "name"
    private const val KEY_DARK_MODE = "dark_mode"
    private const val KEY_NOTIFICATIONS = "notifications"

    /**
     * Devuelve el archivo de SharedPreferences del usuario actual.
     * Si no hubiera sesión, usa "guest" como respaldo.
     */
    private fun prefs(context: Context): SharedPreferences {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"
        return context.getSharedPreferences("user_prefs_$uid", Context.MODE_PRIVATE)
    }

    // --- Nombre ---
    fun getName(context: Context): String =
        prefs(context).getString(KEY_NAME, "") ?: ""

    fun setName(context: Context, name: String) {
        prefs(context).edit().putString(KEY_NAME, name).apply()
    }

    // --- Modo oscuro ---
    fun isDarkMode(context: Context): Boolean =
        prefs(context).getBoolean(KEY_DARK_MODE, false)

    fun setDarkMode(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    // --- Notificaciones ---
    fun areNotificationsEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_NOTIFICATIONS, false)

    fun setNotifications(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_NOTIFICATIONS, enabled).apply()
    }

    /**
     * Aplica el tema (claro/oscuro) a toda la app.
     * AppCompatDelegate recrea las actividades para reflejar el cambio al instante.
     */
    fun applyTheme(darkMode: Boolean) {
        val mode = if (darkMode) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        AppCompatDelegate.setDefaultNightMode(mode)
    }
}
