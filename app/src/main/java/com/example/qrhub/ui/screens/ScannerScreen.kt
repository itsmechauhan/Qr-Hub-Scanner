package com.example.qrhub.ui.screens

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidViewBinding
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.commit
import androidx.lifecycle.lifecycleScope
import com.example.qrhub.R
import com.example.qrhub.databinding.FragmentScannerBinding
import com.example.qrhub.ui.components.ScannerOverlay
import com.example.qrhub.ui.scanner.ScannerFragment
import com.example.qrhub.utils.GalleryScanHelper
import kotlinx.coroutines.launch

@SuppressLint("ContextCastToActivity")
@Composable
fun ScannerScreen(
    onResult: (String) -> Unit
) {
    val context = LocalContext.current as FragmentActivity
    val lifecycleOwner = LocalLifecycleOwner.current
    var lastResult by remember { mutableStateOf<String?>(null) }

    val galleryScanner = remember {
        GalleryScanHelper(context, lifecycleOwner) { result ->
            lastResult = result
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        AndroidViewBinding(
            factory = { inflater, parent, attachToParent ->
                FragmentScannerBinding.inflate(inflater, parent, attachToParent)
            },
            modifier = Modifier.fillMaxSize()
        ) {
            val fragmentManager = context.supportFragmentManager
            val fragmentTag = "scanner_fragment"

            // ✅ Safe fragment commit using LaunchedEffect
            LaunchedEffect(Unit) {
                val existingFragment = fragmentManager.findFragmentByTag(fragmentTag)
                if (existingFragment == null) {
                    val fragment = ScannerFragment().apply {
                        setOnResultListener { result ->
                            lastResult = result
                        }
                    }
                    fragmentManager.commit {
                        replace(R.id.fragment_scanner_root, fragment, fragmentTag)
                    }
                }
            }
        }


    }

        // Overlay animation
        ScannerOverlay(
            modifier = Modifier.fillMaxSize(),
            frameColor = MaterialTheme.colorScheme.primary,
            laserColor = MaterialTheme.colorScheme.secondary
        )

        // Handle scanned result
        lastResult?.let { result ->
            if (result.startsWith("http")) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(result))
                context.startActivity(intent)
            }
            LaunchedEffect(result) {
                onResult(result)
                lastResult = null
            }
        }

        // FAB for gallery scan
        FloatingActionButton(
            onClick = { galleryScanner.pickImageFromGallery() },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp)
        ) {
            Icon(
                imageVector = Icons.Default.PhotoLibrary,
                contentDescription = "Pick from Gallery"
            )
        }
    }
}
