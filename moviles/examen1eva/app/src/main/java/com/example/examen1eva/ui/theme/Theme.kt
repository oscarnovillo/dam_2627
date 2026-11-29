package com.example.examen1eva.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme

private val BibliotecaColorScheme = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = OnPrimary,
    primaryContainer = PurpleContainer,
    onPrimaryContainer = PurpleDark,

    secondary = PurpleSecondary,
    onSecondary = OnPrimary,

    background = Background,
    onBackground = OnBackground,

    surface = Surface,
    onSurface = OnSurface,
    surfaceVariant = SurfaceVariant,

    outline = Outline,
    error = Error
)

@Composable
fun BibliotecaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BibliotecaColorScheme,
        typography = Typography,
        content = content
    )
}
