package com.example.c39b_soniya.utils

import android.net.Uri
import android.util.Log
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.ActivityResultRegistryOwner
import androidx.activity.result.contract.ActivityResultContracts

class ImageUtils(private val registryOwner: ActivityResultRegistryOwner) {
    private lateinit var galleryLauncher: ActivityResultLauncher<String>
    private var onImageSelectedCallback: ((Uri?) -> Unit)? = null

    fun registerLaunchers(onImageSelected: (Uri?) -> Unit) {
        onImageSelectedCallback = onImageSelected

        galleryLauncher = registryOwner.activityResultRegistry.register(
            "galleryLauncher",
            ActivityResultContracts.GetContent(),
        ) { uri: Uri? ->
            if (uri != null) {
                onImageSelectedCallback?.invoke(uri)
            } else {
                Log.e("ImageUtils", "Image selection cancelled or failed")
            }
        }
    }

    fun launchImagePicker() {
        galleryLauncher.launch("image/*")
    }
}