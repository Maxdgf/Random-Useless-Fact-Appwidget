package com.maxdgf.randomuselessfact.appwidget.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.glance.material3.ColorProviders

object RandomFactWidgetTheme {
    /** Light and Dark theme colors. */
    val colors = ColorProviders(
        light = lightColorScheme(
            primary = primaryLight,
            onPrimary = onPrimaryLight,
            surface = surfaceLight,
            surfaceVariant = surfaceVariantLight,
            onSurface = onSurfaceLight
        ),
        dark = darkColorScheme(
            primary = primaryDark,
            onPrimary = onPrimaryDark,
            surface = surfaceDark,
            surfaceVariant = surfaceVariantDark,
            onSurface = onSurfaceDark
        )
    )
}