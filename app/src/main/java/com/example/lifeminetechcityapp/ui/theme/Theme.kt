package com.example.lifeminetechcityapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = DarkColor.brandColor,
    secondary = DarkColor.TextColor,
    tertiary = DarkColor.HintTextColor,
    background = DarkColor.PrimaryBackGround,
    surface = DarkColor.brandColor,
    surfaceTint = DarkColor.FadedBackground,
    onPrimary = DarkColor.TitleTextColor,
    onSecondary = DarkColor.ButtonTextColor
)

private val LightColorScheme = lightColorScheme(
    primary = LightColor.brandColor,
    secondary = LightColor.TextColor,
    tertiary = LightColor.HintTextColor,
    background = LightColor.PrimaryBackGround,
    surface = LightColor.brandColor,
    surfaceTint = LightColor.FadedBackground,
    onPrimary = LightColor.TitleTextColor,
    onSecondary = LightColor.ButtonTextColor
)

@Composable
fun LifemineTechCityAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}