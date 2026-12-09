package com.kaloo.frontend.ui

import androidx.compose.runtime.Composable
import kotlinx.browser.document
import org.w3c.dom.CanvasRenderingContext2D
import org.w3c.dom.HTMLCanvasElement
import org.w3c.dom.HTMLInputElement
import org.w3c.dom.Image
import org.w3c.dom.events.Event
import org.w3c.dom.url.URL
import org.w3c.files.FileReader
import kotlin.math.min

@Composable
actual fun rememberImagePicker(onPicked: (String) -> Unit): ImagePickers =
    ImagePickers(
        pickGallery = { openWebImagePicker(captureCamera = false, onPicked = onPicked) },
        takePhoto = { openWebImagePicker(captureCamera = true, onPicked = onPicked) }
    )

@OptIn(kotlin.js.ExperimentalWasmJsInterop::class)
private fun openWebImagePicker(captureCamera: Boolean, onPicked: (String) -> Unit) {
    val input = document.createElement("input") as HTMLInputElement
    input.type = "file"
    input.accept = "image/*"
    input.style.display = "none"
    if (captureCamera) {
        input.setAttribute("capture", "environment")
    } else {
        input.removeAttribute("capture")
    }

    fun cleanup() {
        input.onchange = null
        input.oncancel = null
        input.remove()
    }

    input.onchange = { _: Event ->
        val file = input.files?.item(0)
        if (file == null) {
            cleanup()
        } else {
            val objectUrl = URL.createObjectURL(file)
            val image = Image()

            image.onload = { _: Event ->
                try {
                    val maxSide = 320
                    val width = image.naturalWidth.takeIf { it > 0 } ?: image.width
                    val height = image.naturalHeight.takeIf { it > 0 } ?: image.height
                    val maxDim = maxOf(width, height).takeIf { it > 0 } ?: 1
                    val scale = min(1.0, maxSide.toDouble() / maxDim.toDouble())
                    val outWidth = maxOf(1, (width * scale).toInt())
                    val outHeight = maxOf(1, (height * scale).toInt())

                    val canvas = document.createElement("canvas") as HTMLCanvasElement
                    canvas.width = outWidth
                    canvas.height = outHeight

                    val ctx = canvas.getContext("2d") as? CanvasRenderingContext2D
                    if (ctx != null) {
                        ctx.drawImage(image, 0.0, 0.0, outWidth.toDouble(), outHeight.toDouble())
                        val dataUri = canvas.toDataURL("image/jpeg")
                        val base64 = dataUri.substringAfter(",").substringBefore(";")
                        if (base64.isNotBlank()) onPicked(base64)
                    }
                } finally {
                    image.onload = null
                    image.onerror = null
                    URL.revokeObjectURL(objectUrl)
                    cleanup()
                }
            }

            image.onerror = { _, _, _, _, _ ->
                image.onload = null
                image.onerror = null
                URL.revokeObjectURL(objectUrl)
                cleanup()
                null
            }

            image.src = objectUrl
        }
    }

    input.oncancel = { _: Event -> cleanup() }

    document.body?.appendChild(input)
    input.click()
}
