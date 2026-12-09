package com.kaloo.frontend

import com.kaloo.frontend.config.BuildKonfig

class JVMPlatform: Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()

actual fun platformApiBaseUrl(): String = BuildKonfig.API_BASE_URL