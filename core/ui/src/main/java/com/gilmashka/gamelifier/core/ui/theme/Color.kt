package com.gilmashka.gamelifier.core.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

//LP
private val CopperLight = Color(0xFFB85A24)
private val OnCopperLight = Color(0xFFFFFFFF)
private val CopperContainerLight = Color(0xFFFFDCC7)
private val OnCopperContainerLight = Color(0xFF381904)

private val StoneSecondaryLight = Color(0xFF4E565E)
private val OnStoneSecondaryLight = Color(0xFFFFFFFF)
private val StoneSecondaryContainerLight = Color(0xFFE2E4E6)
private val OnStoneSecondaryContainerLight = Color(0xFF1F2429)

private val TuffBackgroundLight = Color(0xFFF3F2EE)
private val TuffSurfaceContainerLight = Color(0xFFE8E6E0)
private val TuffSurfaceContainerHighLight = Color(0xFFDDDAD2)
private val OnTuffLight = Color(0xFF18191A)
private val OnTuffVariantLight = Color(0xFF52555A)
private val OutlineLight = Color(0xFF7A7D82)
private val OutlineVariantLight = Color(0xFFC6C4BC)

private val ErrorLight = Color(0xFFBA1A1A)
private val OnErrorLight = Color(0xFFFFFFFF)
private val ErrorContainerLight = Color(0xFFFFDAD6)
private val OnErrorContainerLight = Color(0xFF410002)

//DP
private val CobaltDark = Color(0xFF5E97FF)
private val OnCobaltDark = Color(0xFF071A3D)
private val CobaltContainerDark = Color(0xFF18386E)
private val OnCobaltContainerDark = Color(0xFFD6E3FF)

private val MetalSecondaryDark = Color(0xFF8FA1B5)
private val OnMetalSecondaryDark = Color(0xFF121D29)
private val MetalSecondaryContainerDark = Color(0xFF262D36)
private val OnMetalSecondaryContainerDark = Color(0xFFD3DFEC)

private val DarkMetalBackground = Color(0xFF111315)
private val DarkMetalSurfaceContainer = Color(0xFF1A1D21)
private val DarkMetalSurfaceContainerHigh = Color(0xFF24282E)
private val OnDarkMetal = Color(0xFFE4E6EB)
private val OnDarkMetalVariant = Color(0xFF9AA0A8)
private val OutlineDark = Color(0xFF6B727D)
private val OutlineVariantDark = Color(0xFF323740)

private val ErrorDark = Color(0xFFFFB4AB)
private val OnErrorDark = Color(0xFF690005)
private val ErrorContainerDark = Color(0xFF93000A)
private val OnErrorContainerDark = Color(0xFFFFDAD6)

internal val LightColorScheme = lightColorScheme(
    primary = CopperLight,
    onPrimary = OnCopperLight,
    primaryContainer = CopperContainerLight,
    onPrimaryContainer = OnCopperContainerLight,
    secondary = StoneSecondaryLight,
    onSecondary = OnStoneSecondaryLight,
    secondaryContainer = StoneSecondaryContainerLight,
    onSecondaryContainer = OnStoneSecondaryContainerLight,
    background = TuffBackgroundLight,
    onBackground = OnTuffLight,
    surface = TuffBackgroundLight,
    onSurface = OnTuffLight,
    surfaceVariant = TuffSurfaceContainerLight,
    onSurfaceVariant = OnTuffVariantLight,
    surfaceContainerLow = TuffBackgroundLight,
    surfaceContainer = TuffSurfaceContainerLight,
    surfaceContainerHigh = TuffSurfaceContainerHighLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    error = ErrorLight,
    onError = OnErrorLight,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight,
)

internal val DarkColorScheme = darkColorScheme(
    primary = CobaltDark,
    onPrimary = OnCobaltDark,
    primaryContainer = CobaltContainerDark,
    onPrimaryContainer = OnCobaltContainerDark,
    secondary = MetalSecondaryDark,
    onSecondary = OnMetalSecondaryDark,
    secondaryContainer = MetalSecondaryContainerDark,
    onSecondaryContainer = OnMetalSecondaryContainerDark,
    background = DarkMetalBackground,
    onBackground = OnDarkMetal,
    surface = DarkMetalBackground,
    onSurface = OnDarkMetal,
    surfaceVariant = DarkMetalSurfaceContainer,
    onSurfaceVariant = OnDarkMetalVariant,
    surfaceContainerLow = DarkMetalBackground,
    surfaceContainer = DarkMetalSurfaceContainer,
    surfaceContainerHigh = DarkMetalSurfaceContainerHigh,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    error = ErrorDark,
    onError = OnErrorDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark,
)