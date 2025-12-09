package com.mvalencia.starwarsapp.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

val StarColorScheme: ColorScheme = darkColorScheme(

    primary = StarPrimary,
    onPrimary = Color.Black,

    secondary = StarSecondary,
    onSecondary = Color.Black,

    tertiary = StarAccent,
    onTertiary = Color.Black,

    background = Color.Black,
    onBackground = Color.White,

    surface = Color(0xFF121212),
    onSurface = Color.White,

    surfaceVariant = Color(0xFF1E1E1E),
    onSurfaceVariant = Color(0xFFD0D0D0),

    error = Color(0xFFFF6B6B),
    onError = Color.Black

)
