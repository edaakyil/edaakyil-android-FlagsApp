package com.edaakyil.app.flags.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.edaakyil.app.flags.ui.aboutme.InfoScreen
import com.edaakyil.app.flags.ui.components.MainChromeScaffold
import com.edaakyil.app.flags.ui.details.DetailsMenuScreen
import com.edaakyil.app.flags.ui.details.DetailsScreen
import com.edaakyil.app.flags.ui.home.HomeScreen
import com.edaakyil.app.flags.ui.interests.InterestsScreen
import com.edaakyil.app.flags.ui.quiz.CapitalsQuizScreen
import com.edaakyil.app.flags.ui.quiz.FlagsQuizScreen
import com.edaakyil.app.flags.ui.quiz.QuizMenuScreen
import com.edaakyil.app.flags.ui.search.SearchScreen
import com.edaakyil.app.flags.ui.search.SearchViewModel
import com.edaakyil.app.flags.ui.settings.SettingsScreen

@Composable
fun FlagsNavHost(
    navController: NavHostController,
    currentDestination: NavDestination?,
    onOpenDrawer: () -> Unit,
    onNavigateTopLevel: (Any) -> Unit,
    modifier: Modifier = Modifier
) {
    //val backStackEntry by navController.currentBackStackEntryAsState()
    //val currentRoute = backStackEntry?.destination?.route
    //val currentScreen = navigationBarDestinations.find { it.route == currentRoute } ?: HomeDestination

    NavHost(
        navController = navController,
        startDestination = HomeRoute,
        modifier = modifier
    ) {
        composable<HomeRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.Home.titleResId),
                showBottomBar = AppDestinations.Home.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                HomeScreen(modifier = Modifier.padding(innerPadding))
            }
        }

        composable<InfoRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.Info.titleResId),
                showBottomBar = AppDestinations.Info.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                InfoScreen(modifier = Modifier.padding(innerPadding))
            }
        }

        composable<InterestsRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.Interests.titleResId),
                showBottomBar = AppDestinations.Interests.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                InterestsScreen(modifier = Modifier.padding(innerPadding))
            }
        }

        composable<SearchRoute> {
            val searchViewModel: SearchViewModel = hiltViewModel()
            val query by searchViewModel.query.collectAsStateWithLifecycle()

            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Search(
                    query = query,
                    onQueryRemove = searchViewModel::clearInput,
                    onQueryChange = searchViewModel::onQueryChange,
                    onSearchSubmit = searchViewModel::search
                ),
                showBottomBar = AppDestinations.Search.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                SearchScreen(
                    viewModel = searchViewModel,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }

        composable<SettingsRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.Settings.titleResId),
                showBottomBar = AppDestinations.Settings.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                SettingsScreen(modifier = Modifier.padding(innerPadding))
            }
        }

        composable<DetailsMenuRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.DetailsMenu.titleResId),
                showBottomBar = AppDestinations.DetailsMenu.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                DetailsMenuScreen(
                    onContinentClicked = { code -> navController.navigateToDetails(code) },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }

        composable<DetailsRoute> {
            DetailsScreen(navigateUp = { navController.popBackStack() })
        }

        composable<QuizMenuRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.QuizMenu.titleResId),
                showBottomBar = AppDestinations.QuizMenu.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                QuizMenuScreen(
                    onStartQuiz = { quizType, continentCode ->
                        navController.navigateToQuiz(quizType, continentCode)
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }

        composable<QuizRoute> { navBackStackEntry ->
            val args = navBackStackEntry.toRoute<QuizRoute>()
            val quizTypeIndex = args.quizType

            when (quizTypeIndex) {
                0 ->
                    FlagsQuizScreen(
                        onExitQuiz = {
                            //navController.popBackStack(QuizMenuDestination.route, inclusive = false)
                            navController.popBackStack()
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                else ->
                    CapitalsQuizScreen(modifier = Modifier.fillMaxSize())
            }
        }

        /*composable(route = HomeDestination.route) {
            MainScreenSlot(
                currentDestination = HomeDestination,
                onNavigationItemSelected = { navController.navigateSingleTopTo(route = it.route) }
            ) {
                 HomeScreen(Modifier.fillMaxSize())
            }
        }

        composable(route = InfoDestination.route) {
            InfoScreen(Modifier.fillMaxSize())
        }

        composable(route = SearchDestination.route) {
            MainScreenSlot(
                currentDestination = SearchDestination,
                onNavigationItemSelected = { navController.navigateSingleTopTo(route = it.route) }
            ) {
                SearchScreen(Modifier.fillMaxSize())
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
        }*/
    }
}

fun NavHostController.navigateToTopLevel(route: Any) {
    navigate(route) {
        restoreState = true
        launchSingleTop = true
        popUpTo(graph.startDestinationId) { saveState = true }
    }
}

/*fun NavHostController.navigateSingleTopTo(route: Any) = this.navigate(route) {
    restoreState = true
    launchSingleTop = true
    popUpTo(
        this@navigateSingleTopTo.graph.findStartDestination().id
    ) {
        saveState = true
    }
}*/

fun NavHostController.navigateToQuiz(type: Int, code: String) {
    this.navigate(QuizRoute(type, code)) {
        launchSingleTop = true
        popUpTo(QuizMenuRoute) {
            inclusive = false
        }
    }
}

fun NavHostController.navigateToDetails(code: String) {
    this.navigate(DetailsRoute(continentCode = code)) {
        launchSingleTop = true
        //popUpTo(DetailsMenuRoute) { inclusive = false }
    }
}