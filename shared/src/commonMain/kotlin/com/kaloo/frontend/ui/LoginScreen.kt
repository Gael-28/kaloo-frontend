package com.kaloo.frontend.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
<<<<<<< HEAD
import com.kaloo.frontend.data.AuthApi
import com.kaloo.frontend.model.LoginRequest
=======
import com.kaloo.frontend.AuthApi
import com.kaloo.frontend.LoginRequest
>>>>>>> origin/main
import com.kaloo.frontend.utils.PixelatedPlaceholder
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(onLoginSuccess: (String, String?) -> Unit) {

    val api = remember { AuthApi() }
    val scope = rememberCoroutineScope()

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    Column(
<<<<<<< HEAD
        modifier = Modifier.fillMaxSize().padding(24.dp),
=======
        modifier = Modifier.fillMaxSize().imePadding().padding(24.dp),
>>>>>>> origin/main
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PixelatedPlaceholder()
        Spacer(modifier = Modifier.height(16.dp))
        Text("ProyectoGym - Dana", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = username,
<<<<<<< HEAD
            onValueChange = { username = it },
=======
            onValueChange = { username = it; errorMessage = "" },
>>>>>>> origin/main
            label = { Text("Usuario") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
<<<<<<< HEAD
            onValueChange = { password = it },
=======
            onValueChange = { password = it; errorMessage = "" },
>>>>>>> origin/main
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (errorMessage.isNotEmpty()) {
            Text(errorMessage, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(12.dp))
        }

        Button(
            onClick = {
                scope.launch {
<<<<<<< HEAD
=======
                    if (isLoading) return@launch
>>>>>>> origin/main
                    isLoading = true
                    errorMessage = ""
                    try {
                        val response = api.login(LoginRequest(username.trim(), password))
                        if (response.success && response.username != null) {
                            onLoginSuccess(response.username, response.role)
                        } else {
                            errorMessage = response.message ?: "Credenciales inválidas"
                        }
                    } finally {
                        isLoading = false
                    }
                }
            },
<<<<<<< HEAD
            enabled = !isLoading,
=======
            enabled = !isLoading && username.isNotBlank() && password.isNotEmpty(),
>>>>>>> origin/main
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isLoading) "Verificando..." else "Iniciar sesión")
        }
    }
}
