package com.joncasagrande.brincadeirasgostosas

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
internal fun OverlayTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            background = Color.Black,
            onBackground = Color.White
        ),
        typography = labelTypography,
        content = content
    )
}

@Composable
internal fun DigitsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            background = Color.Black,
            onBackground = Color.White
        ),
        typography = digitsTypography,
        content = content
    )
}


@Composable
internal fun PurpleTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            background = Color.Cyan,
            onBackground = Color.White
        ),
        typography = labelTypography,
        content = content
    )
}