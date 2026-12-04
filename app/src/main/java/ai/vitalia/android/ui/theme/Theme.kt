package ai.vitalia.android.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = VitaliaAccent,
    secondary = VitaliaAccentSoft,
    tertiary = VitaliaCaution,
    background = VitaliaBackground,
    surface = VitaliaSurface,
    surfaceVariant = VitaliaSurfaceElevated,
    onBackground = androidx.compose.ui.graphics.Color.White,
    onSurface = androidx.compose.ui.graphics.Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF812AB8),
    secondary = Color(0xFFC04F82),
    tertiary = Color(0xFF9A7000),
    background = Color(0xFFFFFBFF),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFF3EDF5),
    onBackground = Color(0xFF1D1A20),
    onSurface = Color(0xFF1D1A20)
)

@Composable
fun VitaliaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
