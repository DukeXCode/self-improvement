package dev.duekx.self_improvement

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun XPProgressBar(
    progress: Float,
    modifier: Modifier = Modifier.Companion
) {
    Canvas(
        modifier = modifier
            .clip(RoundedCornerShape(5.dp))
    ) {
        // Background
        drawRoundRect(
            color = Color(0xFFE0E0E0),
            size = size
        )

        // Progress
        drawRoundRect(
            color = Color(0xFF6C63FF),
            size = Size(size.width * progress, size.height),
            topLeft = Offset(0f, 0f)
        )
    }
}