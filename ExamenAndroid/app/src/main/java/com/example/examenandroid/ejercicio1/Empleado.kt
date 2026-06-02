package com.example.examenandroid.ejercicio1

import com.google.firebase.firestore.DocumentId

/**
 * Modelo de datos de un empleado almacenado en Cloud Firestore.
 *
 * Importante para Firestore:
 *  - Necesita valores por defecto en todas las propiedades para poder reconstruir
 *    el objeto automáticamente con toObject() (Firestore usa el constructor vacío).
 *  - Los nombres de las propiedades deben coincidir con los campos del documento en Firestore.
 *
 * @property id        Id del documento en Firestore (lo rellena @DocumentId, no se guarda como campo).
 * @property nombre    Nombre del empleado.
 * @property apellidos Apellidos del empleado.
 * @property puesto    Puesto o cargo del empleado.
 * @property activo    Booleano que controla el color del indicador: true = verde, false = rojo.
 */
data class Empleado(
    @DocumentId val id: String = "",
    val nombre: String = "",
    val apellidos: String = "",
    val puesto: String = "",
    val activo: Boolean = false
)
