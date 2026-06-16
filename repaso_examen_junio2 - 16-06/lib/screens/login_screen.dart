// Pantalla de login: primera pantalla que ve el usuario al abrir la app
import 'package:flutter/material.dart';
import '../services/services.dart'; // Importamos el AuthService desde el barril

class LoginScreen extends StatefulWidget {
  const LoginScreen({super.key});

  @override
  State<LoginScreen> createState() => _LoginScreenState();
}

class _LoginScreenState extends State<LoginScreen> {
  // Controladores para obtener el texto de los campos
  final TextEditingController _emailController = TextEditingController();
  final TextEditingController _passwordController = TextEditingController();

  // Instancia del servicio de autenticación
  final AuthService _authService = AuthService();

  @override
  void dispose() {
    // Liberamos los controladores cuando se destruye el widget
    _emailController.dispose();
    _passwordController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Login'),
      ),
      body: SingleChildScrollView(
        // SingleChildScrollView evita overflow cuando aparece el teclado
        padding: const EdgeInsets.all(24.0),
        child: Column(
          children: [
            const SizedBox(height: 40),

            // Logo de Flutter
            const FlutterLogo(size: 100),

            const SizedBox(height: 40),

            // Campo de email con teclado tipo email
            TextField(
              controller: _emailController,
              keyboardType: TextInputType.emailAddress, // Teclado para email
              decoration: const InputDecoration(
                prefixIcon: Icon(Icons.email),
                hintText: 'Email',
                border: OutlineInputBorder(),
              ),
            ),

            const SizedBox(height: 16),

            // Campo de contraseña ocultando el texto
            TextField(
              controller: _passwordController,
              obscureText: true, // Oculta la contraseña
              decoration: const InputDecoration(
                prefixIcon: Icon(Icons.lock),
                hintText: 'Password',
                border: OutlineInputBorder(),
              ),
            ),

            const SizedBox(height: 24),

            // Botón para registrarse en Firebase
            TextButton(
              onPressed: () async {
                await _authService.registroEnFirebase(
                  _emailController.text.trim(),
                  _passwordController.text.trim(),
                  context,
                );
                // Si el registro fue correcto, navegamos al menú
                if (_authService.usuarioActual != null && context.mounted) {
                  Navigator.pushReplacementNamed(context, 'menu');
                }
              },
              child: const Text('Registro en Firebase'),
            ),

            // Botón para hacer login con usuario existente
            TextButton(
              onPressed: () async {
                await _authService.loginEnFirebase(
                  _emailController.text.trim(),
                  _passwordController.text.trim(),
                  context,
                );
                // Si el login fue correcto, navegamos al menú
                if (_authService.usuarioActual != null && context.mounted) {
                  Navigator.pushReplacementNamed(context, 'menu');
                }
              },
              child: const Text('Login con Firebase'),
            ),
          ],
        ),
      ),
    );
  }
}