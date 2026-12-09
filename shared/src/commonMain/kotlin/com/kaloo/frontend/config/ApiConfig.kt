package com.kaloo.frontend.config

import com.kaloo.frontend.platformApiBaseUrl

/**
 * Configuración central de red.
 * La URL base se resuelve por plataforma en Platform.*.kt.
 * Android usa BuildKonfig.API_BASE_URL (API_BASE_URL env/local.properties/producción).
 */
object ApiConfig {
    val BASE_URL: String = platformApiBaseUrl()
}
