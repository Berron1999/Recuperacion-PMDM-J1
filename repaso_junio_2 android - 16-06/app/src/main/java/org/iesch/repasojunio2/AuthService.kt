package org.iesch.repasojunio2

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class AuthService {
    // Instancia de FirebaseAuth para usar sus métodos
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Método para registrar un nuevo usuario en Firebase
    // Devuelve el usuario creado o null si hay error
    suspend fun registroEnFirebase(email: String, password: String): FirebaseUser? {
        return try {
            // Intentamos crear el usuario con email y contraseña
            val resultado = auth.createUserWithEmailAndPassword(email, password).await()
            resultado.user
        } catch (e: Exception) {
            // Si hay error devolvemos null
            null
        }
    }

    // Método para hacer login con un usuario ya existente
    // Devuelve el usuario logueado o null si hay error
    suspend fun loginEnFirebase(email: String, password: String): FirebaseUser? {
        return try {
            // Intentamos iniciar sesión con email y contraseña
            val resultado = auth.signInWithEmailAndPassword(email, password).await()
            resultado.user
        } catch (e: Exception) {
            // Si hay error devolvemos null
            null
        }
    }

    // Método para cerrar la sesión del usuario actual
    fun logout() {
        auth.signOut()
    }

    // Propiedad para obtener el usuario actualmente logueado
    // Devuelve null si no hay ningún usuario logueado
    val usuarioActual: FirebaseUser?
        get() = auth.currentUser
}