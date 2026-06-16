// Pantalla con el formulario que recoge nombre, edad y deportes favoritos
// Los datos se guardan en el FormularioProvider para persistir en la app
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import '../providers/formulario_provider.dart';

class FormularioScreen extends StatefulWidget {
  const FormularioScreen({super.key});

  @override
  State<FormularioScreen> createState() => _FormularioScreenState();
}

class _FormularioScreenState extends State<FormularioScreen> {
  // Controladores para los campos de texto
  final TextEditingController _nombreController = TextEditingController();
  final TextEditingController _edadController = TextEditingController();

  // Lista de deportes disponibles para seleccionar
  final List<String> _deportes = ['Fútbol', 'Baloncesto', 'Tenis'];

  @override
  void dispose() {
    // Liberamos los controladores al destruir el widget
    _nombreController.dispose();
    _edadController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    // Obtenemos el provider para leer y escribir los datos
    final provider = Provider.of<FormularioProvider>(context);

    return Scaffold(
      appBar: AppBar(
        title: const Text('Formulario'),
      ),
      // SingleChildScrollView evita overflow cuando aparece el teclado
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(24.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            // Campo de nombre
            TextField(
              controller: _nombreController,
              decoration: const InputDecoration(
                hintText: 'Nombre',
                border: OutlineInputBorder(),
              ),
              onChanged: (value) => provider.setNombre(value),
            ),

            const SizedBox(height: 16),

            // Campo de edad
            TextField(
              controller: _edadController,
              keyboardType: TextInputType.number, // Teclado numérico
              decoration: const InputDecoration(
                hintText: 'Edad',
                border: OutlineInputBorder(),
              ),
              onChanged: (value) {
                final edad = int.tryParse(value) ?? 0;
                provider.setEdad(edad);
              },
            ),

            const SizedBox(height: 24),

            // Título de la sección de deportes
            const Text(
              'Deportes favoritos',
              style: TextStyle(fontSize: 16),
            ),

            const SizedBox(height: 8),

            // Checkboxes para cada deporte
            ..._deportes.map((deporte) {
              return CheckboxListTile(
                title: Text(deporte),
                // Marcamos el checkbox si el deporte está en la lista del provider
                value: provider.deportesFavoritos.contains(deporte),
                onChanged: (seleccionado) {
                  provider.toggleDeporte(deporte, seleccionado!);
                },
              );
            }),

            const SizedBox(height: 24),

            // Botón enviar: navega a la pantalla de resultados
            Center(
              child: ElevatedButton(
                onPressed: () {
                  Navigator.pushNamed(context, 'resultado');
                },
                child: const Text('Enviar'),
              ),
            ),
          ],
        ),
      ),
    );
  }
}