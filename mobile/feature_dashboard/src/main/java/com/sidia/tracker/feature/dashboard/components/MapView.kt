package com.sidia.tracker.feature.dashboard.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MapView(modifier: Modifier = Modifier) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {
        drawRect(color = Color(0xFFE9EFF2), size = size)
        repeat(5) { index ->
            val x = size.width * (index + 1) / 6
            drawLine(
                color = Color.White,
                start = Offset(x, 0f),
                end = Offset(x, size.height),
                strokeWidth = 2f
            )
        }
        repeat(4) { index ->
            val y = size.height * (index + 1) / 5
            drawLine(
                color = Color.White,
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 2f
            )
        }
        drawOval(
            color = secondary.copy(alpha = 0.25f),
            topLeft = Offset(size.width * 0.24f, size.height * 0.25f),
            size = Size(size.width * 0.42f, size.height * 0.42f)
        )
        drawCircle(
            color = primary,
            radius = 12.dp.toPx(),
            center = Offset(size.width * 0.48f, size.height * 0.48f)
        )
    }
}
