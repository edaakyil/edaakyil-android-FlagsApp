package com.edaakyil.app.flags.ui.details

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.data.flagUri
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.model.CountryCodes
import com.edaakyil.app.flags.model.Names
import com.edaakyil.app.flags.ui.theme.FlagsTheme
import com.edaakyil.app.flags.ui.util.AppIcons
import com.edaakyil.app.flags.ui.util.rememberTextToSpeech

@Composable
fun DetailsScreen(
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailsViewModel = hiltViewModel()
) {
    val uiState: DetailsUiState by viewModel.uiState.collectAsStateWithLifecycle()
    val scrollBehaviorState = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val tts = rememberTextToSpeech(languageTag = "en")

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.nestedScroll(scrollBehaviorState.nestedScrollConnection),
    ) {
        // Add DetailsTopAppBar to Scaffold
        DetailsTopAppBar(
            scrollBehavior = scrollBehaviorState,
            continentName = uiState.continentName,
            onNavigateBack = navigateUp
        )

        Spacer(Modifier.height(8.dp))

        CountryColumnList(
            countriesList = uiState.countries,
            onImageClicked = { code -> viewModel.openDetailsDialog(code) },
            onRead = { text ->
                tts?.speak(
                    text,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    text
                )
            },
            modifier = Modifier.weight(1f)
        )

        if (uiState.openDialog) {
            DetailsDialogElement(
                country = uiState.selectedCountry!!,
                onDismissRequest = { viewModel.closeDetailsDialog() }
            )
        }
    }
}

@Composable
private fun DetailsTopAppBar(
    scrollBehavior: TopAppBarScrollBehavior,
    continentName: String,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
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
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        ),
        modifier = modifier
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
        itemsIndexed(countriesList) { index, country ->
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
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun CountryRow(
    country: Country,
    onImageClicked: () -> Unit,
    onCountryNameRead: () -> Unit,
    onCapitalNameRead: () -> Unit,
    modifier: Modifier = Modifier
) {
    val volumeId = "volumeIcon"
    val countryTitle = buildAnnotatedString {
        append(country.names.common)
        append(" ")
        appendInlineContent(volumeId, "[volume]")
    }

    val inlineContent = mapOf(
        volumeId to InlineTextContent(
            placeholder = Placeholder(
                width = 24.sp,
                height = 24.sp,
                placeholderVerticalAlign = PlaceholderVerticalAlign.Center
            )
        ) {
            Icon(
                painter = painterResource(R.drawable.volume_up),
                contentDescription = stringResource(R.string.speech_icon),
                tint = Color(0xFF242127),
                modifier = Modifier.fillMaxSize()
            )

            //Icon(
            //    painter = painterResource(R.drawable.volume_up),
            //    contentDescription = stringResource(R.string.speech_icon),
            //    modifier = Modifier.size(28.dp)
            //)
        }
    )

    Row(
        modifier = modifier.fillMaxHeight(),
        verticalAlignment = Alignment.Top
    ) {
        AsyncImage(
            model = country.flagUri,
            contentDescription = country.names.common,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(104.dp)
                //.fillMaxWidth()
                .clickable(role = Role.Image, onClick = onImageClicked)
                //.shadow(elevation = 2.dp)
        )

        Spacer(Modifier.width(16.dp))

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            /*FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .clickable(role = Role.Tab, onClick = onCountryNameRead)
                    .padding(bottom = 8.dp)
            ) {
                Text(
                    text = country.names.common,
                    style = MaterialTheme.typography.headlineSmall,
                    fontSize = 20.sp,
                    lineHeight = 28.sp,
                    maxLines = 2,
                    //fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF242127),
                )

                Icon(
                    painter = painterResource(R.drawable.volume_up),
                    contentDescription = stringResource(R.string.speech_icon),
                    modifier = Modifier.size(28.dp)
                )
            }*/

            Text(
                text = countryTitle,
                inlineContent = inlineContent,
                style = MaterialTheme.typography.headlineSmall,
                fontSize = 20.sp,
                lineHeight = 28.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = Color(0xFF242127),
                modifier = Modifier
                    .clickable(role = Role.Tab, onClick = onCountryNameRead)
                    .padding(bottom = 8.dp)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.clickable(role = Role.Tab, onClick = onCapitalNameRead)
            ) {
                Text(
                    text = stringResource(R.string.capital, country.capital ?: "_"),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF514A55)
                )

                if (!country.capital.isNullOrEmpty()) {
                    Icon(
                        painter = painterResource(R.drawable.volume_up),
                        contentDescription = stringResource(R.string.speech_icon),
                        tint = Color(0xFF514A55),
                        modifier = Modifier.size(16.dp)
                        //.animateIcon()
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun CountryDetailsCardPreview() {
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