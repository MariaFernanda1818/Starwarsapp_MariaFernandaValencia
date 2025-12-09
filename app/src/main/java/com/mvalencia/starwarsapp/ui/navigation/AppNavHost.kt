package com.mvalencia.starwarsapp.ui.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mvalencia.starwarsapp.ui.screens.FilmDetailScreen
import com.mvalencia.starwarsapp.ui.screens.FilmsListScreen
import com.mvalencia.starwarsapp.ui.screens.HomeScreen
import com.mvalencia.starwarsapp.ui.screens.PeopleListScreen
import com.mvalencia.starwarsapp.ui.screens.PersonDetailScreen
import com.mvalencia.starwarsapp.ui.screens.PlanetsListScreen
import com.mvalencia.starwarsapp.ui.screens.StarshipsVehiclesScreen
import com.mvalencia.starwarsapp.utils.Constants

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    @SuppressLint("ModifierParameter") modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {

        composable(Screen.Home.route) {
            HomeScreen(
                onPeopleClick = { navController.navigate(Screen.PeopleList.route) },
                onFilmsClick = { navController.navigate(Screen.FilmsList.route) },
                onPlanetsClick = { navController.navigate(Screen.PlanetsList.route) },
                onStarshipsVehiclesClick = {
                    navController.navigate(Screen.StarshipsVehiclesList.route)
                }
            )
        }

        composable(Screen.PeopleList.route) {
            PeopleListScreen(
                onBackClick = { navController.popBackStack() },
                onPersonClick = { id ->
                    navController.navigate(Screen.PersonDetail.createRoute(id))
                }
            )
        }

        composable(
            route = Screen.PersonDetail.route,
            arguments = listOf(
                navArgument(Constants.PERSON_ID) { type = NavType.IntType }
            )
        ) {
            PersonDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.FilmsList.route) {
            FilmsListScreen(
                onBackClick = { navController.popBackStack() },
                onFilmClick = { id ->
                    navController.navigate(Screen.FilmDetail.createRoute(id))
                }
            )
        }

        composable(
            route = Screen.FilmDetail.route,
            arguments = listOf(
                navArgument(Constants.FILM_ID) { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val filmId = backStackEntry.arguments?.getInt(Constants.FILM_ID) ?: -1

            FilmDetailScreen(
                filmId = filmId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.PlanetsList.route) {
            PlanetsListScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.StarshipsVehiclesList.route) {
            StarshipsVehiclesScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
