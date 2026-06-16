package org.iesch.repasojunio2

// Modelo que representa un empleado de Firestore
data class Empleado(
    val id: String = "",
    val nombre: String = "",
    val apellidos: String = "",
    val puesto: String = "",
    val activo: Boolean = false
)