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
import com.edaakyil.app.flags.ui.about.AboutDeveloperScreen
import com.edaakyil.app.flags.ui.components.MainChromeScaffold
import com.edaakyil.app.flags.ui.explore.ExploreScreen
import com.edaakyil.app.flags.ui.explore.CountriesScreen
import com.edaakyil.app.flags.ui.home.HomeScreen
import com.edaakyil.app.flags.ui.bookmarks.BookmarksScreen
import com.edaakyil.app.flags.ui.explore.CountryDetailScreen
import com.edaakyil.app.flags.ui.quiz.CapitalQuizScreen
import com.edaakyil.app.flags.ui.quiz.FlagQuizScreen
import com.edaakyil.app.flags.ui.quiz.QuizSetupScreen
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

        composable<DeveloperCardRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.DeveloperCard.titleResId),
                showBottomBar = AppDestinations.DeveloperCard.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                AboutDeveloperScreen(modifier = Modifier.padding(innerPadding))
            }
        }

        composable<BookmarksRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.Bookmarks.titleResId),
                showBottomBar = AppDestinations.Bookmarks.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                BookmarksScreen(
                    onCountryClick = {},
                    modifier = Modifier.padding(innerPadding)
                )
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

        composable<ExploreRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.Explore.titleResId),
                showBottomBar = AppDestinations.Explore.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                ExploreScreen(
                    onContinentClicked = { code -> navController.navigateToCountries(code) },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }

        composable<CountriesRoute> {
            CountriesScreen(navigateUp = { navController.popBackStack() })
        }

        composable<CountryDetailRoute> {
            CountryDetailScreen()
        }

        composable<QuizSetupRoute> {
            MainChromeScaffold(
                currentDestination = currentDestination,
                topBarMode = TopBarMode.Title(AppDestinations.QuizSetup.titleResId),
                showBottomBar = AppDestinations.QuizSetup.showBottomBar,
                onOpenDrawer = onOpenDrawer,
                onNavigate = onNavigateTopLevel
            ) { innerPadding ->
                QuizSetupScreen(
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
                    FlagQuizScreen(
                        onExitQuiz = {
                            //navController.popBackStack(QuizMenuDestination.route, inclusive = false)
                            navController.popBackStack()
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                else ->
                    CapitalQuizScreen(
                        navigateUp = { navController.popBackStack() },
                        modifier = Modifier.fillMaxSize()
                    )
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
        popUpTo(QuizSetupRoute) {
            inclusive = false
        }
    }
}

fun NavHostController.navigateToCountries(code: String) {
    this.navigate(CountriesRoute(continentCode = code)) {
        launchSingleTop = true
        //popUpTo(DetailsMenuRoute) { inclusive = false }
    }
}