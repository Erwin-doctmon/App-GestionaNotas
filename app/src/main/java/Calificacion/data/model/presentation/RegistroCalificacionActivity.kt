package com.example.appgestionanotas.calificaciones.presentation.registro

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appgestionanotas.calificaciones.presentation.grados.GradosActivity
import com.example.appgestionanotas.ui.theme.AppGestionaNotasTheme
import kotlinx.coroutines.launch

class RegistroCalificacionesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val gradoNombre = intent.getStringExtra("GRADO_NOMBRE") ?: "GRADO PREESCOLAR"
        val gradoNumero = intent.getIntExtra("GRADO_NUMERO", 0)
        val asignaturaNombre = intent.getStringExtra("ASIGNATURA_NOMBRE") ?: "Matemáticas"
        val docenteNombre = intent.getStringExtra("DOCENTE_NOMBRE") ?: "Docente"

        setContent {
            AppGestionaNotasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFFFFF00)
                ) {
                    RegistroCalificacionesScreen(
                        gradoNombre = gradoNombre,
                        gradoNumero = gradoNumero,
                        asignaturaNombre = asignaturaNombre,
                        docenteNombre = docenteNombre,
                        onSalirClick = {
                            val intent = Intent(this@RegistroCalificacionesActivity, GradosActivity::class.java)
                            startActivity(intent)
                            finish()
                        }
                    )
                }
            }
        }
    }
}

data class Estudiante(
    val id: Int,
    val nombre: String,
    val apellido: String,
    val documento: String,
    val fechaNacimiento: String = "",
    val acudiente: String = "",
    val numeroTelefonico: String = ""
)

