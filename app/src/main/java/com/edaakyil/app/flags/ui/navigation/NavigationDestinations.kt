package com.edaakyil.app.flags.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.edaakyil.app.flags.R
import kotlinx.serialization.Serializable
import kotlin.reflect.KClass

data class AppDestination(
    val route: Any?,
    val routeClass: KClass<*>,
    @StringRes val titleResId: Int,
    @DrawableRes val iconResId: Int? = null,
    val showTopBar: Boolean = false,
    val showDrawer: Boolean = false,
    val showBottomBar: Boolean = false,
    val showInBottomBar: Boolean = false
)

object AppDestinations {
    val Home = AppDestination(
        route = HomeRoute,
        routeClass = HomeRoute::class,
        titleResId = R.string.home_title,
        iconResId = R.drawable.home,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
        showInBottomBar = true,
    )

    val Bookmarks = AppDestination(
        route = BookmarksRoute,
        routeClass = BookmarksRoute::class,
        titleResId = R.string.bookmarks_title,
        iconResId = R.drawable.bookmark,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
    )

    val DeveloperCard = AppDestination(
        route = DeveloperCardRoute,
        routeClass = DeveloperCardRoute::class,
        titleResId = R.string.info_title,
        iconResId = R.drawable.info,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true
    )

    val Search = AppDestination(
        route = SearchRoute(),
        routeClass = SearchRoute::class,
        titleResId = R.string.search_title,
        iconResId = R.drawable.search,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
        showInBottomBar = true,
    )

    val Settings = AppDestination(
        route = SettingsRoute,
        routeClass = SettingsRoute::class,
        titleResId = R.string.settings_title,
        iconResId = R.drawable.settings,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
    )

    val Explore = AppDestination(
        route = ExploreRoute,
        routeClass = ExploreRoute::class,
        titleResId = R.string.explore_title,
        iconResId = R.drawable.list_alt,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
        showInBottomBar = true
    )

    val Countries = AppDestination(
        route = null,
        routeClass = CountriesRoute::class,
        titleResId = R.string.countries_title,
        showTopBar = false, // It has its own TopAppBar
    )

    val CountryDetail = AppDestination(
        route = null,
        routeClass = CountryDetailRoute::class,
        titleResId = R.string.countries_title,
        showTopBar = false,
    )

    val QuizSetup = AppDestination(
        route = QuizSetupRoute,
        routeClass = QuizSetupRoute::class,
        titleResId = R.string.quiz_menu_title,
        iconResId = R.drawable.quiz,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
        showInBottomBar = true
    )

    val Quiz = AppDestination(
        route = null,
        routeClass = QuizRoute::class,
        titleResId = R.string.quiz_title,
        showTopBar = false
    )

    val all: List<AppDestination> = listOf(
        Home,
        DeveloperCard,
        Bookmarks,
        Search,
        Settings,
        Explore,
        Countries,
        CountryDetail,
        QuizSetup,
        Quiz
    )

    val drawerItems: List<AppDestination> = listOf(
        Home,
        Search,
        Bookmarks,
        Explore,
        QuizSetup,
        Settings,
        DeveloperCard,
    )

    /*val drawerItems: List<AppDestination>
        get() = all.filter { it.route != null }*/

    val bottomBarItems: List<AppDestination>
        get() = all.filter { it.showInBottomBar && it.route != null }

    fun fromDestination(destination: NavDestination?): AppDestination =
        if (destination == null)
            Home
        else
            all.firstOrNull { appDest -> destination.hasRoute(appDest.routeClass) } ?: Home
}

@Serializable data object HomeRoute
@Serializable data object DeveloperCardRoute
@Serializable data object BookmarksRoute
@Serializable data object SettingsRoute
@Serializable data object QuizSetupRoute
@Serializable data object ExploreRoute
@Serializable data class SearchRoute(val initialQuery: String? = null)
@Serializable data class QuizRoute(val quizType: Int, val continentCode: String)
@Serializable data class CountriesRoute(val continentCode: String)
@Serializable data class CountryDetailRoute(val countryCode: String)

/*
interface NavigationDestination {
    val route: String
    val titleResId: Int
    val iconResId: Int?
        get() = null
}

@Serializable
data object HomeDestination : NavigationDestination {
    override val route = "home"
    override val titleResId = R.string.home_title
    override val iconResId = R.drawable.home
}

@Serializable
data object SearchDestination : NavigationDestination {
    override val route = "search"
    override val titleResId = R.string.search_title
    override val iconResId = R.drawable.search
}

@Serializable
data object SettingsDestination : NavigationDestination {
    override val route = "settings"
    override val titleResId = R.string.settings_title
    override val iconResId = R.drawable.settings
}

@Serializable
data object InfoDestination : NavigationDestination {
    override val route = "info"
    override val titleResId = R.string.info_title
    override val iconResId = R.drawable.info
}

@Serializable
data object QuizMenuDestination : NavigationDestination {
    override val route = "quizMenu"
    override val titleResId = R.string.quiz_menu_title
    override val iconResId = R.drawable.quiz
}

@Serializable
data object QuizDestination : NavigationDestination {
    override val route = "quiz"
    override val titleResId = R.string.quiz_title
    const val quizTypeArg = "quiz_type"
    const val continentCodeArg = "continent_code"
    val routeWithArgs = "$route/{$quizTypeArg}/{$continentCodeArg}"
    val arguments = listOf(
        navArgument(quizTypeArg) { type = NavType.IntType },
        navArgument(continentCodeArg) { type = NavType.StringType },
    )
    val deepLinks = listOf(
        navDeepLink { uriPattern = "flags://$route/{$quizTypeArg}/{$continentCodeArg}" }
    )
}

@Serializable
data object DetailsMenuDestination : NavigationDestination {
    override val route = "detailsMenu"
    override val titleResId = R.string.interests_title
    override val iconResId = R.drawable.list_alt
}

@Serializable
data object DetailsDestination : NavigationDestination {
    override val route = "details"
    override val titleResId = R.string.details_title
    const val continentCodeArg = "continent_code"
    val routeWithArgs = "$route/{$continentCodeArg}"
    val arguments = listOf(
        navArgument(continentCodeArg) { type = NavType.StringType }
    )
    val deepLinks = listOf(
        navDeepLink { uriPattern = "flags://$route/{$continentCodeArg}" }
    )
}*/
