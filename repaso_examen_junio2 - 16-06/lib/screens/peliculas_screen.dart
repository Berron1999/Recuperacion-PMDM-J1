// Pantalla que muestra la lista de películas obtenidas desde la API REST
import 'package:flutter/material.dart';
import '../models/pelicula.dart';
import '../services/services.dart';

class PeliculasScreen extends StatefulWidget {
  const PeliculasScreen({super.key});

  @override
  State<PeliculasScreen> createState() => _PeliculasScreenState();
}

class _PeliculasScreenState extends State<PeliculasScreen> {
  // Instancia del servicio de películas
  final PeliculasService _service = PeliculasService();

  // Future que contendrá la lista de películas cuando se resuelva
  late Future<List<Pelicula>> _peliculas;

  @override
  void initState() {
    super.initState();
    // Iniciamos la petición a la API al crear la pantalla
    _peliculas = _service.getPeliculas();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('API Rest'),
      ),
      body: FutureBuilder<List<Pelicula>>(
        future: _peliculas,
        builder: (context, snapshot) {
          // Mientras carga mostramos un indicador de carga
          if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(child: CircularProgressIndicator());
          }

          // Si hay error lo mostramos en pantalla
          if (snapshot.hasError) {
            return Center(child: Text('Error: ${snapshot.error}'));
          }

          // Si tenemos datos, mostramos la lista de películas
          final peliculas = snapshot.data!;
          return ListView.builder(
            itemCount: peliculas.length,
            itemBuilder: (context, index) {
              final pelicula = peliculas[index];
              return Card(
                margin: const EdgeInsets.symmetric(
                    horizontal: 12, vertical: 8),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    // Imagen de la película
                    ClipRRect(
                      borderRadius: const BorderRadius.vertical(
                          top: Radius.circular(12)),
                      child: Image.network(
                        pelicula.imageUrl,
                        width: double.infinity,
                        height: 200,
                        fit: BoxFit.cover,
                        // Si la imagen falla mostramos un icono
                        errorBuilder: (ctx, err, stack) =>
                            const Icon(Icons.broken_image, size: 80),
                      ),
                    ),
                    Padding(
                      padding: const EdgeInsets.all(12.0),
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          // Título de la película
                          Text(
                            pelicula.title,
                            style: const TextStyle(
                                fontSize: 18,
                                fontWeight: FontWeight.bold),
                          ),
                          const SizedBox(height: 4),
                          // Año y género
                          Text(
                            'Año: ${pelicula.year} · ${pelicula.genre}',
                            style: TextStyle(color: Colors.grey[600]),
                          ),
                          const SizedBox(height: 8),
                          // Descripción
                          Text(pelicula.description),
                        ],
                      ),
                    ),
                  ],
                ),
              );
            },
          );
        },
      ),
    );
  }
}