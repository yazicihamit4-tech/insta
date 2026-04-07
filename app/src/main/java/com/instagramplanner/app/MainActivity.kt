package com.instagramplanner.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.android.gms.ads.MobileAds
import com.instagramplanner.app.data.UserPreferences
import com.instagramplanner.app.ui.onboarding.OnboardingScreen
import com.instagramplanner.app.viewmodel.OnboardingViewModel
import com.instagramplanner.app.viewmodel.OnboardingViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize AdMob
        MobileAds.initialize(this) {}

        val userPreferences = UserPreferences(this)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "onboarding") {
                        composable("onboarding") {
                            val viewModel: OnboardingViewModel = viewModel(
                                factory = OnboardingViewModelFactory(userPreferences)
                            )
                            OnboardingScreen(
                                viewModel = viewModel,
                                onNavigateToDashboard = {
                                    navController.navigate("dashboard") {
                                        popUpTo("onboarding") { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable("dashboard") {
                            val viewModel: com.instagramplanner.app.viewmodel.DashboardViewModel = viewModel(
                                factory = com.instagramplanner.app.viewmodel.DashboardViewModelFactory(userPreferences)
                            )
                            com.instagramplanner.app.ui.dashboard.DashboardScreen(viewModel)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = name,
        modifier = modifier
    )
}
