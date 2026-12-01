package com.kaloo.frontend

import android.os.Build
import com.kaloo.frontend.config.BuildKonfig

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()

actual fun platformApiBaseUrl(): String = BuildKonfig.API_BASE_URL