data class CalificacionEstudiante(
    val calificaciones: MutableList<String> = MutableList(10) { "" },
    var notaFinal: String = "",
    var observaciones: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroCalificacionesScreen(
    gradoNombre: String,
    gradoNumero: Int,
    asignaturaNombre: String,
    docenteNombre: String,
    onSalirClick: () -> Unit
) {
    var mostrarFormulario by remember { mutableStateOf(false) }
    var mostrarListado by remember { mutableStateOf(false) }
    var showExportMenu by remember { mutableStateOf(false) }
    var mostrarDesempenos by remember { mutableStateOf(false) }
    var mostrarTitulos by remember { mutableStateOf(false) }

    var anoLectivo by remember { mutableStateOf(2024) }
    var periodo by remember { mutableStateOf(1) }

    var estudiantes by remember { mutableStateOf(listOf<Estudiante>()) }
    var calificaciones by remember { mutableStateOf(mutableMapOf<String, CalificacionEstudiante>()) }

    var desempenosAcademicos by remember { mutableStateOf("") }
    var titulosCalificaciones by remember {
        mutableStateOf(List(10) { i -> "Calificación ${i + 1}" }.toMutableList())
    }

    var nuevoNombre by remember { mutableStateOf("") }
    var nuevoApellido by remember { mutableStateOf("") }
    var nuevoDocumento by remember { mutableStateOf("") }
    var nuevaFechaNacimiento by remember { mutableStateOf("") }
    var nuevoAcudiente by remember { mutableStateOf("") }
    var nuevoTelefono by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFF00))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            TopBarRegistro(
                onAgregarClick = { mostrarFormulario = !mostrarFormulario },
                onGuardarClick = { },
                onExportarClick = { showExportMenu = !showExportMenu },
                onSalirClick = onSalirClick,
                mostrarFormulario = mostrarFormulario,
                showExportMenu = showExportMenu,
                onExportPDF = { showExportMenu = false },
                onExportExcel = { showExportMenu = false }
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "REGISTRO DE CALIFICACIONES",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0D47A1),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 20.dp)
                )

                TarjetasInformacion(
                    docenteNombre = docenteNombre,
                    gradoNombre = gradoNombre,
                    asignaturaNombre = asignaturaNombre
                )

                Spacer(modifier = Modifier.height(20.dp))

                if (mostrarFormulario) {
                    FormularioAgregarEstudiante(
                        nombre = nuevoNombre,
                        onNombreChange = { nuevoNombre = it },
                        apellido = nuevoApellido,
                        onApellidoChange = { nuevoApellido = it },
                        documento = nuevoDocumento,
                        onDocumentoChange = { nuevoDocumento = it },
                        fechaNacimiento = nuevaFechaNacimiento,
                        onFechaNacimientoChange = { nuevaFechaNacimiento = it },
                        acudiente = nuevoAcudiente,
                        onAcudienteChange = { nuevoAcudiente = it },
                        telefono = nuevoTelefono,
                        onTelefonoChange = { nuevoTelefono = it },
                        onGuardar = {
                            mostrarFormulario = false
                            nuevoNombre = ""
                            nuevoApellido = ""
                            nuevoDocumento = ""
                            nuevaFechaNacimiento = ""
                            nuevoAcudiente = ""
                            nuevoTelefono = ""
                        }
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                }

                ControlesSelector(
                    anoLectivo = anoLectivo,
                    onAnoChange = { anoLectivo = it },
                    periodo = periodo,
                    onPeriodoChange = { periodo = it },
                    mostrarListado = mostrarListado,
                    onMostrarListadoClick = {
                        mostrarListado = !mostrarListado
                        if (mostrarListado) {
                            estudiantes = listOf(
                                Estudiante(1, "Juan", "Pérez García", "123456789"),
                                Estudiante(2, "María", "González López", "987654321"),
                                Estudiante(3, "Carlos", "Rodríguez Martínez", "456789123")
                            )
                        } else {
                            estudiantes = listOf()
                        }
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                CuadroDesempenos(
                    desempenos = desempenosAcademicos,
                    onDesempenosChange = { desempenosAcademicos = it },
                    mostrar = mostrarDesempenos,
                    onToggleMostrar = { mostrarDesempenos = !mostrarDesempenos },
                    asignaturaNombre = asignaturaNombre,
                    periodo = periodo,
                    anoLectivo = anoLectivo,
                    onGuardar = { }
                )

                Spacer(modifier = Modifier.height(20.dp))

                CuadroTitulos(
                    titulos = titulosCalificaciones,
                    onTituloChange = { index, valor ->
                        titulosCalificaciones = titulosCalificaciones.toMutableList().apply {
                            this[index] = valor
                        }
                    },
                    mostrar = mostrarTitulos,
                    onToggleMostrar = { mostrarTitulos = !mostrarTitulos },
                    periodo = periodo,
                    anoLectivo = anoLectivo,
                    onGuardar = { }
                )

                Spacer(modifier = Modifier.height(20.dp))

                if (mostrarListado && estudiantes.isNotEmpty()) {
                    EstadisticasCard(
                        calificaciones = calificaciones,
                        totalEstudiantes = estudiantes.size
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    TablaCalificaciones(
                        estudiantes = estudiantes,
                        calificaciones = calificaciones,
                        titulosCalificaciones = titulosCalificaciones,
                        onCalificacionChange = { documento, index, valor ->
                            val calif = calificaciones.getOrPut(documento) { CalificacionEstudiante() }
                            calif.calificaciones[index] = valor

                            val notasValidas = calif.calificaciones
                                .filter { it.isNotEmpty() }
                                .mapNotNull { it.toFloatOrNull() }

                            calif.notaFinal = if (notasValidas.isNotEmpty()) {
                                String.format("%.2f", notasValidas.average())
                            } else {
                                ""
                            }

                            calificaciones = calificaciones.toMutableMap().apply {
                                this[documento] = calif
                            }
                        },
                        onObservacionesChange = { documento, valor ->
                            val calif = calificaciones.getOrPut(documento) { CalificacionEstudiante() }
                            calif.observaciones = valor
                            calificaciones = calificaciones.toMutableMap().apply {
                                this[documento] = calif
                            }
                        }
                    )
                } else if (mostrarListado && estudiantes.isEmpty()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFF8D7DA)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "No hay estudiantes registrados",
                            fontSize = 16.sp,
                            color = Color(0xFF721C24),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(30.dp)
                        )
                    }
                } else {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFE7F3FF)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "Haga clic en \"MOSTRAR LISTADO\" para cargar los estudiantes del grado $gradoNombre",
                            fontSize = 18.sp,
                            color = Color(0xFF004085),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(40.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
fun TopBarRegistro(
    onAgregarClick: () -> Unit,
    onGuardarClick: () -> Unit,
    onExportarClick: () -> Unit,
    onSalirClick: () -> Unit,
    mostrarFormulario: Boolean,
    showExportMenu: Boolean,
    onExportPDF: () -> Unit,
    onExportExcel: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(86.dp),
        color = Color.White,
        shadowElevation = 16.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onAgregarClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF9800)
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .height(44.dp)
                    .widthIn(min = 180.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 12.dp)
            ) {
                Text(
                    text = if (mostrarFormulario) "CANCELAR" else "AGREGAR ESTUDIANTE",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = onGuardarClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50)
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .height(44.dp)
                    .widthIn(min = 180.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 12.dp)
            ) {
                Text(
                    text = "GUARDAR TODO",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Box {
                Button(
                    onClick = onExportarClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2196F3)
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .height(44.dp)
                        .widthIn(min = 180.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 12.dp)
                ) {
                    Text(
                        text = "EXPORTAR",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (showExportMenu) {
                    Card(
                        modifier = Modifier
                            .width(160.dp)
                            .offset(y = 52.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(3.dp, Color(0xFF1976D2)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 20.dp)
                    ) {
                        Column {
                            TextButton(
                                onClick = onExportPDF,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "PDF",
                                    color = Color(0xFF0D47A1),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            HorizontalDivider()
                            TextButton(
                                onClick = onExportExcel,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "EXCEL",
                                    color = Color(0xFF0D47A1),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onSalirClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF44336)
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .height(44.dp)
                    .widthIn(min = 180.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 12.dp)
            ) {
                Text(
                    text = "SALIR",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun TarjetasInformacion(
    docenteNombre: String,
    gradoNombre: String,
    asignaturaNombre: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.95f)
            .padding(vertical = 20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(3.dp, Color(0xFF1A068D)),
        elevation = CardDefaults.cardElevation(defaultElevation = 25.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(40.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TarjetaMorada("DOCENTE:", docenteNombre)
            TarjetaMorada("GRADO:", gradoNombre)
            TarjetaMorada("ASIGNATURA:", asignaturaNombre)
        }
    }
}

@Composable
fun TarjetaMorada(etiqueta: String, valor: String) {
    Card(
        modifier = Modifier
            .width(180.dp)
            .height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF6A1B9A)
        ),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(3.dp, Color(0xFF4A148C)),
        elevation = CardDefaults.cardElevation(defaultElevation = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = etiqueta,
                fontSize = 14.sp,
                color = Color(0xFFFFD600),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = valor,
                fontSize = 14.sp,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun FormularioAgregarEstudiante(
    nombre: String,
    onNombreChange: (String) -> Unit,
    apellido: String,
    onApellidoChange: (String) -> Unit,
    documento: String,
    onDocumentoChange: (String) -> Unit,
    fechaNacimiento: String,
    onFechaNacimientoChange: (String) -> Unit,
    acudiente: String,
    onAcudienteChange: (String) -> Unit,
    telefono: String,
    onTelefonoChange: (String) -> Unit,
    onGuardar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(0.95f),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF3CD)
        ),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(2.dp, Color(0xFFFFC107))
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Agregar Nuevo Estudiante",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 15.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = onNombreChange,
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1976D2),
                        unfocusedBorderColor = Color.Gray
                    )
                )

                OutlinedTextField(
                    value = apellido,
                    onValueChange = onApellidoChange,
                    label = { Text("Apellido") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1976D2),
                        unfocusedBorderColor = Color.Gray
                    )
                )

                OutlinedTextField(
                    value = documento,
                    onValueChange = onDocumentoChange,
                    label = { Text("Documento") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1976D2),
                        unfocusedBorderColor = Color.Gray
                    )
                )

                OutlinedTextField(
                    value = fechaNacimiento,
                    onValueChange = onFechaNacimientoChange,
                    label = { Text("Fecha de Nacimiento (opcional)") },
                    placeholder = { Text("YYYY-MM-DD") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1976D2),
                        unfocusedBorderColor = Color.Gray
                    )
                )

                OutlinedTextField(
                    value = acudiente,
                    onValueChange = onAcudienteChange,
                    label = { Text("Acudiente") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1976D2),
                        unfocusedBorderColor = Color.Gray
                    )
                )

                OutlinedTextField(
                    value = telefono,
                    onValueChange = onTelefonoChange,
                    label = { Text("Número Telefónico (opcional)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1976D2),
                        unfocusedBorderColor = Color.Gray
                    )
                )
            }

            Button(
                onClick = onGuardar,
                modifier = Modifier
                    .padding(top = 15.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF28A745)
                ),
                shape = RoundedCornerShape(5.dp)
            ) {
                Text(
                    text = "GUARDAR ESTUDIANTE",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ControlesSelector(
    anoLectivo: Int,
    onAnoChange: (Int) -> Unit,
    periodo: Int,
    onPeriodoChange: (Int) -> Unit,
    mostrarListado: Boolean,
    onMostrarListadoClick: () -> Unit
) {
    var expandedAno by remember { mutableStateOf(false) }
    var expandedPeriodo by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 30.dp)
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.Bottom
    ) {
        Column {
            Text(
                text = "AÑO LECTIVO:",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0D47A1)
            )
            Spacer(modifier = Modifier.height(8.dp))
            ExposedDropdownMenuBox(
                expanded = expandedAno,
                onExpandedChange = { expandedAno = !expandedAno }
            ) {
                OutlinedTextField(
                    value = anoLectivo.toString(),
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedAno) },
                    modifier = Modifier
                        .width(180.dp)
                        .menuAnchor(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1976D2),
                        unfocusedBorderColor = Color(0xFF1976D2)
                    )
                )
                ExposedDropdownMenu(
                    expanded = expandedAno,
                    onDismissRequest = { expandedAno = false }
                ) {
                    (2020..2030).forEach { year ->
                        DropdownMenuItem(
                            text = { Text(year.toString()) },
                            onClick = {
                                onAnoChange(year)
                                expandedAno = false
                            }
                        )
                    }
                }
            }
        }

        Column {
            Text(
                text = "PERÍODO:",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0D47A1)
            )
            Spacer(modifier = Modifier.height(8.dp))
            ExposedDropdownMenuBox(
                expanded = expandedPeriodo,
                onExpandedChange = { expandedPeriodo = !expandedPeriodo }
            ) {
                OutlinedTextField(
                    value = "Período $periodo",
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPeriodo) },
                    modifier = Modifier
                        .width(180.dp)
                        .menuAnchor(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1976D2),
                        unfocusedBorderColor = Color(0xFF1976D2)
                    )
                )
                ExposedDropdownMenu(
                    expanded = expandedPeriodo,
                    onDismissRequest = { expandedPeriodo = false }
                ) {
                    (1..4).forEach { p ->
                        DropdownMenuItem(
                            text = { Text("Período $p") },
                            onClick = {
                                onPeriodoChange(p)
                                expandedPeriodo = false
                            }
                        )
                    }
                }
            }
        }

        Button(
            onClick = onMostrarListadoClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF9C27B0)
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .height(56.dp)
                .widthIn(min = 180.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 12.dp)
        ) {
            Text(
                text = if (mostrarListado) "OCULTAR LISTADO" else "MOSTRAR LISTADO",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CuadroDesempenos(
    desempenos: String,
    onDesempenosChange: (String) -> Unit,
    mostrar: Boolean,
    onToggleMostrar: () -> Unit,
    asignaturaNombre: String,
    periodo: Int,
    anoLectivo: Int,
    onGuardar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(0.95f),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE8F4F8)
        ),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(2.dp, Color(0xFF17A2B8))
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "📋 Desempeños Académicos - $asignaturaNombre (Período $periodo, $anoLectivo)",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0C5460),
                    modifier = Modifier.weight(1f)
                )

                Button(
                    onClick = onToggleMostrar,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF17A2B8)
                    ),
                    shape = RoundedCornerShape(5.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Text(
                        text = if (mostrar) "OCULTAR" else "MOSTRAR",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
            if (mostrar) {
                Spacer(modifier = Modifier.height(15.dp))

                OutlinedTextField(
                    value = desempenos,
                    onValueChange = onDesempenosChange,
                    placeholder = { Text("Escriba aquí los desempeños académicos que se evaluarán en esta asignatura durante este período...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF17A2B8),
                        unfocusedBorderColor = Color(0xFF17A2B8)
                    )
                )

                Button(
                    onClick = onGuardar,
                    modifier = Modifier
                        .padding(top = 10.dp)
                        .height(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF17A2B8)
                    ),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Text(
                        text = "GUARDAR DESEMPEÑOS",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "💡 Esta información será utilizada en el boletín general del estudiante.",
                    fontSize = 12.sp,
                    color = Color(0xFF0C5460),
                    modifier = Modifier.padding(top = 10.dp)
                )
            }
        }
    }
}
@Composable
fun CuadroTitulos(
    titulos: List<String>,
    onTituloChange: (Int, String) -> Unit,
    mostrar: Boolean,
    onToggleMostrar: () -> Unit,
    periodo: Int,
    anoLectivo: Int,
    onGuardar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(0.95f),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8E8FF)
        ),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(2.dp, Color(0xFF9C27B0))
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "✏️ Títulos de Calificaciones (Período $periodo, $anoLectivo)",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6A1B9A),
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = onToggleMostrar,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    ),
                    shape = RoundedCornerShape(5.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Text(
                        text = if (mostrar) "OCULTAR" else "MOSTRAR",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }

            if (mostrar) {
                Spacer(modifier = Modifier.height(15.dp))

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    titulos.forEachIndexed { index, titulo ->
                        OutlinedTextField(
                            value = titulo,
                            onValueChange = { onTituloChange(index, it) },
                            label = { Text("Calificación ${index + 1}", fontSize = 13.sp) },
                            placeholder = { Text("Título calificación ${index + 1}") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF9C27B0),
                                unfocusedBorderColor = Color(0xFF9C27B0)
                            )
                        )
                    }
                }

                Button(
                    onClick = onGuardar,
                    modifier = Modifier
                        .padding(top = 15.dp)
                        .height(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    ),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Text(
                        text = "GUARDAR TÍTULOS",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "💡 Personalice los nombres de cada calificación (ej: \"Evaluación escrita\", \"Taller\", \"Proyecto\", etc.)",
                    fontSize = 12.sp,
                    color = Color(0xFF6A1B9A),
                    modifier = Modifier.padding(top = 10.dp)
                )
            }
        }
    }
}
@Composable
fun EstadisticasCard(
    calificaciones: Map<String, CalificacionEstudiante>,
    totalEstudiantes: Int
) {
    val notasFinales = calificaciones.values
        .mapNotNull { it.notaFinal.toFloatOrNull() }
    val promedio = if (notasFinales.isNotEmpty()) {
        notasFinales.average()
    } else 0.0

    val aprobados = notasFinales.count { it >= 3.0f }
    val reprobados = notasFinales.count { it < 3.0f }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp)
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterHorizontally)
    ) {
        EstadisticaCard("ESTUDIANTES", totalEstudiantes.toString())
        EstadisticaCard("PROMEDIO", String.format("%.2f", promedio))
        EstadisticaCard("APROBADOS", aprobados.toString())
        EstadisticaCard("REPROBADOS", reprobados.toString())
    }
}
@Composable
fun EstadisticaCard(titulo: String, valor: String) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF6A1B9A)
        ),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(3.dp, Color(0xFF4A148C)),
        elevation = CardDefaults.cardElevation(defaultElevation = 18.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = titulo,
                fontSize = 14.sp,
                color = Color(0xFFFFD600),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = valor,
                fontSize = 20.sp,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}
