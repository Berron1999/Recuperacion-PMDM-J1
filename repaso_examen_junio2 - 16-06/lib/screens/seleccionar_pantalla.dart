// Pantalla de selección: decide a qué pantalla ir al iniciar la app
// Si el usuario ya está logueado → va al Menu
// Si no está logueado → va al Login
import 'package:firebase_auth/firebase_auth.dart';
import 'package:flutter/material.dart';
import '../screens/screens.dart';

class SeleccionarPantalla extends StatelessWidget {
  const SeleccionarPantalla({super.key});

  @override
  Widget build(BuildContext context) {
    return StreamBuilder<User?>(
      // Escuchamos el stream de cambios de autenticación de Firebase
      // Se actualiza automáticamente cuando el usuario se loguea o desloguea
      stream: FirebaseAuth.instance.authStateChanges(),
      builder: (context, snapshot) {
        // Si hay un usuario logueado, mostramos el Menu
        if (snapshot.hasData) {
          return const MenuScreen();
        }
        // Si no hay usuario logueado, mostramos el Login
        return const LoginScreen();
      },
    );
  }
}