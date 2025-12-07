package com.example.appgestionanotas

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appgestionanotas.ui.theme.AppGestionaNotasTheme

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppGestionaNotasTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LoginScreenComplete(
                        onLoginSuccess = {
                            val intent = Intent(this@LoginActivity, DashboardActivity::class.java)
                            startActivity(intent)
                            finish()
                        },
                        onNavigateHome = {
                            val intent = Intent(this@LoginActivity, SplashActivity::class.java)
                            startActivity(intent)
                            finish()
                        },
                        onShowMessage = { mensaje ->
                            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreenComplete(
    onLoginSuccess: () -> Unit,
    onNavigateHome: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    var rol by remember { mutableStateOf("") }
    var nombreApellido by remember { mutableStateOf("") }
    var tipoDocumento by remember { mutableStateOf("") }
    var numeroDocumento by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var showTerms by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var isRegistroMode by remember { mutableStateOf(false) }
    var expandedRol by remember { mutableStateOf(false) }
    var expandedTipoDoc by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFEB3B), // Amarillo
                        Color(0xFFFDD835)  // Amarillo más oscuro
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Barra superior
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFA000)) // Naranja oscuro para la barra
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onNavigateHome,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50), // Verde
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(40.dp)
                ) {
                    Icon(Icons.Default.Home, contentDescription = "Home", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("HOME", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { showTerms = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2196F3), // Azul
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(40.dp)
                ) {
                    Icon(Icons.Default.Info, contentDescription = "Términos", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("TÉRMINOS", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        rol = ""
                        nombreApellido = ""
                        tipoDocumento = ""
                        numeroDocumento = ""
                        correo = ""
                        password = ""
                        errorMessage = ""
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF44336), // Rojo
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(40.dp)
                ) {
                    Icon(Icons.Default.Clear, contentDescription = "Limpiar", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("LIMPIAR", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFC107).copy(alpha = 0.9f)) // Amarillo
                    .padding(vertical = 24.dp, horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "¡BIENVENIDO A TU PLATAFORMA EDUCATIVA \"GESTIONANOTAS\"!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black, // Texto negro en fondo amarillo
                    textAlign = TextAlign.Center,
                    lineHeight = 28.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Organiza tu vida académica, ¡Nota a Nota! Rumbo al éxito.",
                    fontSize = 16.sp,
                    color = Color.Black.copy(alpha = 0.8f), // Texto negro
                    textAlign = TextAlign.Center
                )
            }

            // Logo y Formulario
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "📝",
                    fontSize = 80.sp,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "GestionaNotas",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF008000)
                        )

                        Text(
                            text = if (isRegistroMode) "CONFIGURACIÓN INICIAL" else "INICIAR SESIÓN",
                            fontSize = 16.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                        )

                        if (errorMessage.isNotEmpty()) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFFFFEBEE)
                                )
                            ) {
                                Text(
                                    text = errorMessage,
                                    color = Color(0xFFD32F2F),
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }

                        // DROPDOWN ROL
                        ExposedDropdownMenuBox(
                            expanded = expandedRol,
                            onExpandedChange = { expandedRol = !expandedRol },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            OutlinedTextField(
                                value = rol,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Rol *") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedRol)
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.Person, contentDescription = null)
                                },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth(),
                                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                            )
                            ExposedDropdownMenu(
                                expanded = expandedRol,
                                onDismissRequest = { expandedRol = false }
                            ) {
                                listOf("Docente", "Rector", "Secretario (a)").forEach { option ->
                                    DropdownMenuItem(
                                        text = { Text(option) },
                                        onClick = {
                                            rol = option
                                            expandedRol = false
                                        }
                                    )
                                }
                            }
                        }

                        if (isRegistroMode) {
                            OutlinedTextField(
                                value = nombreApellido,
                                onValueChange = { nombreApellido = it },
                                label = { Text("Nombre y Apellido *") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                singleLine = true
                            )

                            ExposedDropdownMenuBox(
                                expanded = expandedTipoDoc,
                                onExpandedChange = { expandedTipoDoc = !expandedTipoDoc },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                            ) {
                                OutlinedTextField(
                                    value = tipoDocumento,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Tipo de Documento *") },
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedTipoDoc)
                                    },
                                    modifier = Modifier
                                        .menuAnchor()
                                        .fillMaxWidth(),
                                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                                )
                                ExposedDropdownMenu(
                                    expanded = expandedTipoDoc,
                                    onDismissRequest = { expandedTipoDoc = false }
                                ) {
                                    listOf(
                                        "CC" to "Cédula de Ciudadanía",
                                        "TI" to "Tarjeta de Identidad",
                                        "CE" to "Cédula de Extranjería",
                                        "PAS" to "Pasaporte"
                                    ).forEach { (value, label) ->
                                        DropdownMenuItem(
                                            text = { Text("$value - $label") },
                                            onClick = {
                                                tipoDocumento = value
                                                expandedTipoDoc = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            value = numeroDocumento,
                            onValueChange = { numeroDocumento = it },
                            label = { Text("Número de Documento *") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            leadingIcon = {
                                Text("📄", fontSize = 20.sp)
                            }
                        )

                        if (isRegistroMode) {
                            OutlinedTextField(
                                value = correo,
                                onValueChange = { correo = it },
                                label = { Text("Correo Electrónico *") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                                singleLine = true,
                                leadingIcon = {
                                    Icon(Icons.Default.Email, contentDescription = null)
                                }
                            )
                        }

                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Contraseña *") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            singleLine = true,
                            leadingIcon = {
                                Icon(Icons.Default.Lock, contentDescription = null)
                            },
                            trailingIcon = {
                                IconButton(onClick = { showPassword = !showPassword }) {
                                    Text(
                                        text = if (showPassword) "👁" else "🔒",
                                        fontSize = 20.sp
                                    )
                                }
                            }
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                when {
                                    rol.isEmpty() -> errorMessage = "Debe seleccionar un rol"
                                    numeroDocumento.isEmpty() -> errorMessage = "Ingrese número de documento"
                                    password.isEmpty() -> errorMessage = "Ingrese contraseña"
                                    numeroDocumento == "123456" && password == "123456" -> {
                                        onLoginSuccess()
                                    }
                                    else -> {
                                        errorMessage = "Credenciales incorrectas.\nPrueba: 123456 / 123456"
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF4CAF50) // Verde
                            ),
                            shape = RoundedCornerShape(50.dp),
                            enabled = !isLoading
                        ) {
                            Text(
                                text = if (isLoading) "PROCESANDO..." else "INICIAR SESIÓN",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        TextButton(
                            onClick = { /* TODO */ },
                            modifier = Modifier.padding(top = 8.dp)
                        ) {
                            Text(
                                text = "¿Restablecer la contraseña?",
                                color = Color(0xFF008000),
                                fontSize = 14.sp
                            )
                        }

                        Text(
                            text = "Credenciales de prueba:\nDocumento: 123456\nContraseña: 123456",
                            fontSize = 12.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                }
            }
        }

        if (showTerms) {
            TermsDialog(onDismiss = { showTerms = false })
        }
    }
}

@Composable
fun TermsDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("CERRAR", color = Color(0xFF008000), fontWeight = FontWeight.Bold)
            }
        },
        title = {
            Text(
                text = "TÉRMINOS Y CONDICIONES",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(8.dp)
            ) {
                TermsContent()
            }
        },
        modifier = Modifier
            .fillMaxWidth(0.95f)
            .fillMaxHeight(0.8f)
    )
}

