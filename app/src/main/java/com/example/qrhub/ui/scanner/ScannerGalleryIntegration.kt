package com.example.qrhub.ui.scanner

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.LifecycleOwner
import com.example.qrhub.utils.GalleryScanHelper

@Composable
fun rememberGalleryScanner(
    lifecycleOwner: LifecycleOwner,
    onResult: (String) -> Unit
): GalleryScanHelper {
    val context = LocalContext.current

    return remember {
        GalleryScanHelper(context, lifecycleOwner, onResult)
    }
}
