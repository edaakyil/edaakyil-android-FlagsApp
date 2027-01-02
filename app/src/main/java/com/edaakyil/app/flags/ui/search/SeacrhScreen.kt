package com.edaakyil.app.flags.ui.search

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
import androidx.compose.runtime.saveable.rememberSaveable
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
import com.edaakyil.app.flags.ui.components.CountryDetailDialog
import com.edaakyil.app.flags.ui.util.rememberTextToSpeech

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    modifier: Modifier = Modifier,
    onCountryClicked: (Country) -> Unit = {}
) {
    val uiState = viewModel.uiState
    val query by viewModel.query.collectAsStateWithLifecycle()
    var selectedCountry by rememberSaveable { mutableStateOf<Country?>(null) }
    //val bookmarkedCodes by viewModel.bookmarkedCountryCodes.collectAsStateWithLifecycle()
    val tts = rememberTextToSpeech(languageTag = "en")

    val trimmedQuery = query.trim()

    Box(modifier = modifier.fillMaxSize()) {
        when (uiState) {
            is SearchUiState.Idle ->
                SearchEmptyState(
                    message = stringResource(R.string.search_prompt),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 24.dp)
                )
            is SearchUiState.Loading ->
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            is SearchUiState.NotFound ->
                SearchEmptyState(
                    message = stringResource(R.string.search_no_results, trimmedQuery),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 24.dp)
                )
            is SearchUiState.Error ->
                SearchEmptyState(
                    message = stringResource(R.string.error_prompt),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 24.dp)
                )
            is SearchUiState.Success ->
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 16.dp,
                        bottom = 40.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    itemsIndexed(
                        items = uiState.results,
                        key = { _, country -> country.codes.alpha3 }
                    ) { index, country ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onCountryClicked(country) }
                        ) {
                            CountryRow(
                                country = country,
                                onCountryNameRead = {},
                                onCapitalNameRead = {},
                                onImageClicked = {
                                    selectedCountry = country
                                    onCountryClicked(country)
                                }
                            )

                            if (index < uiState.results.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
        }
    }

    selectedCountry?.let { country ->
        CountryDetailDialog(
            isBookmarked = viewModel.isBookmarked(selectedCountry!!.codes.alpha3),
            country = country,
            onBookmarkedClicked = viewModel::toggleBookmark,
            onRead = { text -> viewModel.readText(text, tts) },
            onDismissRequest = { selectedCountry = null }
        )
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