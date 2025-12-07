package com.example.appgestionanotas

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appgestionanotas.calificaciones.presentation.grados.GradosActivity
import com.example.appgestionanotas.ui.theme.AppGestionaNotasTheme

class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppGestionaNotasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFFFFF00)
                ) {
                    DashboardScreen(
                        onHomeClick = {
                            val intent = Intent(this@DashboardActivity, LoginActivity::class.java)
                            startActivity(intent)
                            finish()
                        },
                        onLogoutClick = {
                            val intent = Intent(this@DashboardActivity, LoginActivity::class.java)
                            startActivity(intent)
                            finish()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun DashboardScreen(
    onHomeClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    var showUserModal by remember { mutableStateOf(false) }
    var showSearchModal by remember { mutableStateOf(false) }
    var showNotificationModal by remember { mutableStateOf(false) }
    var showMessageModal by remember { mutableStateOf(false) }
    var showAccessibilityModal by remember { mutableStateOf(false) }

    val notificationCount = remember { mutableStateOf(3) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFF00))
    ) {
        TopNavigationBar(
            userName = "Usuario",
            onHomeClick = onHomeClick,
            onUserClick = { showUserModal = true },
            onLogoutClick = onLogoutClick
        )

        MainHeader()

        SubMenuBar(
            notificationCount = notificationCount.value,
            onSearchClick = { showSearchModal = true },
            onNotificationClick = { showNotificationModal = true },
            onMessageClick = { showMessageModal = true }
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                FeatureGrid(context = context)
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            ) {
                FloatingActionButton(
                    onClick = { showAccessibilityModal = true },
                    containerColor = Color(0xFF4CAF50),
                    modifier = Modifier.size(56.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Accesibilidad",
                        tint = Color.White
                    )
                }
            }
        }

        DashboardFooter()
    }

    if (showUserModal) {
        UserModal(onDismiss = { showUserModal = false })
    }
    if (showSearchModal) {
        SearchModal(onDismiss = { showSearchModal = false })
    }
    if (showNotificationModal) {
        NotificationModal(onDismiss = { showNotificationModal = false })
    }
    if (showMessageModal) {
        MessageModal(onDismiss = { showMessageModal = false })
    }
    if (showAccessibilityModal) {
        AccessibilityModal(onDismiss = { showAccessibilityModal = false })
    }
}

@Composable
fun TopNavigationBar(
    userName: String,
    onHomeClick: () -> Unit,
    onUserClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1B5E20))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onHomeClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50)
            ),
            modifier = Modifier.height(40.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "Home",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text("HOME", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFF00897B))
                .clickable { onUserClick() }
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = "Usuario",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = userName,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Button(
            onClick = onLogoutClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD32F2F)
            ),
            modifier = Modifier.height(40.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ExitToApp,
                contentDescription = "Cerrar Sesión",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text("CERRAR SESIÓN", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun MainHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFEB3B))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "📝",
            fontSize = 40.sp,
            modifier = Modifier.size(50.dp)
        )

        Text(
            text = "¡BIENVENIDO/A A LA PLATAFORMA!",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E20),
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = "🏫",
            fontSize = 40.sp,
            modifier = Modifier.size(50.dp)
        )
    }
}

@Composable
fun SubMenuBar(
    notificationCount: Int,
    onSearchClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onMessageClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFF9C4))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "INICIO",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E20)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            IconButton(
                onClick = onSearchClick,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF2196F3))
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Box {
                IconButton(
                    onClick = onNotificationClick,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFF9800))
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notificaciones",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                if (notificationCount > 0) {
                    Badge(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = (-4).dp, y = 4.dp)
                    ) {
                        Text(
                            text = notificationCount.toString(),
                            fontSize = 10.sp,
                            color = Color.White
                        )
                    }
                }
            }

            IconButton(
                onClick = onMessageClick,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE91E63))
            ) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Mensajes",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
