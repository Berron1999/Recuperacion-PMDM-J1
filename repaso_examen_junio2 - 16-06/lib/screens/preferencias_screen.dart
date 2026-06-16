// Pantalla de preferencias: igual que el formulario pero guardando
// los datos en SharedPreferences para que persistan entre sesiones
import 'package:flutter/material.dart';
import '../services/services.dart';

class PreferenciasScreen extends StatefulWidget {
  const PreferenciasScreen({super.key});

  @override
  State<PreferenciasScreen> createState() => _PreferenciasScreenState();
}

class _PreferenciasScreenState extends State<PreferenciasScreen> {
  // Instancia del singleton de preferencias
  final Preferencias _prefs = Preferencias();

  // Controladores inicializados con los valores guardados previamente
  late TextEditingController _nombreController;
  late TextEditingController _edadController;

  // Lista de deportes disponibles
  final List<String> _deportes = ['Fútbol', 'Baloncesto', 'Tenis'];

  // Lista de deportes seleccionados, cargada desde SharedPreferences
  late List<String> _deportesSeleccionados;

  @override
  void initState() {
    super.initState();
    // Cargamos los valores guardados anteriormente en SharedPreferences
    _nombreController = TextEditingController(text: _prefs.nombre);
    _edadController = TextEditingController(
        text: _prefs.edad == 0 ? '' : _prefs.edad.toString());
    _deportesSeleccionados = List.from(_prefs.deportesFavoritos);
  }

  @override
  void dispose() {
    _nombreController.dispose();
    _edadController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Preferencias'),
      ),
      // SingleChildScrollView evita overflow cuando aparece el teclado
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(24.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            // Campo de nombre con el valor guardado previamente
            TextField(
              controller: _nombreController,
              decoration: const InputDecoration(
                hintText: 'Nombre',
                border: OutlineInputBorder(),
              ),
              // Guardamos en SharedPreferences cada vez que cambia
              onChanged: (value) => _prefs.nombre = value,
            ),

            const SizedBox(height: 16),

            // Campo de edad con el valor guardado previamente
            TextField(
              controller: _edadController,
              keyboardType: TextInputType.number,
              decoration: const InputDecoration(
                hintText: 'Edad',
                border: OutlineInputBorder(),
              ),
              onChanged: (value) {
                final edad = int.tryParse(value) ?? 0;
                _prefs.edad = edad;
              },
            ),

            const SizedBox(height: 24),

            const Text(
              'Deportes favoritos',
              style: TextStyle(fontSize: 16),
            ),

            const SizedBox(height: 8),

            // Checkboxes con los deportes guardados previamente marcados
            ..._deportes.map((deporte) {
              return CheckboxListTile(
                title: Text(deporte),
                value: _deportesSeleccionados.contains(deporte),
                onChanged: (seleccionado) {
                  setState(() {
                    if (seleccionado!) {
                      _deportesSeleccionados.add(deporte);
                    } else {
                      _deportesSeleccionados.remove(deporte);
                    }
                    // Guardamos la lista actualizada en SharedPreferences
                    _prefs.deportesFavoritos = _deportesSeleccionados;
                  });
                },
              );
            }),

            const SizedBox(height: 24),

            // Botón enviar
            Center(
              child: ElevatedButton(
                onPressed: () {
                  // Mostramos un SnackBar confirmando que se han guardado
                  ScaffoldMessenger.of(context).showSnackBar(
                    const SnackBar(
                      content: Text('Preferencias guardadas correctamente'),
                    ),
                  );
                },
                child: const Text('Guardar'),
              ),
            ),
          ],
        ),
      ),
    );
  }
}