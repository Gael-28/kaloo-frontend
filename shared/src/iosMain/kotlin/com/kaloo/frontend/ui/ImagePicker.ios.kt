package com.kaloo.frontend.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSData
import platform.UIKit.UIApplication
import platform.UIKit.UIImage
import platform.UIKit.UIImageJPEGRepresentation
import platform.UIKit.UIImagePickerController
import platform.UIKit.UIImagePickerControllerDelegateProtocol
import platform.UIKit.UIImagePickerControllerOriginalImage
import platform.UIKit.UIImagePickerControllerSourceType
import platform.UIKit.UINavigationControllerDelegateProtocol
import platform.darwin.NSObject

@Composable
actual fun rememberImagePicker(onPicked: (String) -> Unit): ImagePickers {
    val state = remember { IosImagePickerState() }

    return remember(state, onPicked) {
        ImagePickers(
            pickGallery = { state.open(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary, onPicked) },
            takePhoto = { state.open(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypeCamera, onPicked) }
        )
    }
}

private class IosImagePickerState {
    var activeDelegate: IosImagePickerDelegate? = null

    @OptIn(ExperimentalForeignApi::class)
    fun open(sourceType: UIImagePickerControllerSourceType, onPicked: (String) -> Unit) {
        if (!UIImagePickerController.isSourceTypeAvailable(sourceType)) return

        val rootViewController = UIApplication.sharedApplication.keyWindow?.rootViewController ?: return
        val picker = UIImagePickerController()
        picker.sourceType = sourceType
        picker.allowsEditing = false

        val delegate = IosImagePickerDelegate(
            onPicked = onPicked,
            onFinished = {
                activeDelegate = null
                picker.dismissViewControllerAnimated(true, completion = null)
            }
        )

        activeDelegate = delegate
        picker.delegate = delegate
        rootViewController.presentViewController(picker, animated = true, completion = null)
    }
}

@OptIn(ExperimentalForeignApi::class)
private class IosImagePickerDelegate(
    private val onPicked: (String) -> Unit,
    private val onFinished: () -> Unit
) : NSObject(), UIImagePickerControllerDelegateProtocol, UINavigationControllerDelegateProtocol {

    // UIImagePickerControllerDelegate:
    // imagePickerController:didFinishPickingMediaWithInfo:
    fun imagePickerController(
        picker: UIImagePickerController,
        didFinishPickingMediaWithInfo: Map<Any?, *>
    ) {
        val image = didFinishPickingMediaWithInfo[UIImagePickerControllerOriginalImage] as? UIImage
        imageToBase64Jpeg(image)?.let(onPicked)
        onFinished()
    }

    fun imagePickerControllerDidFinishPickingMediaWithInfo(
        picker: UIImagePickerController,
        info: Map<Any?, *>
    ) {
        val image = info[UIImagePickerControllerOriginalImage] as? UIImage
        imageToBase64Jpeg(image)?.let(onPicked)
        onFinished()
    }

    fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        onFinished()
    }

    private fun imageToBase64Jpeg(image: UIImage?): String? {
        if (image == null) return null
        val data: NSData? = UIImageJPEGRepresentation(image, 0.7)
        val base64 = data?.base64EncodedStringWithOptions(0u) ?: return null
        return base64.takeIf { it.isNotBlank() }
    }
}
