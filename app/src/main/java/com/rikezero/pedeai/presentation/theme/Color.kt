package com.rikezero.pedeai.presentation.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val InkLight = Color(0xFF0B4F4A)
val OnInkLight = Color(0xFFFFFFFF)
val AmberLight = Color(0xFFF2A93B)
val OnAmberLight = Color(0xFF241505)
val ClayLight = Color(0xFFB75B3E)
val OnClayLight = Color(0xFFFFFFFF)
val SignalLight = Color(0xFFC4432B)
val OnSignalLight = Color(0xFFFFFFFF)
val BackgroundLight = Color(0xFFF5F7F6)
val SurfaceLight = Color(0xFFFFFFFF)
val SurfaceAltLight = Color(0xFFEAF0EE)
val OnSurfaceLight = Color(0xFF10201E)
val OnSurfaceMutedLight = Color(0xFF4B615C)
val OutlineLight = Color(0xFFD7E1DE)

val InkDark = Color(0xFF6FCFC2)
val OnInkDark = Color(0xFF062622)
val AmberDark = Color(0xFFF2A93B)
val OnAmberDark = Color(0xFF241505)
val ClayDark = Color(0xFFE08B6C)
val OnClayDark = Color(0xFF2A0F06)
val SignalDark = Color(0xFFFF6B52)
val OnSignalDark = Color(0xFF2A0500)
val BackgroundDark = Color(0xFF10201E)
val SurfaceDark = Color(0xFF16302C)
val SurfaceAltDark = Color(0xFF1C3A34)
val OnSurfaceDark = Color(0xFFF2F6F5)
val OnSurfaceMutedDark = Color(0xFF9DB5B0)
val OutlineDark = Color(0xFF2A4A44)

val PedeAiLightColorScheme = lightColorScheme(
    primary = InkLight,
    onPrimary = OnInkLight,
    secondary = ClayLight,
    onSecondary = OnClayLight,
    tertiary = AmberLight,
    onTertiary = OnAmberLight,
    error = SignalLight,
    onError = OnSignalLight,
    background = BackgroundLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceAltLight,
    onSurfaceVariant = OnSurfaceMutedLight,
    outline = OutlineLight
)

val PedeAiDarkColorScheme = darkColorScheme(
    primary = InkDark,
    onPrimary = OnInkDark,
    secondary = ClayDark,
    onSecondary = OnClayDark,
    tertiary = AmberDark,
    onTertiary = OnAmberDark,
    error = SignalDark,
    onError = OnSignalDark,
    background = BackgroundDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceAltDark,
    onSurfaceVariant = OnSurfaceMutedDark,
    outline = OutlineDark
)
