package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.example.model.FontScaleOption

private val StandardLightColors = lightColorScheme(
    primary = PetrolNavy,
    onPrimary = Color.White,
    primaryContainer = PetrolTint,
    onPrimaryContainer = OnPetrolTint,
    secondary = SageGreen,
    onSecondary = Color.White,
    secondaryContainer = SageTint,
    onSecondaryContainer = OnSageTint,
    tertiary = WarmOchre,
    onTertiary = Color.White,
    tertiaryContainer = WarmOchreTint,
    onTertiaryContainer = OnWarmOchreTint,
    background = WarmOffWhite,
    onBackground = InkSlate,
    surface = CardSurface,
    onSurface = InkSlate,
    surfaceVariant = SoftMistSurface,
    onSurfaceVariant = MutedSlate,
    outline = SoftBorder,
    error = RiskAlert,
    onError = Color.White,
    errorContainer = RiskAlertBg,
    onErrorContainer = RiskAlert
)

private val HighContrastColors = darkColorScheme(
    primary = HcYellow,
    onPrimary = HcBlack,
    primaryContainer = HcSurfaceVariant,
    onPrimaryContainer = HcYellow,
    secondary = HcCyan,
    onSecondary = HcBlack,
    secondaryContainer = HcSurfaceVariant,
    onSecondaryContainer = HcCyan,
    tertiary = HcYellow,
    onTertiary = HcBlack,
    tertiaryContainer = HcSurfaceVariant,
    onTertiaryContainer = HcYellow,
    background = HcBlack,
    onBackground = HcWhite,
    surface = HcSurface,
    onSurface = HcWhite,
    surfaceVariant = HcSurfaceVariant,
    onSurfaceVariant = HcWhite,
    outline = HcYellow,
    error = HcRiskText,
    onError = HcBlack,
    errorContainer = HcRiskBg,
    onErrorContainer = HcRiskText
)

@Immutable
data class SemanticColors(
    val safeContainer: Color,
    val onSafeContainer: Color,
    val riskContainer: Color,
    val onRiskContainer: Color,
    val highContrast: Boolean,
    val reduceAnimations: Boolean,
    val fontScale: FontScaleOption
)

val LocalSemanticColors = staticCompositionLocalOf {
    SemanticColors(
        safeContainer = SafeSuccessBg,
        onSafeContainer = SafeSuccess,
        riskContainer = RiskAlertBg,
        onRiskContainer = RiskAlert,
        highContrast = false,
        reduceAnimations = false,
        fontScale = FontScaleOption.NORMAL
    )
}

@Composable
fun ConectaSeguroTheme(
    fontScale: FontScaleOption = FontScaleOption.NORMAL,
    highContrast: Boolean = false,
    reduceAnimations: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (highContrast) HighContrastColors else StandardLightColors
    val typography = buildScaledTypography(fontScale.multiplier)
    val semantic = if (highContrast) {
        SemanticColors(
            safeContainer = HcSafeBg,
            onSafeContainer = HcSafeText,
            riskContainer = HcRiskBg,
            onRiskContainer = HcRiskText,
            highContrast = true,
            reduceAnimations = reduceAnimations,
            fontScale = fontScale
        )
    } else {
        SemanticColors(
            safeContainer = SafeSuccessBg,
            onSafeContainer = SafeSuccess,
            riskContainer = RiskAlertBg,
            onRiskContainer = RiskAlert,
            highContrast = false,
            reduceAnimations = reduceAnimations,
            fontScale = fontScale
        )
    }

    CompositionLocalProvider(LocalSemanticColors provides semantic) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            content = content
        )
    }
}