@Composable
fun TablaCalificaciones(
    estudiantes: List<Estudiante>,
    calificaciones: Map<String, CalificacionEstudiante>,
    titulosCalificaciones: List<String>,
    onCalificacionChange: (String, Int, String) -> Unit,
    onObservacionesChange: (String, String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, Color(0xFF1976D2)),
        elevation = CardDefaults.cardElevation(defaultElevation = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
// Encabezado
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "ID",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .width(60.dp)
                        .background(Color(0xFFFF9800))
                        .padding(12.dp),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "ESTUDIANTE",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .width(220.dp)
                        .background(Color(0xFF1976D2))
                        .padding(12.dp),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "DOCUMENTO",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .width(120.dp)
                        .background(Color(0xFF1976D2))
                        .padding(12.dp),
                    textAlign = TextAlign.Center
                )
                titulosCalificaciones.forEach { titulo ->
                    Text(
                        text = titulo.take(10),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier
                            .width(100.dp)
                            .background(Color(0xFF1976D2))
                            .padding(8.dp),
                        textAlign = TextAlign.Center
                    )
                }
                Text(
                    text = "NOTA FINAL",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .width(100.dp)
                        .background(Color(0xFF757575))
                        .padding(12.dp),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "OBSERVACIONES",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .width(200.dp)
                        .background(Color(0xFF1976D2))
                        .padding(12.dp),
                    textAlign = TextAlign.Center
                )
            }
            // Filas de estudiantes
            estudiantes.forEachIndexed { index, estudiante ->
                val calif = calificaciones[estudiante.documento] ?: CalificacionEstudiante()
                val notaFinal = calif.notaFinal.toFloatOrNull()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (index % 2 == 0) Color(0xFFE3F2FD) else Color.White)
                ) {
                    Text(
                        text = "${index + 1}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .width(60.dp)
                            .padding(12.dp),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "${estudiante.apellido} ${estudiante.nombre}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0D47A1),
                        modifier = Modifier
                            .width(220.dp)
                            .padding(12.dp)
                    )
                    Text(
                        text = estudiante.documento,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .width(120.dp)
                            .padding(12.dp),
                        textAlign = TextAlign.Center
                    )

                    (0..9).forEach { idx ->
                        OutlinedTextField(
                            value = calif.calificaciones[idx],
                            onValueChange = { valor ->
                                if (valor.isEmpty() || valor.toFloatOrNull()?.let { it in 0f..5f } == true) {
                                    onCalificacionChange(estudiante.documento, idx, valor)
                                }
                            },
                            placeholder = { Text("0.0", fontSize = 12.sp) },
                            modifier = Modifier
                                .width(100.dp)
                                .padding(4.dp),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFFFF6F00),
                                unfocusedBorderColor = Color(0xFF90CAF9)
                            ),
                            textStyle = LocalTextStyle.current.copy(
                                textAlign = TextAlign.Center,
                                fontSize = 14.sp
                            )
                        )
                    }

                    Box(
                        modifier = Modifier
                            .width(100.dp)
                            .padding(4.dp)
                            .background(
                                if (notaFinal != null) {
                                    if (notaFinal >= 3.0f) Color(0xFF2E7D32) else Color(0xFFC62828)
                                } else Color(0xFF757575),
                                RoundedCornerShape(6.dp)
                            )
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = calif.notaFinal.ifEmpty { "-" },
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }

                    OutlinedTextField(
                        value = calif.observaciones,
                        onValueChange = { onObservacionesChange(estudiante.documento, it) },
                        placeholder = { Text("Observaciones...", fontSize = 12.sp) },
                        modifier = Modifier
                            .width(200.dp)
                            .padding(4.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFFF6F00),
                            unfocusedBorderColor = Color(0xFF90CAF9)
                        )
                    )
                }
            }
        }
    }
}
