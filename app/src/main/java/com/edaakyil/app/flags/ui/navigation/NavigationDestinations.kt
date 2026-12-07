package com.edaakyil.app.flags.ui.navigation

import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.edaakyil.app.flags.R

//object MainDestination {
//    const val HOME_ROUTE = "home"
//    const val QUIZ_ROUTE = "quiz"
//    const val QUIZ_MENU_ROUTE = "quizMenu"
//    const val FLAGS_QUIZ_ROUTE = "flagsQuiz"
//    const val CAPITALS_QUIZ_ROUTE = "capitalsQuiz"
//    const val INTERESTS_ROUTE = "interests"
//    const val DETAILS_ROUTE = "details"
//    const val SETTINGS_ROUTE = "settings"
//    const val ABOUT_ME_ROUTE = "aboutMe"
//}

val bottomBarNavigationDestinations = listOf(
    HomeDestination,
    InterestsDestination,
    QuizMenuDestination
)

val destinations = listOf(
    HomeDestination,
    InterestsDestination,
    SearchDestination,
    QuizMenuDestination,
    SettingsDestination
)

interface NavigationDestination {
    val route: String
    val titleResId: Int
    val iconResId: Int?
        get() = null
}

data object HomeDestination : NavigationDestination {
    override val route = "home"
    override val titleResId = R.string.home_title
    override val iconResId = R.drawable.home
}

data object InterestsDestination : NavigationDestination {
    override val route = "interests"
    override val titleResId = R.string.interests_title
    override val iconResId = R.drawable.list_alt
}

data object SearchDestination : NavigationDestination {
    override val route = "search"
    override val titleResId = R.string.search_title
    override val iconResId = R.drawable.search
}

data object SettingsDestination : NavigationDestination {
    override val route = "settings"
    override val titleResId = R.string.settings_title
    override val iconResId = R.drawable.settings
}

data object InfoDestination : NavigationDestination {
    override val route = "info"
    override val titleResId = R.string.info_title
    override val iconResId = R.drawable.info
}

data object QuizMenuDestination : NavigationDestination {
    override val route = "quizMenu"
    override val titleResId = R.string.quiz_menu_title
    override val iconResId = R.drawable.quiz
}

data object QuizDestination : NavigationDestination {
    override val route = "quiz"
    override val titleResId = R.string.quiz_title
    const val quizTypeArg = "quiz_type"
    const val continentTypeArg = "continent_type"
    val routeWithArgs = "$route/{$quizTypeArg}/{$continentTypeArg}"
    val arguments = listOf(
        navArgument(quizTypeArg) { type = NavType.IntType },
        navArgument(continentTypeArg) { type = NavType.IntType },
    )
    val deepLinks = listOf(
        navDeepLink { uriPattern = "flags://$route/{$quizTypeArg}/{$continentTypeArg}" }
    )
}

data object DetailsDestination : NavigationDestination {
    override val route = "details"
    override val titleResId = R.string.details_title
    const val continentIndexArg = "continent_index"
    val routeWithArgs = "$route/{$continentIndexArg}"
    val arguments = listOf(
        navArgument(continentIndexArg) { type = NavType.IntType }
    )
    val deepLinks = listOf(
        navDeepLink { uriPattern = "flags://$route/{$continentIndexArg}" }
    )
}