package com.example.appgestionanotas.calificaciones.data.model

/**
 * Modelo de datos para representar una asignatura
 * @property id Identificador único
 * @property nombre Nombre de la asignatura
 */
data class Asignatura(
    val id: String,
    val nombre: String
) {
    companion object {
        /**
         * Lista de asignaturas por defecto
         */
        fun obtenerAsignaturasDefault(): List<Asignatura> = listOf(
            Asignatura("temp_1", "Matemáticas"),
            Asignatura("temp_2", "Español (Lengua Castellana)"),
            Asignatura("temp_3", "Ciencias Naturales"),
            Asignatura("temp_4", "Ciencias Sociales"),
            Asignatura("temp_5", "Inglés (Idioma Extranjero)"),
            Asignatura("temp_6", "Artística"),
            Asignatura("temp_7", "Cátedra de la Paz"),
            Asignatura("temp_8", "Tecnología"),
            Asignatura("temp_9", "Emprendimiento"),
            Asignatura("temp_10", "Física"),
            Asignatura("temp_11", "Química"),
            Asignatura("temp_12", "Ciencias E.P"),
            Asignatura("temp_13", "Ética y Valores"),
            Asignatura("temp_14", "Religión"),
            Asignatura("temp_15", "Educación Física"),
            Asignatura("temp_16", "Filosofía"),
            Asignatura("temp_17", "Aptitud Verbal"),
            Asignatura("temp_18", "Psicología")
        )

        const val OTRA_ASIGNATURA_ID = "otra"
    }
}