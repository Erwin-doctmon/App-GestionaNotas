package com.example.appgestionanotas.calificaciones.presentation.formulario

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.appgestionanotas.calificaciones.data.model.Asignatura
import com.example.appgestionanotas.calificaciones.presentation.grados.GradosActivity
import com.example.appgestionanotas.ui.theme.AppGestionaNotasTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class FormularioCalificacionActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val gradoNombre = intent.getStringExtra("GRADO_NOMBRE") ?: "GRADO PREESCOLAR"
        val gradoNumero = intent.getIntExtra("GRADO_NUMERO", 0)

        setContent {
            AppGestionaNotasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFFFF957)
                ) {
                    FormularioCalificacionScreen(
                        gradoNombre = gradoNombre,
                        gradoNumero = gradoNumero,
                        onHomeClick = {
                            val homeIntent = Intent(this@FormularioCalificacionActivity, GradosActivity::class.java)
                            startActivity(homeIntent)
                            finish()
                        },
                        onLoginSuccess = { asignaturaNombre, docenteNombre ->
                            navegarARegistroCalificaciones(
                                gradoNombre,
                                gradoNumero,
                                asignaturaNombre,
                                docenteNombre
                            )
                        }
                    )
                }
            }
        }
    }

    private fun navegarARegistroCalificaciones(
        gradoNombre: String,
        gradoNumero: Int,
        asignaturaNombre: String,
        docenteNombre: String
    ) {
        val intent = Intent(
            this,
            com.example.appgestionanotas.calificaciones.presentation.registro.RegistroCalificacionesActivity::class.java
        )
        intent.putExtra("GRADO_NOMBRE", gradoNombre)
        intent.putExtra("GRADO_NUMERO", gradoNumero)
        intent.putExtra("ASIGNATURA_NOMBRE", asignaturaNombre)
        intent.putExtra("DOCENTE_NOMBRE", docenteNombre)
        startActivity(intent)
        finish()
    }
}

