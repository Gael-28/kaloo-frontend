package com.kaloo.frontend.ui

import androidx.compose.runtime.Composable
import java.awt.image.BufferedImage
import java.io.ByteArrayOutputStream
import java.util.Base64
import javax.imageio.ImageIO
import javax.swing.JFileChooser
import javax.swing.filechooser.FileNameExtensionFilter
import kotlin.math.max
import kotlin.math.roundToInt

@Composable
actual fun rememberImagePicker(onPicked: (String) -> Unit): ImagePickers =
    ImagePickers(
        pickGallery = { openImageFile(onPicked) },
        // Desktop no tiene camara built-in; se permite elegir una foto para no dejar no-op.
        takePhoto = { openImageFile(onPicked) }
    )

private fun openImageFile(onPicked: (String) -> Unit) {
    val chooser = JFileChooser().apply {
        dialogTitle = "Seleccionar imagen"
        fileFilter = FileNameExtensionFilter("Imagenes", "jpg", "jpeg", "png", "gif", "bmp", "webp")
        isAcceptAllFileFilterUsed = false
    }

    if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) return
    val file = chooser.selectedFile ?: return
    runCatching {
        val image = ImageIO.read(file) ?: return
        val base64 = imageToBase64Jpeg(image, maxSide = 320)
        if (base64.isNotBlank()) onPicked(base64)
    }
}

private fun imageToBase64Jpeg(src: BufferedImage, maxSide: Int): String {
    val scaled = scaleImage(src, maxSide)
    val rgb = BufferedImage(scaled.width, scaled.height, BufferedImage.TYPE_INT_RGB).apply {
        val g = createGraphics()
        g.drawImage(scaled, 0, 0, null)
        g.dispose()
    }

    val out = ByteArrayOutputStream()
    ImageIO.write(rgb, "jpeg", out)
    return Base64.getEncoder().encodeToString(out.toByteArray())
}

private fun scaleImage(src: BufferedImage, maxSide: Int): BufferedImage {
    val maxDim = max(src.width, src.height)
    if (maxDim <= maxSide) return src
    val scale = maxSide.toDouble() / maxDim.toDouble()
    val width = max(1, (src.width * scale).roundToInt())
    val height = max(1, (src.height * scale).roundToInt())
    val scaled = BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB)
    val g = scaled.createGraphics()
    g.drawImage(src, 0, 0, width, height, null)
    g.dispose()
    return scaled
}
