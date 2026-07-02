package com.example.placesapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.placesapp.data.repository.PlacesRepository
import com.example.placesapp.ui.screens.details.DetailsScreen
import com.example.placesapp.ui.screens.details.DetailsViewModel
import com.example.placesapp.ui.screens.home.HomeScreen
import com.example.placesapp.ui.screens.home.HomeViewModel
import com.example.placesapp.ui.screens.login.LoginScreen
import com.example.placesapp.ui.screens.signup.SignupScreen
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * AppNavigation — ერთადერთი NavHost (Single Activity არქიტექტურა).
 * აქ აღიწერება ყველა მარშრუტი და მათ შორის გადასვლა.
 *
 * Details მარშრუტი იღებს placeId არგუმენტს, რომელიც ინახება Bundle-ში
 * (navArgument → backStackEntry.arguments, ე.ი. Bundle).
 */
@Composable
fun AppNavigation(repository: PlacesRepository) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.LOGIN) {

        // --- Login ---
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateSignup = { navController.navigate(Routes.SIGNUP) }
            )
        }

        // --- Sign up ---
        composable(Routes.SIGNUP) {
            SignupScreen(
                onSignupSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateLogin = { navController.popBackStack() }
            )
        }

        // --- Home ---
        composable(Routes.HOME) {
            val homeVm: HomeViewModel = viewModel(
                factory = HomeViewModel.Factory(repository)
            )
            HomeScreen(
                viewModel = homeVm,
                onPlaceClick = { placeId ->
                    navController.navigate(Routes.details(placeId))
                }
            )
        }

        // --- Details (placeId argument via Bundle) ---
        composable(
            route = Routes.DETAILS,
            arguments = listOf(navArgument("placeId") { type = NavType.IntType })
        ) { backStackEntry ->
            // arguments — ესაა android.os.Bundle
            val placeId = backStackEntry.arguments?.getInt("placeId") ?: 0
            val detailsVm: DetailsViewModel = viewModel(
                factory = DetailsViewModel.Factory(repository, placeId)
            )
            DetailsScreen(
                viewModel = detailsVm,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