fun FeatureGrid(context: Context) {
    val features = listOf(
        FeatureItem("📚", "CALIFICACIONES", "Consulta y administra tus calificaciones", "calificaciones"),
        FeatureItem("📅", "ASISTENCIAS", "Registra y revisa la asistencia", "asistencias"),
        FeatureItem("📝", "GENERACIÓN DE INFORMES", "Genera informes académicos", "informes"),
        FeatureItem("🕒", "HISTORIAL DE VERSIÓN", "Consulta el historial de cambios", "historial"),
        FeatureItem("📊", "CONSOLIDADO ACADÉMICO", "Visualiza el consolidado académico completo", "consolidado"),
        FeatureItem("👨‍👩‍👧‍👦", "INFORMACIÓN - ACUDIENTE", "Gestiona la información de acudientes", "acudiente")
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        features.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                row.forEach { feature ->
                    FeatureCard(
                        feature = feature,
                        context = context,
                        modifier = Modifier.weight(1f)
                    )
                }
                if (row.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

data class FeatureItem(
    val icon: String,
    val title: String,
    val description: String,
    val route: String
)

@Composable
fun FeatureCard(
    feature: FeatureItem,
    context: Context,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .border(2.dp, Color(0xFF4CAF50), RoundedCornerShape(12.dp))
            .background(Color.White)
            .clickable {
                when (feature.route) {
                    "calificaciones" -> {
                        val intent = Intent(context, GradosActivity::class.java)
                        context.startActivity(intent)
                    }
                    // Agregar más rutas aquí según necesites
                    else -> {
                        // Módulo en desarrollo
                    }
                }
            }
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF1F8E9)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = feature.icon,
                    fontSize = 36.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = feature.description,
                    fontSize = 10.sp,
                    color = Color(0xFF666666),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                when (feature.route) {
                    "calificaciones" -> {
                        val intent = Intent(context, GradosActivity::class.java)
                        context.startActivity(intent)
                    }
                    else -> {
                        // Módulo en desarrollo
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50)
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = feature.title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun DashboardFooter() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1B5E20))
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "© ${java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)} GestionaNotas • Plataforma Educativa • Versión 1.0.0",
            fontSize = 12.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun UserModal(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AccountCircle, "Usuario")
                Spacer(Modifier.width(8.dp))
                Text("Información del Usuario")
            }
        },
        text = {
            Column {
                Text("Nombre: Juan Pérez")
                Text("Email: juan@email.com")
                Text("Teléfono: 123456789")
                Text("Dirección: Calle 123")
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}

@Composable
fun SearchModal(onDismiss: () -> Unit) {
    var searchText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Search, "Buscar")
                Spacer(Modifier.width(8.dp))
                Text("Buscar Usuarios")
            }
        },
        text = {
            Column {
                TextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    placeholder = { Text("Buscar por nombre...") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { /* Buscar */ }) {
                Text("Buscar")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}

@Composable
fun NotificationModal(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Notifications, "Notificaciones")
                Spacer(Modifier.width(8.dp))
                Text("Notificaciones")
            }
        },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                repeat(3) { index ->
                    NotificationItem(
                        title = "Notificación ${index + 1}",
                        message = "Esta es una notificación de ejemplo",
                        date = "28/11/2024"
                    )
                    Spacer(Modifier.height(8.dp))
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}

@Composable
fun NotificationItem(title: String, message: String, date: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(message, fontSize = 12.sp)
            Text(date, fontSize = 10.sp, color = Color.Gray)
        }
    }
}

@Composable
fun MessageModal(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Email, "Mensajes")
                Spacer(Modifier.width(8.dp))
                Text("Mensajes")
            }
        },
        text = {
            Text("Sistema de mensajería en desarrollo...")
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}

@Composable
fun AccessibilityModal(onDismiss: () -> Unit) {
    var fontSize by remember { mutableStateOf(16) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Settings, "Accesibilidad")
                Spacer(Modifier.width(8.dp))
                Text("Opciones de Accesibilidad")
            }
        },
        text = {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(onClick = { fontSize = maxOf(12, fontSize - 2) }) {
                        Text("A-")
                    }
                    Text("Tamaño: ${fontSize}px")
                    Button(onClick = { fontSize = minOf(28, fontSize + 2) }) {
                        Text("A+")
                    }
                }

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = { /* Alto contraste */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Alto Contraste")
                }

                Button(
                    onClick = { /* Modo dislexia */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Modo Dislexia")
                }

                Button(
                    onClick = { /* Modo lectura */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Modo Lectura")
                }

                Button(
                    onClick = { /* Modo daltonismo */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Modo Daltonismo")
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}