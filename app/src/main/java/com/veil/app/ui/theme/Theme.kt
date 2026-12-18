package com.veil.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val WhatsAppGreen = Color(0xFF25D366)
private val WhatsAppDarkGreen = Color(0xFF128C7E)
private val DarkBg = Color(0xFF0B141A)
private val DarkSurface = Color(0xFF1F2C34)
private val TextPrimary = Color(0xFFE9EDEF)
private val TextSecondary = Color(0xFF8696A0)

private val DarkColors = darkColorScheme(
    primary = WhatsAppGreen,
    onPrimary = Color.White,
    secondary = WhatsAppDarkGreen,
    background = DarkBg,
    surface = DarkSurface,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFF1F2C34),
    onSurfaceVariant = TextSecondary
)

private val LightColors = lightColorScheme(
    primary = WhatsAppDarkGreen,
    onPrimary = Color.White,
    secondary = WhatsAppGreen,
    background = Color(0xFFF0F2F5),
    surface = Color.White,
    onBackground = Color(0xFF111B21),
    onSurface = Color(0xFF111B21)
)

@Composable
fun VeilTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}

object VeilColors {
    val BubbleMine = Color(0xFF005C4B)
    val BubbleOther = Color(0xFF1F2C34)
    val TickBlue = Color(0xFF53BDEB)
    val TickGrey = Color(0xFF8696A0)
}
