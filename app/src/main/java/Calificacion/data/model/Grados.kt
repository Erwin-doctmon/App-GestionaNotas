package com.example.appgestionanotas.calificaciones.data.model

/**
 * Modelo de datos para representar un grado escolar
 * @property numero Número del grado (0-11)
 * @property nombre Nombre completo del grado
 */
data class Grado(
    val numero: Int,
    val nombre: String
) {
    companion object {
        /**
         * Lista de todos los grados disponibles
         */
        fun obtenerTodosLosGrados(): List<Grado> = listOf(
            Grado(0, "GRADO PREESCOLAR"),
            Grado(1, "GRADO PRIMERO"),
            Grado(2, "GRADO SEGUNDO"),
            Grado(3, "GRADO TERCERO"),
            Grado(4, "GRADO CUARTO"),
            Grado(5, "GRADO QUINTO"),
            Grado(6, "GRADO SEXTO"),
            Grado(7, "GRADO SÉPTIMO"),
            Grado(8, "GRADO OCTAVO"),
            Grado(9, "GRADO NOVENO"),
            Grado(10, "GRADO DÉCIMO"),
            Grado(11, "GRADO UNDÉCIMO")
        )
    }
}