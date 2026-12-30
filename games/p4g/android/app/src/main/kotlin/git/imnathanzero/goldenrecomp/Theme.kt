package git.imnathanzero.goldenrecomp

import android.content.Context
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class AppThemeMode(val prefValue: String) {
    DARK("dark"),
    LIGHT("light"),
    SYSTEM("system");

    companion object {
        fun fromPref(value: String?): AppThemeMode = when (value) {
            "light" -> LIGHT
            "system" -> SYSTEM
            else -> DARK
        }

        fun load(context: Context): AppThemeMode =
            fromPref(context.getSharedPreferences("game", Context.MODE_PRIVATE).getString("app_theme", "dark"))

        fun save(context: Context, mode: AppThemeMode) {
            context.getSharedPreferences("game", Context.MODE_PRIVATE)
                .edit()
                .putString("app_theme", mode.prefValue)
                .apply()
        }
    }
}

@Immutable
data class GoldenExtendedColors(
    val isDark: Boolean,
    val vividPrimary: Color,
    val onVividPrimary: Color,
    val progressAccent: Color,
    val disabledText: Color,
    val readyBg: Color,
    val readyFg: Color,
    val infoBg: Color,
    val infoFg: Color,
    val warnBg: Color,
    val warnFg: Color,
    val heroSlash: Color,
    val heroSlashSecondary: Color,
    val heroGoldStart: Color,
    val heroGoldEnd: Color,
    val heroFabBg: Color,
    val heroSubtitleFg: Color,
    val heroStatusFg: Color,
    val heroBadgeBg: Color,
    val heroChipBg: Color,
    val heroChipBorder: Color,
    val heroButtonBg: Color,
    val heroButtonFg: Color,
)

object GoldenColors {
    // Dark fallback palette: Midnight Channel Obsidian + Golden TV Amber
    val Surface = Color(0xFF13120E)
    val SurfaceLow = Color(0xFF1A1812)
    val SurfaceContainer = Color(0xFF221F17)
    val SurfaceHigh = Color(0xFF2B271D)
    val SurfaceHighest = Color(0xFF363124)

    val Primary = Color(0xFFF4C430)
    val OnPrimary = Color(0xFF1C1500)
    val PrimaryContainer = Color(0xFF4F3E00)
    val OnPrimaryContainer = Color(0xFFFFE999)
    val VividPrimary = Color(0xFFD4A017)
    val ProgressAccentDark = Color(0xFFF4C430)

    val Secondary = Color(0xFFD2C49A)
    val OnSecondary = Color(0xFF241E0A)
    val SecondaryContainer = Color(0xFF463D22)
    val OnSecondaryContainer = Color(0xFFEEE2B8)

    val OnSurface = Color(0xFFEAE5D7)
    val OnSurfaceVariant = Color(0xFFCCC6B5)
    val DisabledText = Color(0xFF9C9686)
    val Outline = Color(0xFF938D7D)
    val OutlineVariant = Color(0xFF6B6558)

    val ReadyBg = Color(0xFF143822)
    val ReadyFg = Color(0xFFB8F3C8)
    val InfoBg = Color(0xFF163344)
    val InfoFg = Color(0xFFCBEFFF)
    val WarnBg = Color(0xFF53181D)
    val WarnFg = Color(0xFFFFDAD8)

    // Light fallback palette: Warm Paper + Deep Amber
    val LightSurface = Color(0xFFFAF7EE)
    val LightSurfaceLow = Color(0xFFF4F0E4)
    val LightSurfaceContainer = Color(0xFFEDE8D9)
    val LightSurfaceHigh = Color(0xFFE5DFCE)
    val LightSurfaceHighest = Color(0xFFDCD6C3)

    val LightPrimary = Color(0xFF7A5900)
    val LightOnPrimary = Color(0xFFFFFFFF)
    val LightPrimaryContainer = Color(0xFFFFE999)
    val LightOnPrimaryContainer = Color(0xFF261900)
    val LightVividPrimary = Color(0xFF7A5900)

    val LightSecondary = Color(0xFF635A3D)
    val LightOnSecondary = Color(0xFFFFFFFF)
    val LightSecondaryContainer = Color(0xFFEBDFB9)
    val LightOnSecondaryContainer = Color(0xFF201A05)

