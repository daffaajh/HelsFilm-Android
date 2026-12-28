package com.anyfilm.app.data.backend

import android.os.Build

actual fun defaultDeviceName(): String {
    val model = Build.MODEL?.trim().orEmpty()
    return model.ifEmpty { "Android" }
}

/** Dedicated mobile app always registers as `android`. */
actual fun devicePlatform(): String = "android"

actual fun deviceSupportsTv(): Boolean = false
