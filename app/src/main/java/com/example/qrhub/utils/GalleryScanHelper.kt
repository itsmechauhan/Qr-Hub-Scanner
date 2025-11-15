package com.example.qrhub.utils

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner

class GalleryScanHelper(
    private val context: Context,
    private val lifecycleOwner: LifecycleOwner,
    private val onResult: (String) -> Unit
) {
    private var pickImageLauncher: ActivityResultLauncher<String>? = null

    fun registerPicker(activity: Activity) {
        if (activity is ComponentActivity) {
            pickImageLauncher = activity.registerForActivityResult(
                ActivityResultContracts.GetContent()
            ) { uri: Uri? ->
                uri?.let { onResult(it.toString()) }
            }
        }
    }

    fun pickImageFromGallery() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.READ_MEDIA_IMAGES)
            == PackageManager.PERMISSION_GRANTED
        ) {
            pickImageLauncher?.launch("image/*")
        } else {
            Toast.makeText(context, "Permission required to access gallery", Toast.LENGTH_SHORT).show()
        }
    }

}
