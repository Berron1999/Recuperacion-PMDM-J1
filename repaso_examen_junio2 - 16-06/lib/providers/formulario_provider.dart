// Provider que almacena los datos del formulario
// y los mantiene disponibles en toda la aplicación
import 'package:flutter/material.dart';

class FormularioProvider extends ChangeNotifier {
  // Datos que el usuario introduce en el formulario
  String nombre = '';
  int edad = 0;

  // Lista de deportes seleccionados mediante checkboxes
  List<String> deportesFavoritos = [];

  // Método para actualizar el nombre y notificar a los widgets que escuchan
  void setNombre(String value) {
    nombre = value;
    notifyListeners();
  }

  // Método para actualizar la edad
  void setEdad(int value) {
    edad = value;
    notifyListeners();
  }

  // Método para añadir o quitar un deporte de la lista
  void toggleDeporte(String deporte, bool seleccionado) {
    if (seleccionado) {
      // Si se marca el checkbox, añadimos el deporte
      deportesFavoritos.add(deporte);
    } else {
      // Si se desmarca, lo eliminamos
      deportesFavoritos.remove(deporte);
    }
    notifyListeners();
  }
}