    val LightOnSurface = Color(0xFF1D1B14)
    val LightOnSurfaceVariant = Color(0xFF4A4638)
    val LightDisabledText = Color(0xFF6A6454)
    val LightOutline = Color(0xFF6B6555)
    val LightOutlineVariant = Color(0xFF7A7362)

    val LightReadyBg = Color(0xFFC9EFD1)
    val LightReadyFg = Color(0xFF0E3C19)
    val LightInfoBg = Color(0xFFCBEFFF)
    val LightInfoFg = Color(0xFF003246)
    val LightWarnBg = Color(0xFFFFDAD8)
    val LightWarnFg = Color(0xFF5E0B12)

    // Locked Golden TV Hero Tokens (invariant across Monet wallpapers, WCAG AA checked on dark obsidian/gold)
    val HeroGoldStart = Color(0xFF2A2104)
    val HeroGoldEnd = Color(0xFF5A4306)
    val HeroFabBg = Color(0xFFF4C430)
    val HeroSlash = Color(0x38F4C430)
    val HeroSlashSecondary = Color(0x26FFFFFF)
    val HeroSubtitleFg = Color(0xFFFFE999)
    val HeroStatusFg = Color(0xFFFFF4CC)
    val HeroBadgeBg = Color(0x331C1500)
    val HeroChipBg = Color(0x471C1500)
    val HeroChipBorder = Color(0x66F4C430)
    val HeroButtonBg = Color(0xFFF4C430)
    val HeroButtonFg = Color(0xFF1C1500)
}

internal val DarkExtendedColors = GoldenExtendedColors(
    isDark = true,
    vividPrimary = GoldenColors.VividPrimary,
    onVividPrimary = Color.White,
    progressAccent = GoldenColors.ProgressAccentDark,
    disabledText = GoldenColors.DisabledText,
    readyBg = GoldenColors.ReadyBg,
    readyFg = GoldenColors.ReadyFg,
    infoBg = GoldenColors.InfoBg,
    infoFg = GoldenColors.InfoFg,
    warnBg = GoldenColors.WarnBg,
    warnFg = GoldenColors.WarnFg,
    heroSlash = GoldenColors.HeroSlash,
    heroSlashSecondary = GoldenColors.HeroSlashSecondary,
    heroGoldStart = GoldenColors.HeroGoldStart,
    heroGoldEnd = GoldenColors.HeroGoldEnd,
    heroFabBg = GoldenColors.HeroFabBg,
    heroSubtitleFg = GoldenColors.HeroSubtitleFg,
    heroStatusFg = GoldenColors.HeroStatusFg,
    heroBadgeBg = GoldenColors.HeroBadgeBg,
    heroChipBg = GoldenColors.HeroChipBg,
    heroChipBorder = GoldenColors.HeroChipBorder,
    heroButtonBg = GoldenColors.HeroButtonBg,
    heroButtonFg = GoldenColors.HeroButtonFg,
)

internal val LightExtendedColors = GoldenExtendedColors(
    isDark = false,
    vividPrimary = GoldenColors.LightVividPrimary,
    onVividPrimary = Color.White,
    progressAccent = GoldenColors.LightVividPrimary,
    disabledText = GoldenColors.LightDisabledText,
    readyBg = GoldenColors.LightReadyBg,
    readyFg = GoldenColors.LightReadyFg,
    infoBg = GoldenColors.LightInfoBg,
    infoFg = GoldenColors.LightInfoFg,
    warnBg = GoldenColors.LightWarnBg,
    warnFg = GoldenColors.LightWarnFg,
    heroSlash = GoldenColors.HeroSlash,
    heroSlashSecondary = GoldenColors.HeroSlashSecondary,
    heroGoldStart = GoldenColors.HeroGoldStart,
    heroGoldEnd = GoldenColors.HeroGoldEnd,
    heroFabBg = GoldenColors.HeroFabBg,
    heroSubtitleFg = GoldenColors.HeroSubtitleFg,
    heroStatusFg = GoldenColors.HeroStatusFg,
    heroBadgeBg = GoldenColors.HeroBadgeBg,
    heroChipBg = GoldenColors.HeroChipBg,
    heroChipBorder = GoldenColors.HeroChipBorder,
    heroButtonBg = GoldenColors.HeroButtonBg,
    heroButtonFg = GoldenColors.HeroButtonFg,
)

