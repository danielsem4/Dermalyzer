package org.dermalyzer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import org.dermalyzer.feature.auth.presentation.login.LoginScreen
import org.dermalyzer.feature.auth.presentation.navigation.AuthGraph
import org.dermalyzer.feature.auth.presentation.navigation.LoginScreenRoute
import org.dermalyzer.feature.auth.presentation.navigation.RegisterScreenRoute
import org.dermalyzer.feature.auth.presentation.register.RegisterScreen
import org.dermalyzer.feature.home.presentation.HomeScreen
import org.dermalyzer.feature.home.presentation.navigation.HomeScreenRoute

@Composable
fun NavigationRoot(
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = AuthGraph,
    ) {
        navigation<AuthGraph>(
            startDestination = LoginScreenRoute,
        ) {
            composable<LoginScreenRoute> {
                LoginScreen(
                    onNavigateToHome = {
                        navController.navigate(HomeScreenRoute) {
                            popUpTo(AuthGraph) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(RegisterScreenRoute)
                    },
                    onNavigateToForgotPassword = {
                        // Future: navController.navigate(ForgotPasswordRoute)
                    },
                )
            }
            composable<RegisterScreenRoute> {
                RegisterScreen(
                    onNavigateToHome = {
                        navController.navigate(HomeScreenRoute) {
                            popUpTo(AuthGraph) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.popBackStack()
                    },
                )
            }
        }

        composable<HomeScreenRoute> {
            HomeScreen(
                onNavigateToScanner = {
                    // Future: navController.navigate(ScannerRoute)
                },
                onNavigateToProductAnalysis = { scanId ->
                    // Future: navController.navigate(ProductAnalysisRoute(scanId))
                },
                onNavigateToAllScans = {
                    // Future: navController.navigate(AllScansRoute)
                },
                onOpenDrawer = {
                    // Future: drawer state management
                },
            )
        }
    }
}
