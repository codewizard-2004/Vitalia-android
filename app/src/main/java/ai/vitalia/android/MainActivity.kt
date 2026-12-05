package ai.vitalia.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.SystemBarStyle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.SideEffect
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import android.graphics.Color as AndroidColor
import ai.vitalia.android.ui.auth.AuthScreen
import ai.vitalia.android.ui.auth.WelcomeScreen
import ai.vitalia.android.ui.home.HomeScreen
import ai.vitalia.android.ui.profile.ProfileScreen
import ai.vitalia.android.ui.search.SearchScreen
import ai.vitalia.android.ui.details.DetailsScreen
import ai.vitalia.android.ui.details.DetailsProduct
import ai.vitalia.android.ui.scanner.ScannerScreen
import androidx.activity.compose.BackHandler
import ai.vitalia.android.ui.onboarding.ProfileOnboarding
import ai.vitalia.android.ui.onboarding.HealthOnboarding
import ai.vitalia.android.ui.theme.VitaliaTheme

private enum class EntryRoute { Welcome, SignIn, SignUp, OnboardingProfile, OnboardingHealth, Home, Profile, Search, Details, Scanner }

// Set to null once the light screens are ready to follow the device by default.
private val developmentDarkThemeOverride: Boolean? = false

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            val preferences = remember { getSharedPreferences("appearance", MODE_PRIVATE) }
            var userDarkTheme by remember {
                mutableStateOf(if (preferences.contains("dark_theme")) preferences.getBoolean("dark_theme", false) else null)
            }
            val systemDarkTheme = isSystemInDarkTheme()
            val darkTheme = userDarkTheme ?: developmentDarkThemeOverride ?: systemDarkTheme
            VitaliaTheme(darkTheme = darkTheme) {
                var route by rememberSaveable { mutableStateOf(EntryRoute.Welcome) }
                SideEffect {
                    // Keep system bar icons legible against the current appearance.
                    val lightBars = !darkTheme
                    val style = if (lightBars) SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT) else SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                    enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
                }
                var searchQuery by rememberSaveable { mutableStateOf("") }
                var detailOrigin by rememberSaveable { mutableStateOf(EntryRoute.Home) }
                var scannerOrigin by rememberSaveable { mutableStateOf(EntryRoute.Home) }
                var selectedName by rememberSaveable { mutableStateOf("") }
                var selectedDescription by rememberSaveable { mutableStateOf("") }
                var selectedImage by rememberSaveable { mutableStateOf("") }
                var selectedGrade by rememberSaveable { mutableStateOf('A') }
                var selectedScore by rememberSaveable { mutableStateOf(-1) }
                BackHandler(enabled = route == EntryRoute.Details) { route = detailOrigin }
                BackHandler(enabled = route == EntryRoute.Scanner) { route = scannerOrigin }
                BackHandler(enabled = route == EntryRoute.Profile || route == EntryRoute.Search) { route = EntryRoute.Home }
                when (route) {
                    EntryRoute.Welcome -> WelcomeScreen(darkTheme = darkTheme, onGetStarted = { route = EntryRoute.SignIn })
                    EntryRoute.SignIn -> AuthScreen(
                        isSignUp = false,
                        darkTheme = darkTheme,
                        onBack = { route = EntryRoute.Welcome },
                        onSwitchMode = { route = EntryRoute.SignUp },
                        onSubmit = { route = EntryRoute.Home }
                    )
                    EntryRoute.OnboardingProfile -> ProfileOnboarding(darkTheme = darkTheme, onNext = { route = EntryRoute.OnboardingHealth })
                    EntryRoute.OnboardingHealth -> HealthOnboarding(darkTheme = darkTheme, onComplete = { route = EntryRoute.Home })
                    EntryRoute.SignUp -> AuthScreen(
                        isSignUp = true,
                        darkTheme = darkTheme,
                        onBack = { route = EntryRoute.Welcome },
                        onSwitchMode = { route = EntryRoute.SignIn },
                        onSubmit = { route = EntryRoute.OnboardingProfile }
                    )
                    EntryRoute.Home -> HomeScreen(darkTheme = darkTheme, onProfile = { route = EntryRoute.Profile }, onScanner = { scannerOrigin = EntryRoute.Home; route = EntryRoute.Scanner }, onSearch = { searchQuery = it; route = EntryRoute.Search }, onProduct = { product ->
                        selectedName = product.name; selectedDescription = product.detail; selectedImage = product.imageUrl; selectedGrade = product.nutriGrade; selectedScore = product.score
                        detailOrigin = EntryRoute.Home; route = EntryRoute.Details
                    })
                    EntryRoute.Profile -> ProfileScreen(darkMode = darkTheme, onDarkModeChange = { value ->
                        userDarkTheme = value
                        preferences.edit().putBoolean("dark_theme", value).apply()
                    }, onHome = { route = EntryRoute.Home }, onLogOut = { route = EntryRoute.SignIn }, onScanner = { scannerOrigin = EntryRoute.Profile; route = EntryRoute.Scanner })
                    EntryRoute.Search -> SearchScreen(darkTheme = darkTheme, query = searchQuery, onQueryChange = { searchQuery = it }, onProduct = { product ->
                        selectedName = product.name; selectedDescription = product.description; selectedImage = product.imageUrl; selectedGrade = product.nutriGrade
                        selectedScore = when (product.name) { "Lay's Classic" -> 32; "Baked Veggie Chips" -> 77; "Oat Milk" -> 88; "Dark Chocolate" -> 74; else -> -1 }
                        detailOrigin = EntryRoute.Search; route = EntryRoute.Details
                    })
                    EntryRoute.Details -> DetailsScreen(DetailsProduct(selectedName, selectedDescription, selectedImage, selectedGrade, selectedScore.takeIf { it >= 0 }), darkTheme = darkTheme, onBack = { route = detailOrigin })
                    EntryRoute.Scanner -> ScannerScreen(darkTheme = darkTheme, onClose = { route = scannerOrigin })
                }
            }
        }
    }
}
