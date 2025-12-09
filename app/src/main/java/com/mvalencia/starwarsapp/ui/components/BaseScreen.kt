package com.mvalencia.starwarsapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mvalencia.starwarsapp.ui.theme.*

@Composable
fun BaseScreen(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        StarfieldBackground()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(StarBackgroundOverlay)
        )

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(
                    top = ScreenPaddingTop,
                    start = ScreenPaddingHorizontal,
                    end = ScreenPaddingHorizontal,
                    bottom = ScreenPaddingBottom
                ),
            content = content
        )
    }
}
