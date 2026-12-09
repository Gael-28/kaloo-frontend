package com.kaloo.frontend.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaloo.frontend.data.ClientApi
import com.kaloo.frontend.utils.PixelatedPlaceholder
import kotlinx.coroutines.launch

@Composable
fun CoachScreen(username: String, onLogout: () -> Unit) {
    val scope = rememberCoroutineScope()
    val api = remember { ClientApi() }
    var message by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var isSending by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PixelatedPlaceholder()
        Spacer(modifier = Modifier.height(16.dp))
        Text("Panel de Entrenador", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Bienvenido, $username!", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Modulo de asignacion de rutinas y seguimiento de atletas.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("Mensaje al atleta") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                scope.launch {
                    if (message.isBlank()) {
                        status = "Escribe un mensaje."
                        return@launch
                    }
                    isSending = true
                    status = ""
                    runCatching {
                        api.sendCoachMessage(
                            username = username,
                            coachName = username,
                            message = message.trim()
                        )
                    }.onSuccess { response ->
                        status = if (response.success) {
                            message = ""
                            response.message.ifBlank { "Mensaje enviado al backend." }
                        } else {
                            response.message.ifBlank { "No se pudo enviar el mensaje." }
                        }
                    }.onFailure { error ->
                        status = "Error de conexion: ${error.message ?: "backend no disponible"}"
                    }
                    isSending = false
                }
            },
            enabled = !isSending && message.isNotBlank()
        ) {
            Text(if (isSending) "Enviando..." else "Enviar al backend")
        }

        if (status.isNotBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(status, style = MaterialTheme.typography.bodyMedium)
        }

        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onLogout) {
            Text("Cerrar sesion")
        }
    }
}
