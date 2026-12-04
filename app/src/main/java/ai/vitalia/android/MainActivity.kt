package ai.vitalia.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.SystemBarStyle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import androidx.activity.compose.BackHandler
import ai.vitalia.android.ui.onboarding.ProfileOnboarding
import ai.vitalia.android.ui.onboarding.HealthOnboarding
import ai.vitalia.android.ui.theme.VitaliaTheme

private enum class EntryRoute { Welcome, SignIn, SignUp, OnboardingProfile, OnboardingHealth, Home, Profile, Search, Details }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            VitaliaTheme(darkTheme = true) {
                var route by rememberSaveable { mutableStateOf(EntryRoute.Welcome) }
                var searchQuery by rememberSaveable { mutableStateOf("") }
                var detailOrigin by rememberSaveable { mutableStateOf(EntryRoute.Home) }
                var selectedName by rememberSaveable { mutableStateOf("") }
                var selectedDescription by rememberSaveable { mutableStateOf("") }
                var selectedImage by rememberSaveable { mutableStateOf("") }
                var selectedGrade by rememberSaveable { mutableStateOf('A') }
                var selectedScore by rememberSaveable { mutableStateOf(-1) }
                BackHandler(enabled = route == EntryRoute.Details) { route = detailOrigin }
                BackHandler(enabled = route == EntryRoute.Profile || route == EntryRoute.Search) { route = EntryRoute.Home }
                when (route) {
                    EntryRoute.Welcome -> WelcomeScreen(onGetStarted = { route = EntryRoute.SignIn })
                    EntryRoute.SignIn -> AuthScreen(
                        isSignUp = false,
                        onBack = { route = EntryRoute.Welcome },
                        onSwitchMode = { route = EntryRoute.SignUp },
                        onSubmit = { route = EntryRoute.Home }
                    )
                    EntryRoute.OnboardingProfile -> ProfileOnboarding(onNext = { route = EntryRoute.OnboardingHealth })
                    EntryRoute.OnboardingHealth -> HealthOnboarding(onComplete = { route = EntryRoute.Home })
                    EntryRoute.SignUp -> AuthScreen(
                        isSignUp = true,
                        onBack = { route = EntryRoute.Welcome },
                        onSwitchMode = { route = EntryRoute.SignIn },
                        onSubmit = { route = EntryRoute.OnboardingProfile }
                    )
                    EntryRoute.Home -> HomeScreen(onProfile = { route = EntryRoute.Profile }, onSearch = { searchQuery = it; route = EntryRoute.Search }, onProduct = { product ->
                        selectedName = product.name; selectedDescription = product.detail; selectedImage = product.imageUrl; selectedGrade = product.nutriGrade; selectedScore = product.score
                        detailOrigin = EntryRoute.Home; route = EntryRoute.Details
                    })
                    EntryRoute.Profile -> ProfileScreen(onHome = { route = EntryRoute.Home }, onLogOut = { route = EntryRoute.SignIn })
                    EntryRoute.Search -> SearchScreen(query = searchQuery, onQueryChange = { searchQuery = it }, onProduct = { product ->
                        selectedName = product.name; selectedDescription = product.description; selectedImage = product.imageUrl; selectedGrade = product.nutriGrade
                        selectedScore = when (product.name) { "Lay's Classic" -> 32; "Baked Veggie Chips" -> 77; "Oat Milk" -> 88; "Dark Chocolate" -> 74; else -> -1 }
                        detailOrigin = EntryRoute.Search; route = EntryRoute.Details
                    })
                    EntryRoute.Details -> DetailsScreen(DetailsProduct(selectedName, selectedDescription, selectedImage, selectedGrade, selectedScore.takeIf { it >= 0 }), onBack = { route = detailOrigin })
                }
            }
        }
    }
}
