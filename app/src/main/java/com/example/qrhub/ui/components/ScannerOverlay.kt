package com.example.qrhub.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun ScannerOverlay(
    modifier: Modifier = Modifier,
    frameColor: Color = MaterialTheme.colorScheme.primary,
    laserColor: Color = Color.Red
) {
    Box(modifier = modifier.fillMaxSize()) {
        val infiniteTransition = rememberInfiniteTransition(label = "laserAnim")
        val laserAnim by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1800, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "laser"
        )

        Canvas(modifier = Modifier.fillMaxSize().padding(48.dp)) {
            val width = size.width
            val height = size.height
            val frameSize = Size(width * 0.8f, height * 0.5f)
            val left = (width - frameSize.width) / 2
            val top = (height - frameSize.height) / 2
            val cornerRadius = 24.dp.toPx()

            // Draw frame
            drawRoundRect(
                color = frameColor,
                topLeft = Offset(left, top),
                size = frameSize,
                style = Stroke(
                    width = 6f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 20f))
                ),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(cornerRadius)
            )

            // Laser line
            val laserY = top + frameSize.height * laserAnim
            drawLine(
                color = laserColor.copy(alpha = 0.9f),
                start = Offset(left, laserY),
                end = Offset(left + frameSize.width, laserY),
                strokeWidth = 5f
            )
        }
    }
}
