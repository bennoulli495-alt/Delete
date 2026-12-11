package com.primemusic.app.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun AlbumArtwork(
    accentColor: Color,
    isPlaying: Boolean,
    isVinylMode: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 260.dp
) {
    if (isVinylMode) {
        VinylDiscArtwork(
            accentColor = accentColor,
            isPlaying = isPlaying,
            size = size,
            modifier = modifier
        )
    } else {
        SquareCoverArtwork(
            accentColor = accentColor,
            size = size,
            modifier = modifier
        )
    }
}

@Composable
private fun SquareCoverArtwork(
    accentColor: Color,
    size: Dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .shadow(16.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        accentColor.copy(alpha = 0.85f),
                        Color(0xFF1A1F2C)
                    )
                )
            )
            .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Rounded.MusicNote,
            contentDescription = "Album Cover",
            tint = Color.White.copy(alpha = 0.9f),
            modifier = Modifier.size(size * 0.36f)
        )
    }
}

@Composable
private fun VinylDiscArtwork(
    accentColor: Color,
    isPlaying: Boolean,
    size: Dp,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "vinyl_spin")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "disc_angle"
    )

    val appliedRotation = if (isPlaying) rotation else 0f

    Box(
        modifier = modifier
            .size(size)
            .rotate(appliedRotation)
            .shadow(18.dp, CircleShape)
            .clip(CircleShape)
            .background(Color(0xFF101216)),
        contentAlignment = Alignment.Center
    ) {
        // Vinyl grooves
        Canvas(modifier = Modifier.fillMaxSize()) {
            val maxRadius = this.size.minDimension / 2f
            for (i in 1..6) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.06f),
                    radius = maxRadius * (0.45f + i * 0.08f),
                    style = Stroke(width = 1.5f)
                )
            }
        }

        // Center record label
        Box(
            modifier = Modifier
                .size(size * 0.38f)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(accentColor, accentColor.copy(alpha = 0.7f))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            // Spindle hole
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF0E1015))
            )
        }
    }
}
