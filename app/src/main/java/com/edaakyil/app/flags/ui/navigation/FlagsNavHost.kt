package com.edaakyil.app.flags.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.edaakyil.app.flags.ui.aboutme.InfoScreen
import com.edaakyil.app.flags.ui.components.MainScreenSlot
import com.edaakyil.app.flags.ui.details.DetailsScreen
import com.edaakyil.app.flags.ui.home.HomeScreen
import com.edaakyil.app.flags.ui.details.DetailsMenuScreen
import com.edaakyil.app.flags.ui.quiz.CapitalsQuizScreen
import com.edaakyil.app.flags.ui.quiz.FlagsQuizScreen
import com.edaakyil.app.flags.ui.quiz.QuizMenuScreen
import com.edaakyil.app.flags.ui.search.SearchScreen
import com.edaakyil.app.flags.ui.settings.SettingsScreen

@Composable
fun FlagsNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    //val backStackEntry by navController.currentBackStackEntryAsState()
    //val currentRoute = backStackEntry?.destination?.route
    //val currentScreen = navigationBarDestinations.find { it.route == currentRoute } ?: HomeDestination

    NavHost(
        navController = navController,
        startDestination = HomeDestination.route,
        modifier = modifier,
    ) {
        composable(route = HomeDestination.route) {
            MainScreenSlot(
                currentDestination = HomeDestination,
                onNavigationItemSelected = { navController.navigateSingleTopTo(route = it.route) }
            ) {
                 HomeScreen(Modifier.fillMaxSize())
            }
        }

        composable(route = SearchDestination.route) {
            MainScreenSlot(
                currentDestination = SearchDestination,
                onNavigationItemSelected = { navController.navigateSingleTopTo(route = it.route) }
            ) {
                SearchScreen(Modifier.fillMaxSize())
            }
        }

        composable(route = DetailsMenuDestination.route) {
            MainScreenSlot(
                currentDestination = DetailsMenuDestination,
                onNavigationItemSelected = { navController.navigateSingleTopTo(route = it.route) }
            ) {
                DetailsMenuScreen(
                    onContinentClicked = { code -> navController.navigateToDetails(code) },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        composable(
            route = DetailsDestination.routeWithArgs,
            arguments = DetailsDestination.arguments,
            deepLinks = DetailsDestination.deepLinks
        ) { _ ->
            DetailsScreen(
                modifier = Modifier.fillMaxSize()
            )
        }

        composable(route = QuizMenuDestination.route) {
            MainScreenSlot(
                currentDestination = QuizMenuDestination,
                onNavigationItemSelected = { navController.navigateSingleTopTo(route = it.route) }
            ) {
                QuizMenuScreen(
                    onStartQuiz = { quiz, continent ->
                        navController.navigateToQuiz(quiz, continent)
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        composable(
            route = QuizDestination.routeWithArgs,
            arguments = QuizDestination.arguments,
            deepLinks = QuizDestination.deepLinks
        ) { navBackStackEntry ->
            val quizTypeIndex = navBackStackEntry.arguments?.getInt(QuizDestination.quizTypeArg) ?: 0
            //val continentTypeIndex = navBackStackEntry.arguments?.getInt(QuizDestination.continentTypeArg) ?: 0

            when (quizTypeIndex) {
                0 -> {
                    FlagsQuizScreen(
                        onExitQuiz = {
                            navController.popBackStack(QuizMenuDestination.route, inclusive = false)
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }
                else -> CapitalsQuizScreen(modifier = Modifier.fillMaxSize())
            }
        }

        composable(route = SettingsDestination.route) {
            MainScreenSlot(
                currentDestination = SettingsDestination,
                onNavigationItemSelected = { navController.navigateSingleTopTo(route = it.route) }
            ) {
                SettingsScreen(Modifier.fillMaxSize())
            }
        }

        composable(route = InfoDestination.route) {
            InfoScreen(Modifier.fillMaxSize())
        }
    }
}

private fun NavHostController.navigateSingleTopTo(route: String) = this.navigate(route) {
    restoreState = true
    launchSingleTop = true
    popUpTo(
        this@navigateSingleTopTo.graph.findStartDestination().id
    ) {
        saveState = true
    }
}

private fun NavHostController.navigateToQuiz(quizTypeIndex: Int, continentCode: String) {
    this.navigate("${QuizDestination.route}/$quizTypeIndex/$continentCode") {
        launchSingleTop = true
        popUpTo(QuizMenuDestination.route) {
            inclusive = false
        }
    }
}

private fun NavHostController.navigateToDetails(continentCode: String) {
    this.navigate("${DetailsDestination.route}/$continentCode") {
        launchSingleTop = true
        popUpTo(DetailsMenuDestination.route) { inclusive = false }
    }
}