package com.gilmashka.gamelifier.core.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class ExtendedColors(
    val ratingHigh: Color,
    val onRatingHigh: Color,
    val ratingMedium: Color,
    val onRatingMedium: Color,
    val ratingLow: Color,
    val onRatingLow: Color,
)

internal val LightExtendedColors = ExtendedColors(
    ratingHigh = Color(0xFF247A4B),
    onRatingHigh = Color(0xFFFFFFFF),
    ratingMedium = Color(0xFFC27803),
    onRatingMedium = Color(0xFFFFFFFF),
    ratingLow = Color(0xFFBA1A1A),
    onRatingLow = Color(0xFFFFFFFF),
)

internal val DarkExtendedColors = ExtendedColors(
    ratingHigh = Color(0xFF56C98A),
    onRatingHigh = Color(0xFF062916),
    ratingMedium = Color(0xFFF5B041),
    onRatingMedium = Color(0xFF2E1B00),
    ratingLow = Color(0xFFFF897D),
    onRatingLow = Color(0xFF410002),
)

internal val LocalExtendedColors = staticCompositionLocalOf {
    LightExtendedColors
}