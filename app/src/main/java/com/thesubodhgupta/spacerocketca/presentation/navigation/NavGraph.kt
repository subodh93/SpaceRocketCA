package com.thesubodhgupta.spacerocketca.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.thesubodhgupta.spacerocketca.presentation.rocketdetail.RocketDetailScreen
import com.thesubodhgupta.spacerocketca.presentation.rocketdetail.RocketDetailViewModel
import com.thesubodhgupta.spacerocketca.presentation.rocketslist.RocketsListScreen
import com.thesubodhgupta.spacerocketca.presentation.rocketslist.RocketsListViewModel
import com.thesubodhgupta.spacerocketca.presentation.splash.SplashScreen

object Destinations {
    const val SPLASH = "splash"
    const val ROCKET_LIST = "rocket_list"
    const val ROCKET_DETAIL = "rocket_detail"
    const val ARG_ROCKET_ID = "rocketId"
}

@Composable
fun SpaceRocketNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.SPLASH
    ) {
        composable(Destinations.SPLASH) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Destinations.ROCKET_LIST) {
                        popUpTo(Destinations.SPLASH) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Destinations.ROCKET_LIST) {
            val vm: RocketsListViewModel = hiltViewModel()
            RocketsListScreen(
                viewModel = vm,
                onRocketClick = { rocketId ->
                    navController.navigate("${Destinations.ROCKET_DETAIL}/$rocketId")
                }
            )
        }

        composable("${Destinations.ROCKET_DETAIL}/{${Destinations.ARG_ROCKET_ID}}") { backStackEntry ->
            val rocketId = backStackEntry.arguments?.getString(Destinations.ARG_ROCKET_ID).orEmpty()
            val vm: RocketDetailViewModel = hiltViewModel()
            RocketDetailScreen(
                viewModel = vm,
                rocketId = rocketId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

