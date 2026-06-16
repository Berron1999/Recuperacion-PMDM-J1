// Modelo que representa un empleado de la colección Firestore
class Empleado {
  final String id;
  final String nombre;
  final String apellidos;
  final int anioNacimiento;
  final bool responsable;

  Empleado({
    required this.id,
    required this.nombre,
    required this.apellidos,
    required this.anioNacimiento,
    required this.responsable,
  });

  // Factory constructor que crea un Empleado desde un documento Firestore
  factory Empleado.fromFirestore(Map<String, dynamic> data, String id) {
    return Empleado(
      id:              id,
      nombre:          data['nombre'] ?? '',
      apellidos:       data['apellidos'] ?? '',
      // Convertimos a int por si Firestore devuelve double
      anioNacimiento:  (data['anioNacimiento'] is int)
          ? data['anioNacimiento']
          : (data['anioNacimiento'] as double).toInt(),
      responsable:     data['responsable'] ?? false,
    );
  }
}