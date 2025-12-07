package com.example.appgestionanotas.calificaciones.data.model

/**
 * Respuesta del servidor al hacer login
 */
data class LoginResponse(
    val success: Boolean,
    val message: String?,
    val token: String?,
    val usuario: Usuario?
)

/**
 * Información del usuario autenticado
 */
data class Usuario(
    val ID_Usuario: String,
    val Nombre: String,
    val Apellido: String,
    val Rol: String
)

/**
 * Datos de sesión guardados localmente
 */
data class SessionData(
    val docente: Usuario,
    val grado: String,
    val gradoNumero: Int,
    val asignatura: AsignaturaReal
)

/**
 * Asignatura real de la base de datos
 */
data class AsignaturaReal(
    val id: String,
    val nombre: String
)