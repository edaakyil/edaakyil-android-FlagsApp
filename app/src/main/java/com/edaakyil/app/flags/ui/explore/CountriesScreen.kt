package com.edaakyil.app.flags.ui.explore

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.model.CountryCodes
import com.edaakyil.app.flags.model.Names
import com.edaakyil.app.flags.ui.components.CountryRow
import com.edaakyil.app.flags.ui.components.CountryDetailDialog
import com.edaakyil.app.flags.ui.theme.FlagsTheme
import com.edaakyil.app.flags.ui.util.AppIcons
import com.edaakyil.app.flags.ui.util.rememberTextToSpeech

@Composable
fun CountriesScreen(
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CountriesViewModel = hiltViewModel()
) {
    val uiState: CountriesUiState by viewModel.uiState.collectAsStateWithLifecycle()
    val scrollBehaviorState = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val tts = rememberTextToSpeech(languageTag = "en")

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.nestedScroll(scrollBehaviorState.nestedScrollConnection),
    ) {
        // Add DetailsTopAppBar to Scaffold
        CountriesScreenTopBar(
            scrollBehavior = scrollBehaviorState,
            continentName = uiState.continentName,
            onNavigateBack = navigateUp
        )

        Spacer(Modifier.height(8.dp))

        CountryColumnList(
            countriesList = uiState.countries,
            onImageClicked = { code -> viewModel.openDetailsDialog(code) },
            onRead = { text -> viewModel.readText(text, tts) },
            modifier = Modifier.weight(1f)
        )

        if (uiState.openDialog) {
            val code = uiState.selectedCountry!!.codes.alpha3
            val isBookmarked = rememberSaveable(code, uiState.bookmarkedCountryCodes) {
                code in uiState.bookmarkedCountryCodes
            }

            CountryDetailDialog(
                isBookmarked = isBookmarked,
                country = uiState.selectedCountry!!,
                onBookmarkedClicked = { viewModel.toggleBookmark(code) },
                onRead = { text -> viewModel.readText(text, tts) },
                onDismissRequest = { viewModel.closeDetailsDialog() }
            )
        }
    }
}

@Composable
private fun CountriesScreenTopBar(
    scrollBehavior: TopAppBarScrollBehavior,
    continentName: String,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(12.dp)

    CenterAlignedTopAppBar(
        title = { Text(text = continentName, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        navigationIcon = {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    painter = rememberVectorPainter(AppIcons.ArrowBack),
                    contentDescription = AppIcons.ArrowBack.name
                )
            }
        },
        scrollBehavior = scrollBehavior,
        //expandedHeight = 96.dp,
        windowInsets = TopAppBarDefaults.windowInsets.add(
            WindowInsets(top = 16.dp)
        ),
        colors = TopAppBarDefaults.topAppBarColors(
            titleContentColor = MaterialTheme.colorScheme.primary,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            //scrolledContainerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)
        ),
        modifier = modifier
            //.bottomShadow(height = 5.dp, color = Color.Black.copy(alpha = 0.2f))
            //.dropShadow(
            //    shape = RectangleShape,
            //    shadow = Shadow(
            //    radius = 0.dp,
            //    spread = 1.dp,
            //    alpha = 0.2f,
            //    offset = DpOffset(x = 0.1.dp, y = 0.8.dp)
            //    )
            //)
            .shadow(
                elevation = 4.dp,
                shape = shape,
                clip = false
            )
            .clip(shape)
    )
}

@Composable
private fun CountryColumnList(
    countriesList: List<Country>,
    onImageClicked: (String) -> Unit,
    onRead: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        contentPadding = PaddingValues(top = 16.dp, bottom = 40.dp, start = 16.dp, end = 16.dp),
        modifier = modifier.fillMaxSize()
    ) {
        itemsIndexed(
            items = countriesList,
            key = { _, country -> country.codes.alpha3 }
        ) { index, country ->
            CountryRow(
                country = country,
                onCountryNameRead = { onRead(country.names.common) },
                onCapitalNameRead = { onRead(country.capital ?: "_") },
                onImageClicked = { onImageClicked(country.codes.alpha3) },
                modifier = Modifier.wrapContentHeight()
            )

            if (index < countriesList.lastIndex) {
                HorizontalDivider(
                    color = Color(0xFFD0C6D2),
                    thickness = 1.dp,
                    modifier = Modifier.padding(vertical = 12.dp)
                )
            }
        }
    }
}

@Preview
@Composable
private fun CountriesCardPreview() {
    val country = Country(
        codes = CountryCodes(alpha2 = "AR", alpha3 = "ARG"),
        names = Names(common = "United States Minor Outlying Islands", official = "Argentine Republic"),
        capital = "Buenos Aires",
        officialLanguage = "Spanish",
        independent = true,
        currency = "ARS",
        totalArea = 2780400.0,
        callingCode = "+54",
        timezone = "UTC-03:00",
        continentCode = "SA",
    )

    FlagsTheme {
        CountryColumnList(
            countriesList = List(5) { country },
            onImageClicked = {},
            onRead = {}
        )
    }
}

/*
@Preview(device = PIXEL_XL)
@Composable
private fun DetailsScreenPreview() {
    FlagsTheme {
        DetailsScreen()
    }
}*/



//Surface(
//    color = Color.Transparent,
//    modifier = Modifier
//        .fillMaxWidth()
//        .bottomShadow(
//            height = 3.dp,
//            color = Color.Black.copy(alpha = 0.1f)
//        )
//) {
//    Text(
//        text = uiState.continentName,
//        style = MaterialTheme.typography.headlineMedium,
//        fontWeight = FontWeight.SemiBold,
//        fontStyle = FontStyle.Italic,
//        textAlign = TextAlign.Center,
//        modifier = Modifier.padding(top = 36.dp, bottom = 24.dp)
//    )
//}