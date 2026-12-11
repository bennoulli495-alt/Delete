package com.primemusic.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// PrimeMusic Dark Color Palette (Spotify-inspired original dark vibe)
val PrimeBackground = Color(0xFF0E1015)
val PrimeSurface = Color(0xFF171A21)
val PrimeSurfaceVariant = Color(0xFF232834)
val PrimePrimary = Color(0xFF1ED760) // Vibrant emerald/mint accent
val PrimeOnPrimary = Color(0xFF061A0E)
val PrimeSecondary = Color(0xFF38BDF8) // Subtle sky/cyan highlight
val PrimeTextPrimary = Color(0xFFF3F4F6)
val PrimeTextSecondary = Color(0xFF9CA3AF)
val PrimeBorder = Color(0xFF2B3140)

private val PrimeDarkColorScheme = darkColorScheme(
    primary = PrimePrimary,
    onPrimary = PrimeOnPrimary,
    secondary = PrimeSecondary,
    background = PrimeBackground,
    onBackground = PrimeTextPrimary,
    surface = PrimeSurface,
    onSurface = PrimeTextPrimary,
    surfaceVariant = PrimeSurfaceVariant,
    onSurfaceVariant = PrimeTextSecondary,
    outline = PrimeBorder
)

@Composable
fun PrimeMusicTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PrimeDarkColorScheme,
        typography = PrimeTypography,
        content = content
    )
}
