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
    val showInBottomBar: Boolean = false,
    val isSearchBar: Boolean = false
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

    val Interests = AppDestination(
        route = InterestsRoute,
        routeClass = InterestsRoute::class,
        titleResId = R.string.interests_title,
        iconResId = R.drawable.bookmark,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
    )

    val Info = AppDestination(
        route = InfoRoute,
        routeClass = InfoRoute::class,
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
        showDrawer = true,
        showBottomBar = true,
        isSearchBar = true
    )

    val Settings = AppDestination(
        route = SettingsRoute,
        routeClass = SearchRoute::class,
        titleResId = R.string.settings_title,
        iconResId = R.drawable.settings,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
    )

    val DetailsMenu = AppDestination(
        route = DetailsMenuRoute,
        routeClass = DetailsMenuRoute::class,
        titleResId = R.string.details_menu_title,
        iconResId = R.drawable.list_alt,
        showTopBar = true,
        showDrawer = true,
        showBottomBar = true,
        showInBottomBar = true
    )

    val Details = AppDestination(
        route = null,
        routeClass = DetailsRoute::class,
        titleResId = R.string.details_title,
        showTopBar = false, // It has its own TopAppBar
    )

    val QuizMenu = AppDestination(
        route = QuizMenuRoute,
        routeClass = QuizMenuRoute::class,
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
        Info,
        Interests,
        Search,
        Settings,
        DetailsMenu,
        Details,
        QuizMenu,
        Quiz
    )

    val drawerItems: List<AppDestination> = listOf(
        Home,
        Search,
        Interests,
        DetailsMenu,
        QuizMenu,
        Settings,
        Info,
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
@Serializable data object InfoRoute
@Serializable data object InterestsRoute
@Serializable data object SettingsRoute
@Serializable data object QuizMenuRoute
@Serializable data object DetailsMenuRoute
@Serializable data class SearchRoute(val initialQuery: String? = null)
@Serializable data class QuizRoute(val quizType: Int, val continentCode: String)
@Serializable data class DetailsRoute(val continentCode: String)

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
