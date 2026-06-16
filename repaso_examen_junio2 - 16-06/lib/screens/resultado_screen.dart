// Pantalla que muestra los datos introducidos en el formulario
// Los obtiene directamente desde el FormularioProvider
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import '../providers/formulario_provider.dart';

class ResultadoScreen extends StatelessWidget {
  const ResultadoScreen({super.key});

  @override
  Widget build(BuildContext context) {
    // Leemos los datos del provider
    final provider = Provider.of<FormularioProvider>(context);

    return Scaffold(
      appBar: AppBar(
        title: const Text('Resultados Provider'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(24.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.center,
          children: [
            // Mostramos el nombre
            Text('Nombre: ${provider.nombre}'),
            const SizedBox(height: 8),
            // Mostramos la edad
            Text('Edad: ${provider.edad} años'),
            const SizedBox(height: 8),
            // Mostramos los deportes favoritos
            const Text('Deportes favoritos:'),
            // Iteramos sobre los deportes seleccionados
            ...provider.deportesFavoritos.map(
              (deporte) => Text(deporte),
            ),
          ],
        ),
      ),
    );
  }
}