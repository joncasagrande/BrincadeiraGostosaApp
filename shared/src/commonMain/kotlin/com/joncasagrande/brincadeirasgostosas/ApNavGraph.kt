package com.joncasagrande.brincadeirasgostosas

import androidx.compose.runtime.Composable
import com.joncasagrande.brincadeirasgostosas.route.AppRoute


@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = AppRoute.Home.path,
    ) {
        composable(AppRoute.Home.path) {
            HomeScreen(
                onGoDetails = { id ->
                    navController.navigate(AppRoute.Details.create(id))
                }
            )
        }

        composable(
            route = AppRoute.Details("dummy").path, // "details/{id}"
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id").orEmpty()
            DetailsScreen(
                id = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
