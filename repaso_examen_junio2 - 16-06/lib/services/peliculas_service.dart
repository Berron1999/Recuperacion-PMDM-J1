// Servicio que gestiona las llamadas a la API REST de películas
import 'dart:convert'; // Para decodificar el JSON
import 'package:http/http.dart' as http; // Paquete http para las peticiones
import '../models/pelicula.dart';

class PeliculasService {
  // URL base de la API
  final String _baseUrl = 'https://devsapihub.com/api-movies';

  // Método que obtiene la lista completa de películas desde la API
  Future<List<Pelicula>> getPeliculas() async {
    // Realizamos la petición GET a la API
    final response = await http.get(Uri.parse(_baseUrl));

    if (response.statusCode == 200) {
      // Si la respuesta es correcta, decodificamos el JSON
      final List<dynamic> data = json.decode(response.body);

      // Convertimos cada elemento del array en un objeto Pelicula
      return data.map((json) => Pelicula.fromJson(json)).toList();
    } else {
      // Si hay error lanzamos una excepción
      throw Exception('Error al cargar las películas');
    }
  }
}