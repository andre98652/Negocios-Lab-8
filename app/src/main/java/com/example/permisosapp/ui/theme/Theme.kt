// ui/theme/Theme.kt
package com.example.permisosapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = BluePrimary,
    onPrimary = Color.White,
    secondary = BlueDark,
    background = GrayBackground,
    surface = CardBackground,
    onSurface = Color(0xFF333333)
)

@Composable
fun PermisosAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // solo usamos light colors para que se parezca al mockup
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}
