package com.mybudget.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Mint = Color(0xFF2F7D5B)
private val MintContainer = Color(0xFFDDF3E8)
private val SkyContainer = Color(0xFFDCEBFA)
private val PinkContainer = Color(0xFFFFE4EC)
private val LavenderContainer = Color(0xFFEDE4FF)
private val Ink = Color(0xFF2E3B4E)

private val LightColors = lightColorScheme(
    primary = Mint,
    onPrimary = Color.White,
    primaryContainer = MintContainer,
    onPrimaryContainer = Color(0xFF2E7958),
    secondaryContainer = SkyContainer,
    tertiaryContainer = LavenderContainer,
    background = Color(0xFFF6FAFF),
    onBackground = Ink,
    surface = Color(0xFFFFFFFF),
    onSurface = Ink,
    errorContainer = PinkContainer
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8FD6B4),
    onPrimary = Color(0xFF003824),
    primaryContainer = Color(0xFF1E3F35),
    background = Color(0xFF14222B),
    onBackground = Color(0xFFE8F1F7),
    surface = Color(0xFF1B2A35),
    onSurface = Color(0xFFE8F1F7)
)

@Composable
fun MyBudgetTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography(
            bodyMedium = androidx.compose.ui.text.TextStyle(
                fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif
            )
        ),
        content = content
    )
}
