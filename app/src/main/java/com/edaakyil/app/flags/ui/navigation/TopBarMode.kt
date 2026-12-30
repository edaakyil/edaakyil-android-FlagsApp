package com.edaakyil.app.flags.ui.navigation

import androidx.annotation.StringRes

sealed interface TopBarMode {
    data class Title(
        @StringRes val titleResId: Int
    ) : TopBarMode

    data class Search(
        val query: String,
        val onQueryRemove: () -> Unit,
        val onQueryChange: (String) -> Unit,
        val onSearchSubmit: (String) -> Unit,  // onSearch
    ) : TopBarMode
}