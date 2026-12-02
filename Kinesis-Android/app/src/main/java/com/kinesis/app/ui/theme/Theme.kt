package com.kinesis.app.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val BrandCream = Color(0xFFFFF8ED)
val BrandWarmOrange = Color(0xFFE18D3B)
val BrandIntenseOrange = Color(0xFFD7762E)
val BrandPetrolBlue = Color(0xFF113B50)
val BrandTeal = Color(0xFF1E6168)
val BrandTerracotta = Color(0xFF8E382B)
val BrandTypographyBlue = Color(0xFF00305F)

@Immutable
data class KinesisColors(
    val isDark: Boolean,
    val bgScreen: Color,
    val bgCanvas: Color,
    val card: Color,
    val border: Color,
    val textPrimary: Color,
    val textBrand: Color,
    val textSecondary: Color,
    val ctaPrimary: Color,
    val teal: Color,
    val infoSoft: Color,
    val peachAlertBg: Color,
    val peachAlertText: Color,
    val accentIcon: Color
)

val LightKinesisColors = KinesisColors(
    isDark = false,
    bgScreen = Color(0xFFF3EFE3),
    bgCanvas = Color(0xFFFFF8ED),
    card = Color(0xFFFFFFFF),
    border = Color(0xFFE6DCC9),
    textPrimary = Color(0xFF173655),
    textBrand = Color(0xFF00305F),
    textSecondary = Color(0xFF657583),
    ctaPrimary = Color(0xFFEC5D19),
    teal = Color(0xFF127576),
    infoSoft = Color(0xFFE7F3EE),
    peachAlertBg = Color(0xFFFDECE3),
    peachAlertText = Color(0xFF8E382B),
    accentIcon = Color(0xFFE18D3B)
)

val DarkKinesisColors = KinesisColors(
    isDark = true,
    bgScreen = Color(0xFF102833),
    bgCanvas = Color(0xFF0B1E28),
    card = Color(0xFF203B46),
    border = Color(0xFF41616B),
    textPrimary = Color(0xFFF1F6F3),
    textBrand = Color(0xFFF1F6F3),
    textSecondary = Color(0xFFB4C8CB),
    ctaPrimary = Color(0xFFC75120),
    teal = Color(0xFF9CD7C7),
    infoSoft = Color(0xFF183642),
    peachAlertBg = Color(0xFF3A2422),
    peachAlertText = Color(0xFFFFA16E),
    accentIcon = Color(0xFFFFA16E)
)

val LocalKinesisColors = staticCompositionLocalOf { LightKinesisColors }

object KinesisTheme {
    val colors: KinesisColors
        @Composable get() = LocalKinesisColors.current

    val titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 28.sp,
        lineHeight = 34.sp
    )
    val subtitle = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
    val cardTitle = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    )
    val body = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
}

@Composable
fun KinesisAppTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkKinesisColors else LightKinesisColors
    CompositionLocalProvider(LocalKinesisColors provides colors) {
        content()
    }
}
