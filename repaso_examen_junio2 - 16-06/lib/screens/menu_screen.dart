// Pantalla principal del menú con un grid de botones
import 'package:flutter/material.dart';
import '../services/services.dart'; // Para usar el logout

class MenuScreen extends StatelessWidget {
  const MenuScreen({super.key});

  @override
  Widget build(BuildContext context) {
    // Instancia del servicio de autenticación para el logout
    final AuthService authService = AuthService();

    return Scaffold(
      appBar: AppBar(
        title: const Text('Examen DAM 2'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        // GridView con 3 columnas para los botones del menú
        child: GridView.count(
          crossAxisCount: 3, // 3 botones por fila
          crossAxisSpacing: 12,
          mainAxisSpacing: 12,
          children: [
            // Botón Api REST
            _MenuBoton(
              icono: Icons.play_arrow,
              texto: 'Api REST',
              onTap: () => Navigator.pushNamed(context, 'peliculas'),
            ),
            // Botón Formulario
            _MenuBoton(
              icono: Icons.description,
              texto: 'Formulario',
              onTap: () => Navigator.pushNamed(context, 'formulario'),
            ),
            // Botón Resultados Provider
            _MenuBoton(
              icono: Icons.link,
              texto: 'Resultados Provider',
              onTap: () => Navigator.pushNamed(context, 'resultado'),
            ),
            // Botón Preferencias
            _MenuBoton(
              icono: Icons.settings,
              texto: 'Preferencias',
              onTap: () => Navigator.pushNamed(context, 'preferencias'),
            ),
            // Botón Empleados
            _MenuBoton(
              icono: Icons.people,
              texto: 'Empleados',
              onTap: () => Navigator.pushNamed(context, 'empleados'),
            ),
            // Botón Logout: cierra sesión y vuelve a SeleccionarPantalla
            _MenuBoton(
              icono: Icons.exit_to_app,
              texto: 'Logout',
              onTap: () async {
                await authService.logout();
                if (context.mounted) {
                  // Volvemos a la pantalla de selección que redirige al login
                  Navigator.pushReplacementNamed(context, 'seleccionar');
                }
              },
            ),
          ],
        ),
      ),
    );
  }
}

// Widget reutilizable para cada botón del menú
// Recibe un icono, un texto y una función onTap
class _MenuBoton extends StatelessWidget {
  final IconData icono;
  final String texto;
  final VoidCallback onTap;

  const _MenuBoton({
    required this.icono,
    required this.texto,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: Container(
        // Estilo del botón: fondo oscuro y bordes redondeados
        decoration: BoxDecoration(
          color: Colors.grey[800],
          borderRadius: BorderRadius.circular(16),
        ),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            // Icono del botón
            Icon(icono, color: Colors.white, size: 32),
            const SizedBox(height: 8),
            // Texto del botón
            Text(
              texto,
              textAlign: TextAlign.center,
              style: const TextStyle(
                color: Colors.white,
                fontSize: 12,
              ),
            ),
          ],
        ),
      ),
    );
  }
}