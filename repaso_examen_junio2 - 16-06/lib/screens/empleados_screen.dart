// Pantalla que muestra la lista de empleados desde Firebase Firestore
import 'package:cloud_firestore/cloud_firestore.dart';
import 'package:flutter/material.dart';
import '../models/empleado.dart';

class EmpleadosScreen extends StatelessWidget {
  const EmpleadosScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Empleados'),
      ),
      body: StreamBuilder<QuerySnapshot>(
        // Escuchamos en tiempo real la colección "empleados" de Firestore
        stream: FirebaseFirestore.instance
            .collection('empleados')
            .snapshots(),
        builder: (context, snapshot) {
          // Mientras carga mostramos un indicador
          if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(child: CircularProgressIndicator());
          }

          // Si hay error lo mostramos
          if (snapshot.hasError) {
            return Center(child: Text('Error: ${snapshot.error}'));
          }

          // Convertimos los documentos en objetos Empleado
          final empleados = snapshot.data!.docs.map((doc) {
            return Empleado.fromFirestore(
              doc.data() as Map<String, dynamic>,
              doc.id,
            );
          }).toList();

          return ListView.builder(
            itemCount: empleados.length,
            itemBuilder: (context, index) {
              final empleado = empleados[index];

              // Color de fondo según si es responsable o no
              // Verde100 si es responsable, Rojo100 si no lo es
              final color = empleado.responsable
                  ? Colors.green[100]
                  : Colors.red[100];

              // Icono según si es responsable o no
              final icono = empleado.responsable
                  ? Icons.check_circle
                  : Icons.cancel;

              // Color del icono igual que el fondo pero más oscuro
              final colorIcono = empleado.responsable
                  ? Colors.green
                  : Colors.red;

              return Container(
                margin: const EdgeInsets.symmetric(
                    horizontal: 12, vertical: 6),
                decoration: BoxDecoration(
                  // Color de fondo dependiendo de si es responsable
                  color: color,
                  borderRadius: BorderRadius.circular(12),
                ),
                child: ListTile(
                  // Icono a la izquierda
                  leading: Icon(icono, color: colorIcono),
                  // Nombre y apellidos del empleado
                  title: Text(
                    '${empleado.nombre} ${empleado.apellidos}',
                    style: const TextStyle(fontWeight: FontWeight.bold),
                  ),
                  // Año de nacimiento
                  subtitle: Text('Año: ${empleado.anioNacimiento}'),
                  // Icono a la derecha también
                  trailing: Icon(icono, color: colorIcono),
                ),
              );
            },
          );
        },
      ),
    );
  }
}