// Servicio de autenticación con Firebase Auth
// Contiene los métodos de registro, login y logout
import 'package:firebase_auth/firebase_auth.dart';
import 'package:flutter/material.dart';

class AuthService {
  // Instancia de FirebaseAuth para usar sus métodos
  final FirebaseAuth _auth = FirebaseAuth.instance;

  // Método para registrar un nuevo usuario en Firebase
  // Recibe el contexto para mostrar el SnackBar en caso de error
  Future<void> registroEnFirebase(
      String email, String password, BuildContext context) async {
    try {
      // Intentamos crear el usuario con email y contraseña
      await _auth.createUserWithEmailAndPassword(
        email: email,
        password: password,
      );
    } on FirebaseAuthException catch (e) {
      // Si hay error, mostramos un SnackBar con el mensaje de error
      ScaffoldMessenger.of(context).showSnackBar(
        SnackBar(content: Text(e.message ?? 'Error al registrarse')),
      );
    }
  }

  // Método para hacer login con un usuario ya existente en Firebase
  // Recibe el contexto para mostrar el SnackBar en caso de error
  Future<void> loginEnFirebase(
      String email, String password, BuildContext context) async {
    try {
      // Intentamos iniciar sesión con email y contraseña
      await _auth.signInWithEmailAndPassword(
        email: email,
        password: password,
      );
    } on FirebaseAuthException catch (e) {
      // Si el login falla, mostramos el error en un SnackBar
      ScaffoldMessenger.of(context).showSnackBar(
        SnackBar(content: Text(e.message ?? 'Error al iniciar sesión')),
      );
    }
  }

  // Método para cerrar la sesión del usuario actual
  Future<void> logout() async {
    // Cerramos la sesión en Firebase
    await _auth.signOut();
  }

  // Getter para obtener el usuario actualmente logueado
  // Devuelve null si no hay ningún usuario logueado
  User? get usuarioActual => _auth.currentUser;
}