@Composable
fun FormularioCalificacionScreen(
    gradoNombre: String,
    gradoNumero: Int,
    onHomeClick: () -> Unit,
    onLoginSuccess: (String, String) -> Unit
) {
    var asignaturaSeleccionada by remember { mutableStateOf("") }
    var otraAsignatura by remember { mutableStateOf("") }
    var numeroDocumento by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    var showModal by remember { mutableStateOf(false) }
    var modalType by remember { mutableStateOf("") }
    var modalText by remember { mutableStateOf("") }

    val asignaturas = remember { Asignatura.obtenerAsignaturasDefault() }
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF957))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            TopBarFormulario(onHomeClick = onHomeClick)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(top = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(40.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = gradoNombre,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF111111),
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 10.dp)
                    )

                    Text(
                        text = "📝",
                        fontSize = 72.sp,
                        modifier = Modifier.size(72.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(40.dp))

                Card(
                    modifier = Modifier
                        .width(400.dp)
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 8.dp
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(3.dp, Color(0xFFFC0303), RoundedCornerShape(10.dp))
                            .padding(horizontal = 18.dp, vertical = 20.dp)
                    ) {
                        Text(
                            text = "LOGIN - CALIFICACIONES",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Italic,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp)
                        )

                        HorizontalDivider(
                            color = Color(0xFFFF0000),
                            thickness = 3.dp,
                            modifier = Modifier.padding(bottom = 14.dp)
                        )

                        if (error.isNotEmpty()) {
                            Text(
                                text = error,
                                color = Color.Red,
                                fontSize = 12.sp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFFEBEE), RoundedCornerShape(4.dp))
                                    .padding(8.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                        }

                        FormLabel("Asignatura *")
                        DropdownAsignatura(
                            asignaturas = asignaturas,
                            selectedId = asignaturaSeleccionada,
                            onSelect = { asignaturaSeleccionada = it },
                            enabled = !isLoading
                        )

                        if (asignaturaSeleccionada == Asignatura.OTRA_ASIGNATURA_ID) {
                            Spacer(modifier = Modifier.height(14.dp))
                            FormLabel("Nueva Asignatura *")
                            FormTextField(
                                value = otraAsignatura,
                                onValueChange = { otraAsignatura = it },
                                placeholder = "Nombre de la asignatura",
                                enabled = !isLoading
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        FormLabel("Número de Documento *")
                        FormTextField(
                            value = numeroDocumento,
                            onValueChange = { numeroDocumento = it },
                            placeholder = "ej: 1234567890",
                            enabled = !isLoading,
                            keyboardType = KeyboardType.Number
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        FormLabel("Contraseña *")
                        PasswordField(
                            value = password,
                            onValueChange = { password = it },
                            showPassword = showPassword,
                            onToggleVisibility = { showPassword = !showPassword },
                            enabled = !isLoading
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = {
                                error = ""

                                if (numeroDocumento.isEmpty() || password.isEmpty() || asignaturaSeleccionada.isEmpty()) {
                                    error = "Por favor complete todos los campos"
                                    modalType = "invalid"
                                    modalText = error
                                    showModal = true
                                    return@Button
                                }

                                if (asignaturaSeleccionada == Asignatura.OTRA_ASIGNATURA_ID && otraAsignatura.trim().isEmpty()) {
                                    error = "Por favor ingrese el nombre de la asignatura"
                                    modalType = "invalid"
                                    modalText = error
                                    showModal = true
                                    return@Button
                                }

                                isLoading = true

                                scope.launch {
                                    delay(1500)
                                    isLoading = false
                                    modalType = "valid"
                                    modalText = "✅ ACCESO VÁLIDO"
                                    showModal = true

                                    delay(1500)

                                    // Obtener el nombre de la asignatura
                                    val nombreAsignatura = if (asignaturaSeleccionada == Asignatura.OTRA_ASIGNATURA_ID) {
                                        otraAsignatura
                                    } else {
                                        asignaturas.find { it.id == asignaturaSeleccionada }?.nombre ?: "Matemáticas"
                                    }

                                    // Obtener nombre del docente (puedes modificar esto según tu lógica)
                                    val nombreDocente = "Docente: $numeroDocumento"

                                    // Llamar al callback con los datos
                                    onLoginSuccess(nombreAsignatura, nombreDocente)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF1F9A1F)
                            ),
                            shape = RoundedCornerShape(8.dp),
                            enabled = !isLoading
                        ) {
                            Text(
                                text = if (isLoading) "VERIFICANDO..." else "ACCEDER",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 15.dp)
                                .background(Color(0xFFE3F2FD), RoundedCornerShape(4.dp))
                                .padding(8.dp)
                        ) {
                            Text(
                                text = "Acceso permitido para: Rector y Docente",
                                fontSize = 12.sp,
                                color = Color(0xFF1565C0),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }

    if (showModal) {
        ModalRespuesta(
            type = modalType,
            text = modalText,
            onDismiss = {
                showModal = false
                scope.launch {
                    delay(300)
                    error = ""
                }
            }
        )
    }
}

@Composable
fun TopBarFormulario(onHomeClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        color = Color.White,
        shadowElevation = 6.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onHomeClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF24B424)
                ),
                shape = RoundedCornerShape(30.dp),
                modifier = Modifier.height(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "HOME",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun FormLabel(text: String) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Black,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
fun FormTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    enabled: Boolean = true,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, fontSize = 14.sp) },
        modifier = Modifier.fillMaxWidth(),
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF111111),
            unfocusedBorderColor = Color(0xFF111111)
        ),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}

@Composable
fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    showPassword: Boolean,
    onToggleVisibility: () -> Unit,
    enabled: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text("••••••••", fontSize = 14.sp) },
        visualTransformation = PasswordVisualTransformation(),
        modifier = Modifier.fillMaxWidth(),
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF111111),
            unfocusedBorderColor = Color(0xFF111111)
        ),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
    )
}

@Composable
fun DropdownAsignatura(
    asignaturas: List<Asignatura>,
    selectedId: String,
    onSelect: (String) -> Unit,
    enabled: Boolean = true
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedAsignatura = asignaturas.find { it.id == selectedId }

    Box(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = selectedAsignatura?.nombre ?: "Seleccione una asignatura",
            onValueChange = {},
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = enabled) { expanded = true },
            enabled = false,
            colors = OutlinedTextFieldDefaults.colors(
                disabledTextColor = Color.Black,
                disabledBorderColor = Color(0xFF111111),
                disabledPlaceholderColor = Color.Gray
            )
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            asignaturas.forEach { asignatura ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = asignatura.nombre,
                            fontSize = 14.sp
                        )
                    },
                    onClick = {
                        onSelect(asignatura.id)
                        expanded = false
                    }
                )
            }
            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
            DropdownMenuItem(
                text = {
                    Text(
                        text = "Otra... ¿Cuál?",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1976D2)
                    )
                },
                onClick = {
                    onSelect(Asignatura.OTRA_ASIGNATURA_ID)
                    expanded = false
                }
            )
        }
    }
}

@Composable
fun ModalRespuesta(
    type: String,
    text: String,
    onDismiss: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(2500)
        onDismiss()
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .width(260.dp)
                .padding(16.dp),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (type == "valid") Color(0xFF2ECC71) else Color(0xFFE74C3C)
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 18.dp
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        4.dp,
                        if (type == "valid") Color(0xFF1AA85A) else Color(0xFFC0392B),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(18.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = text,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}