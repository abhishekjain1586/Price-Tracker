package com.mbg.pricetracker.ui.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color


val LocalAppColors = staticCompositionLocalOf<AppColorScheme> {
    error("No color theme provided")
}

data class AppColorScheme(
    val primary: Color,
    val onPrimary: Color,
    /*val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,*/
    val surface: Color,
    val onSurface: Color,
    //val error: Color
)

val lightSystemColorScheme = AppColorScheme(
    primary = Color(0xFF0000FF),
    onPrimary = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF000000)
)

val darkSystemColorScheme = AppColorScheme(
    primary = Color(0xFF0000FF),
    onPrimary = Color(0xFFFFFFFF),
    surface = Color(0xFF000000),
    onSurface = Color(0xFFFFFFFF)
)

/*
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)*/
