package org.dermalyzer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.dermalyzer.feature.home.presentation.HomeScreen
import org.dermalyzer.feature.home.presentation.navigation.HomeScreenRoute

@Composable
fun NavigationRoot(
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = HomeScreenRoute,
    ) {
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
