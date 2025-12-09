package com.mvalencia.starwarsapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme

@Composable
fun StarWarsAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = StarColorScheme,
        typography = StarTypography,
        content = content
    )
}