val LocalGoldenColors = staticCompositionLocalOf { DarkExtendedColors }

internal val GoldenDarkColorScheme = darkColorScheme(
    primary = GoldenColors.Primary,
    onPrimary = GoldenColors.OnPrimary,
    primaryContainer = GoldenColors.PrimaryContainer,
    onPrimaryContainer = GoldenColors.OnPrimaryContainer,
    secondary = GoldenColors.Secondary,
    onSecondary = GoldenColors.OnSecondary,
    secondaryContainer = GoldenColors.SecondaryContainer,
    onSecondaryContainer = GoldenColors.OnSecondaryContainer,
    background = GoldenColors.Surface,
    onBackground = GoldenColors.OnSurface,
    surface = GoldenColors.Surface,
    onSurface = GoldenColors.OnSurface,
    surfaceVariant = GoldenColors.SurfaceHigh,
    onSurfaceVariant = GoldenColors.OnSurfaceVariant,
    surfaceContainerLowest = Color(0xFF0C0E0F),
    surfaceContainerLow = GoldenColors.SurfaceLow,
    surfaceContainer = GoldenColors.SurfaceContainer,
    surfaceContainerHigh = GoldenColors.SurfaceHigh,
    surfaceContainerHighest = GoldenColors.SurfaceHighest,
    outline = GoldenColors.Outline,
    outlineVariant = GoldenColors.OutlineVariant
)

internal val GoldenLightColorScheme = lightColorScheme(
    primary = GoldenColors.LightPrimary,
    onPrimary = GoldenColors.LightOnPrimary,
    primaryContainer = GoldenColors.LightPrimaryContainer,
    onPrimaryContainer = GoldenColors.LightOnPrimaryContainer,
    secondary = GoldenColors.LightSecondary,
    onSecondary = GoldenColors.LightOnSecondary,
    secondaryContainer = GoldenColors.LightSecondaryContainer,
    onSecondaryContainer = GoldenColors.LightOnSecondaryContainer,
    background = GoldenColors.LightSurface,
    onBackground = GoldenColors.LightOnSurface,
    surface = GoldenColors.LightSurface,
    onSurface = GoldenColors.LightOnSurface,
    surfaceVariant = GoldenColors.LightSurfaceHigh,
    onSurfaceVariant = GoldenColors.LightOnSurfaceVariant,
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = GoldenColors.LightSurfaceLow,
    surfaceContainer = GoldenColors.LightSurfaceContainer,
    surfaceContainerHigh = GoldenColors.LightSurfaceHigh,
    surfaceContainerHighest = GoldenColors.LightSurfaceHighest,
    outline = GoldenColors.LightOutline,
    outlineVariant = GoldenColors.LightOutlineVariant
)

private val DisplayFamily = FontFamily.SansSerif

private val GoldenTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = DisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.4).sp
    ),
    titleLarge = TextStyle(
        fontFamily = DisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        letterSpacing = (-0.2).sp
    ),
    titleMedium = TextStyle(
        fontFamily = DisplayFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    titleSmall = TextStyle(
        fontFamily = DisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.1.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = DisplayFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelLarge = TextStyle(
        fontFamily = DisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = DisplayFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

private val GoldenShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun GoldenTheme(
    themeMode: AppThemeMode = AppThemeMode.DARK,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val useDark = when (themeMode) {
        AppThemeMode.DARK -> true
        AppThemeMode.LIGHT -> false
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val scheme = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        if (useDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else {
        if (useDark) GoldenDarkColorScheme else GoldenLightColorScheme
    }
    val baseExtended = if (useDark) DarkExtendedColors else LightExtendedColors
    val extended = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        baseExtended.copy(
            vividPrimary = scheme.primary,
            onVividPrimary = scheme.onPrimary,
            progressAccent = scheme.primary
        )
    } else {
        baseExtended
    }
    CompositionLocalProvider(LocalGoldenColors provides extended) {
        MaterialExpressiveTheme(
            colorScheme = scheme,
            motionScheme = MotionScheme.expressive(),
            shapes = GoldenShapes,
            typography = GoldenTypography,
            content = content
        )
    }
}
