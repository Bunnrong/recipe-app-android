package com.example.lab2mad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab2mad.screens.AppShell
import com.example.lab2mad.screens.MealDetailScreen
import com.example.lab2mad.screens.OnboardingScreen
import com.example.lab2mad.screens.ProductScreen // <-- 1. IMPORT THE NEW SCREEN
import com.example.lab2mad.ui.theme.Lab2MADTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab2MADTheme {
                // AppNavigation is the root composable for your app's navigation
                AppNavigation()
            }
        }
    }
}

/**
 * Sets up the application's navigation graph.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "onboarding") {
        // Onboarding screen: Shown only once to the user.
        composable("onboarding") {
            OnboardingScreen(
                onFinish = {
                    // After onboarding, navigate to the main app and clear the back stack.
                    navController.navigate("main") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
            )
        }

        // Main app screen, which contains the bottom navigation bar (AppShell).
        composable("main") {
            // MainAppScreen now passes the root navController to the AppShell.
            MainAppScreen(navController = navController)
        }

        // Details screen for a specific meal.
        composable(
            route = "mealDetail/{mealId}",
            arguments = listOf(navArgument("mealId") { type = NavType.StringType })
        ) {
            MealDetailScreen(onBackPress = { navController.popBackStack() })
        }

        // 2. ADD THE NEW ROUTE FOR THE PRODUCT SCREEN
        // This makes the ProductScreen available for navigation.
        composable("products") {
            ProductScreen() // The ViewModel is handled internally by default
        }
    }
}

/**
 * A wrapper composable for the main part of the app after onboarding.
 * It hosts the AppShell which contains the Bottom Navigation.
 */
@Composable
fun MainAppScreen(navController: NavHostController) {
    // AppShell will handle the UI layout, including the bottom bar
    // that navigates between the home screen (meals) and the new product screen.
    AppShell(navController = navController)
}
