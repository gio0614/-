package com.example.placesapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = Terracotta,
    onPrimary = CardWhite,
    background = BgLight,
    surface = CardWhite,
    onBackground = TextDark,
    onSurface = TextDark
)

@Composable
fun PlacesAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // დიზაინი ღიაა — ვიყენებთ light სქემას მუდმივად, დიზაინის დასაცავად.
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        content = content
    )
}
