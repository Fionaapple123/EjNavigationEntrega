package com.example.ejnavigationentrega.Navegacion

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun NavigationWrapper(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppDestinations.Screen01.route,
        modifier = modifier
    ) {
        composable(AppDestinations.Screen01.route) {
            Screen01(onNavigateToList = { navController.navigate(AppDestinations.Screen02.route) })
        }

        composable(AppDestinations.Screen02.route) {
            Screen02(
                onNavigateToDetail = { item ->
                    navController.navigate(AppDestinations.Screen03.createRoute(item))

                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = AppDestinations.Screen03.route,
            arguments = listOf(navArgument("param") { type = NavType.StringType })
        ) { backStack ->
            val param = backStack.arguments?.getString("param") ?: ""
            Screen03(
                param = param,
                onBack = { navController.popBackStack() },
                onOpenBrowser = { url ->
                    navController.navigate(AppDestinations.Screen04.createRoute(url))
                }
            )
        }

        composable(
            route = AppDestinations.Screen04.route,
            arguments = listOf(navArgument("url") { type = NavType.StringType })
        ) { backStack ->
            val url = java.net.URLDecoder.decode(
                backStack.arguments?.getString("url") ?: "", "UTF-8"
            )
            Screen04(url = url, onBack = { navController.popBackStack() })
        }
    }
}