@Composable
fun TermsContent() {
    Column(modifier = Modifier.padding(8.dp)) {
        Text(
            text = "TÉRMINOS Y CONDICIONES DEL USO DE LA PLATAFORMA GESTIONANOTAS",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 8.dp),
            textAlign = TextAlign.Center
        )

        Text(
            text = "(Versión 1.0 – 13 de agosto de 2026)",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 16.dp),
            textAlign = TextAlign.Center
        )

        SectionTitle("I. IDENTIFICACIÓN:")
        BulletPoint("Nombre de la empresa: Softyz Company")
        BulletPoint("Dirección: CA 25 A CL 56 EE-36")
        BulletPoint("Teléfono celular: (324) 509-1683")
        BulletPoint("Correo electrónico: softyzcompany@gmail.com")
        BulletPoint("URL: https://centro-softyz.web.app/")

        SectionTitle("II. DESCRIPCIÓN DE LA PLATAFORMA:")
        SectionText(
            "La plataforma GestionaNotas es un sistema de gestión académica diseñada para facilitar la " +
                    "administración de calificaciones, boletines académicos y reportes de asistencias."
        )

        SectionTitle("III. ASIGNACIÓN DE RIESGOS Y RESPONSABILIDAD:")
        SubSectionTitle("Responsabilidades de GestionaNotas:")
        BulletPoint("• Proporcionar acceso seguro y confiable")
        BulletPoint("• Realizar actualizaciones pertinentes")

        SubSectionTitle("Responsabilidades de la Institución:")
        BulletPoint("• Conexión de Internet estable y segura")
        BulletPoint("• Seguridad de datos personales")
        BulletPoint("• Uso según términos establecidos")

        SectionTitle("IV. SEGURIDAD Y USO ADECUADO:")
        BulletPoint("• Base de datos segura")
        BulletPoint("• Manual técnico")
        BulletPoint("• Manual de usuario")

        SectionTitle("V. CONDICIONES DE ENTREGA:")
        BulletPoint("• Entrega: 48 horas tras registro y pago")
        BulletPoint("• Formato: Acceso en línea")
        BulletPoint("• Soporte técnico incluido")

        SectionTitle("VI. DERECHOS DE USO:")
        BulletPoint("• Licencia exclusiva institucional")
        BulletPoint("• Uso solo para gestión académica")
        BulletPoint("• Propiedad intelectual protegida")

        SectionTitle("VII. CONDICIONES DE USO:")
        BulletPoint("• Registro y autenticación obligatorios")
        BulletPoint("• Uso responsable y ético")
        BulletPoint("• Protección de información personal")
        BulletPoint("• Respeto a privacidad de terceros")

        SectionTitle("VIII. ACEPTACIÓN:")
        SectionText(
            "Al utilizar GestionaNotas, acepta estos Términos y Condiciones como acuerdo vinculante."
        )
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        modifier = Modifier.padding(top = 12.dp, bottom = 4.dp),
        color = Color(0xFF008000)
    )
}

@Composable
fun SubSectionTitle(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp,
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
        color = Color(0xFF006400)
    )
}

@Composable
fun SectionText(text: String) {
    Text(
        text = text,
        fontSize = 13.sp,
        modifier = Modifier.padding(vertical = 4.dp),
        lineHeight = 18.sp
    )
}

@Composable
fun BulletPoint(text: String) {
    Text(
        text = text,
        fontSize = 13.sp,
        modifier = Modifier.padding(start = 4.dp, top = 2.dp, bottom = 2.dp),
        lineHeight = 18.sp
    )
}