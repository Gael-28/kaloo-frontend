package com.kaloo.frontend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.kaloo.frontend.ui.App

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
<<<<<<< HEAD
            App()
=======
            // App() recibe onBiometricAction(action, username, role, onSuccess, onError):
            // al autenticarse la huella, devolvemos el usuario/rol que ya traía la acción.
            App(onBiometricAction = { _, username, role, onSuccess, onError ->
                mostrarLectorBiometrico(
                    onSuccess = { onSuccess(username, role) },
                    onError = { mensaje -> onError(mensaje) }
                )
            })
>>>>>>> origin/main
        }
    }
}

<<<<<<< HEAD
@Preview
@Composable
fun AppAndroidPreview() {
    App()
=======
    // Agregamos los parámetros onSuccess y onError
    private fun mostrarLectorBiometrico(onSuccess: () -> Unit, onError: (String) -> Unit) {
        val executor: Executor = ContextCompat.getMainExecutor(this)

        val biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    Toast.makeText(applicationContext, "Error: $errString", Toast.LENGTH_SHORT).show()
                    onError("Error de autenticación: $errString")
                }

                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    Toast.makeText(applicationContext, "¡Huella aceptada!", Toast.LENGTH_SHORT).show()

                    // ¡AQUÍ ESTÁ LA MAGIA! Le avisamos a Compose que cambie de pantalla
                    onSuccess()
                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    Toast.makeText(applicationContext, "Huella no reconocida", Toast.LENGTH_SHORT).show()
                }
            })

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Iniciar sesión en Kaloo")
            .setSubtitle("Toca el sensor de huella")
            .setNegativeButtonText("Cancelar")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }
>>>>>>> origin/main
}