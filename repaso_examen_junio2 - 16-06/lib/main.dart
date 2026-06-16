// Punto de entrada principal de la aplicación Flutter
import 'package:flutter/material.dart';

// Paquete para usar fuentes de Google Fonts
import 'package:google_fonts/google_fonts.dart';

// Paquete necesario para inicializar Firebase
import 'package:firebase_core/firebase_core.dart';
import 'package:provider/provider.dart';
import 'package:repaso_examen_junio2/providers/formulario_provider.dart';
import 'package:repaso_examen_junio2/services/preferencias.dart';

// Archivo generado automáticamente por flutterfire configure
// Contiene la configuración de Firebase para cada plataforma
import 'firebase_options.dart';

// Archivo de barril: importa todas las screens de una vez
import 'screens/screens.dart';

void main() async {
  // Asegura que los widgets estén inicializados antes de usar
  // plugins nativos como Firebase
  WidgetsFlutterBinding.ensureInitialized();

  // Inicializamos Firebase con las opciones específicas
  // de cada plataforma (Android, iOS, Web, Windows...)
  await Firebase.initializeApp(
    options: DefaultFirebaseOptions.currentPlatform,
  );

  // Inicializamos las preferencias antes de arrancar la app
  final prefs = Preferencias();
  await prefs.init(); // ← añade esta línea
  // Lanzamos la aplicación
  runApp(const MyApp());
}

// Widget raíz de la aplicación, no necesita estado (StatelessWidget)
class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return ChangeNotifierProvider(
      create: (_) => FormularioProvider(),
      child: MaterialApp(
        title: 'Examen DAM 2',
      
        // Ocultamos el banner rojo de DEBUG en la esquina
        debugShowCheckedModeBanner: false,
      
        // Aplicamos la fuente MontserratAlternates a toda la app
        // mediante el tema global
        theme: ThemeData(
          textTheme: GoogleFonts.montserratAlternatesTextTheme(),
        ),
      
        // La pantalla inicial al abrir la app es el LoginScreen
        initialRoute: 'login',
      
        // Sistema de rutas con nombre
        // Cada clave es el nombre de la ruta que usaremos
        // con Navigator.pushNamed(context, 'nombre')
        routes: {
          'seleccionar':  (ctx) => const SeleccionarPantalla(),
          'login':        (ctx) => const LoginScreen(),
          'menu':         (ctx) => const MenuScreen(),
          'peliculas':    (ctx) => const PeliculasScreen(),
          'formulario':   (ctx) => const FormularioScreen(),
          'resultado':    (ctx) => const ResultadoScreen(),
          'preferencias': (ctx) => const PreferenciasScreen(),
          'empleados':    (ctx) => const EmpleadosScreen(),
        },
      ),
    );
  }
}