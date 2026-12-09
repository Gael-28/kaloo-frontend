package com.kaloo.frontend

import com.kaloo.frontend.config.BuildKonfig
import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()

actual fun platformApiBaseUrl(): String = BuildKonfig.API_BASE_URL