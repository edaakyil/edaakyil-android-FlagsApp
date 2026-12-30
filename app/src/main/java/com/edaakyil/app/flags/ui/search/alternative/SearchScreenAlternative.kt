package com.edaakyil.app.flags.ui.search.alternative

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.ui.components.CountryRow
import com.edaakyil.app.flags.ui.components.DetailsDialogElement

@Composable
fun SearchScreenAlternative(
    viewModel: SearchViewModelAlternative,
    modifier: Modifier = Modifier,
    onCountryClicked: (Country) -> Unit = {}
) {
    val query by viewModel.query.collectAsStateWithLifecycle()
    val results by viewModel.results.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()

    var selectedCountry by remember { mutableStateOf<Country?>(null) }

    SearchContent(
        query = query,
        results = results,
        isLoading = isLoading,
        onCountryClick = { country ->
            selectedCountry = country
            onCountryClicked(country)
        },
        modifier = modifier
    )

    selectedCountry?.let { country ->
        DetailsDialogElement(
            country = country,
            onDismissRequest = { selectedCountry = null }
        )
    }
}

@Composable
private fun SearchContent(
    query: String,
    results: List<Country>,
    isLoading: Boolean,
    onCountryClick: (Country) -> Unit,
    modifier: Modifier = Modifier
) {
    val trimmedQuery = query.trim()

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        when {
            isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            trimmedQuery.isEmpty() -> {
                SearchEmptyState(
                    message = stringResource(R.string.search_prompt),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 24.dp)
                )
            }

            results.isEmpty() -> {
                SearchEmptyState(
                    message = stringResource(R.string.search_no_results, trimmedQuery),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 24.dp)
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 12.dp,
                        bottom = 24.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    itemsIndexed(
                        items = results,
                        key = { _, country -> country.codes.alpha3 }
                    ) { index, country ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onCountryClick(country) }
                        ) {
                            CountryRow(
                                country = country,
                                onCountryNameRead = {},
                                onCapitalNameRead = {},
                                onImageClicked = { onCountryClick(country) }
                            )

                            if (index < results.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchEmptyState(
    message: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = message,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
        modifier = modifier
    )
}

/*
@Composable
fun SearchScreen(
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    val searchBarState = rememberSearchBarState()
    val textFieldState = rememberTextFieldState()
    val inputField =
        @Composable {
            SearchBarDefaults.InputField(
                textFieldState = textFieldState,
                searchBarState = searchBarState,
                onSearch = { scope.launch { searchBarState.animateToCollapsed() } },
                placeholder = {
                    Text(modifier = Modifier.clearAndSetSemantics {}, text = "Search")
                },
                leadingIcon = { SearchBarLeadingIcon(searchBarState, scope) },
                trailingIcon = { SearchBarTrailingIcon() },
            )
        }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Search Screen")
    }
}

@Composable
private fun SearchBarLeadingIcon(searchBarState: SearchBarState, scope: CoroutineScope) =
    if (searchBarState.currentValue == SearchBarValue.Expanded) {
        IconButton(onClick = { scope.launch { searchBarState.animateToCollapsed() } }) {
            Icon(
                painter = painterResource(R.drawable.arrow_back),
                contentDescription = stringResource(R.string.back)
            )
        }
    } else {
        Icon(
            painter = painterResource(R.drawable.close),
            contentDescription = stringResource(R.string.search)
        )
    }

@Composable
private fun SearchBarTrailingIcon() =
    IconButton(onClick = { */
/* doSomething() *//*
 }) {
        Icon(
            painter = painterResource(R.drawable.close),
            contentDescription = stringResource(R.string.remove)
        )
    }

@Preview
@Composable
private fun SearchScreenPreview() {
    FlagsTheme {
        SearchScreen()
    }
}*/
