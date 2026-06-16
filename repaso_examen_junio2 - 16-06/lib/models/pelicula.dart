// Modelo que representa una película obtenida desde la API REST
class Pelicula {
  final int id;
  final String title;
  final String description;
  final int year;
  final String imageUrl;
  final String genre;
  final int stars;

  // Constructor con todos los campos requeridos
  Pelicula({
    required this.id,
    required this.title,
    required this.description,
    required this.year,
    required this.imageUrl,
    required this.genre,
    required this.stars,
  });

  factory Pelicula.fromJson(Map<String, dynamic> json) {
    return Pelicula(
      id:          json['id'] is int ? json['id'] : (json['id'] as double).toInt(),
      title:       json['title'],
      description: json['description'],
      // Convertimos a int por si la API devuelve double
      year:        json['year'] is int ? json['year'] : (json['year'] as double).toInt(),
      imageUrl:    json['image_url'],
      genre:       json['genre'],
      // Convertimos a int por si la API devuelve double
      stars:       json['stars'] is int ? json['stars'] : (json['stars'] as double).toInt(),
    );
  }
}