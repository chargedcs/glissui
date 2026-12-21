package dev.gliss.ui

import android.content.Context
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val GlissNight = darkColorScheme(
    primary = Color(0xFF9BF2DD),
    onPrimary = Color(0xFF08392F),
    background = Color(0xFF071422),
    onBackground = Color(0xFFF1F7FC),
    surface = Color(0xFF13273A),
    onSurface = Color(0xFFF1F7FC),
    onSurfaceVariant = Color(0xFFA5B8CB),
    outlineVariant = Color(0xFF30475C),
    error = Color(0xFFFFB9B4),
)

val GlissDay = lightColorScheme(
    primary = Color(0xFF006652),
    onPrimary = Color.White,
    background = Color(0xFFEAF3F8),
    onBackground = Color(0xFF102133),
    surface = Color(0xFFF7FBFE),
    onSurface = Color(0xFF102133),
    onSurfaceVariant = Color(0xFF4C6379),
    outlineVariant = Color(0xFFBECDD9),
    error = Color(0xFFB3261E),
)

enum class GlassAppearance { Liquid, Frosted }

val LocalWallpaperTheme = staticCompositionLocalOf { false }
val LocalGlassAppearance = staticCompositionLocalOf { GlassAppearance.Liquid }

class AppearancePreferences(context: Context) {
    private val prefs = context.getSharedPreferences("appearance", Context.MODE_PRIVATE)

    fun isWallpaperAccentEnabled(): Boolean = prefs.getBoolean("wallpaper_accent", false)

    fun setWallpaperAccentEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("wallpaper_accent", enabled).apply()
    }

    fun glassAppearance(): GlassAppearance =
        if (prefs.getString("glass_style", "liquid") == "frosted") GlassAppearance.Frosted
        else GlassAppearance.Liquid

    fun setGlassAppearance(style: GlassAppearance) {
        prefs.edit().putString("glass_style", if (style == GlassAppearance.Frosted) "frosted" else "liquid").apply()
    }
}

@Composable
fun GlissTheme(
    wallpaperAccent: Boolean,
    glassAppearance: GlassAppearance = GlassAppearance.Liquid,
    content: @Composable () -> Unit,
) {
    val typography = remember {
        Typography(
            displaySmall = inter(41, 46, 665, 32f, -1.5f),
            headlineSmall = inter(24, 31, 640, 24f, -0.8f),
            titleMedium = inter(16, 22, 640, 16f, -0.3f),
            bodyLarge = inter(16, 23, 430, 16f),
            bodyMedium = inter(14, 20, 425, 14f),
            labelMedium = inter(12, 16, 580, 14f),
        )
    }
    val dark = isSystemInDarkTheme()
    val base = if (dark) GlissNight else GlissDay
    val target = if (wallpaperAccent) {
        val context = LocalContext.current
        val configuration = LocalConfiguration.current
        remember(context, configuration, dark) {
            if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
    } else base
    val animSpec = remember { tween<Color>(260) }
    val primary by animateColorAsState(target.primary, animSpec, label = "Theme primary")
    val onPrimary by animateColorAsState(target.onPrimary, animSpec, label = "Theme onPrimary")
    val background by animateColorAsState(target.background, animSpec, label = "Theme background")
    val surface by animateColorAsState(target.surface, animSpec, label = "Theme surface")
    val primaryContainer by animateColorAsState(target.primaryContainer, animSpec, label = "Theme primaryContainer")
    val tertiaryContainer by animateColorAsState(target.tertiaryContainer, animSpec, label = "Theme tertiaryContainer")
    val colours = remember(target, primary, onPrimary, background, surface, primaryContainer, tertiaryContainer) {
        target.copy(
            primary = primary,
            onPrimary = onPrimary,
            background = background,
            surface = surface,
            primaryContainer = primaryContainer,
            tertiaryContainer = tertiaryContainer,
        )
    }
    CompositionLocalProvider(
        LocalWallpaperTheme provides wallpaperAccent,
        LocalGlassAppearance provides glassAppearance,
    ) {
        MaterialTheme(colorScheme = colours, typography = typography, content = content)
    }
}

private fun inter(size: Int, leading: Int, weight: Int, opticalSize: Float, tracking: Float = 0f) =
    TextStyle(
        fontFamily = FontFamily(
            Font(
                R.font.inter,
                FontWeight(weight),
                variationSettings = FontVariation.Settings(
                    FontVariation.weight(weight),
                    FontVariation.Setting("opsz", opticalSize),
                ),
            ),
        ),
        fontWeight = FontWeight(weight),
        fontSize = size.sp,
        lineHeight = leading.sp,
        letterSpacing = tracking.sp,
    )
