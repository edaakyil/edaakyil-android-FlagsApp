package com.edaakyil.app.flags.ui.details

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices.PIXEL_XL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.data.ContinentsData
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.ui.theme.FlagsTheme
import com.edaakyil.app.flags.ui.theme.bottomShadow
import com.edaakyil.app.flags.ui.util.rememberTextToSpeech

@Composable
fun DetailsScreen(
    continentIndex: Int,
    modifier: Modifier = Modifier
) {
    val continent = ContinentsData.continentsList[continentIndex]
    val countries = continent.countries.toList()
    var openDetailsDialog by rememberSaveable { mutableStateOf(false) }
    var selectedCountryIndex by rememberSaveable { mutableIntStateOf(0) }
    val tts = rememberTextToSpeech(languageTag = "en")

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = Color.Transparent,
            modifier = Modifier
                .fillMaxWidth()
                .bottomShadow(
                    height = 3.dp,
                    color = Color.Black.copy(alpha = 0.1f)
                )
        ) {
            Text(
                text = continent.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 36.dp, bottom = 24.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        DetailsList(
            countriesList = countries,
            onImageClicked = { index ->
                selectedCountryIndex = index
                openDetailsDialog = !openDetailsDialog
            },
            onCountryNameRead = { text ->
                tts?.speak(
                    text,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    text
                )
            },
            onCapitalNameRead = { text ->
                tts?.speak(
                    text,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    text
                )
            },
            modifier = Modifier.weight(1f)
        )

        if (openDetailsDialog) {
            DetailsDialogElement(
                country = countries[selectedCountryIndex],
                onDismissRequest = { openDetailsDialog = false }
            )
        }
    }
}

@Composable
fun DetailsList(
    countriesList: List<Country>,
    onImageClicked: (Int) -> Unit,
    onCountryNameRead: (String) -> Unit,
    onCapitalNameRead: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        //verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.fillMaxSize()
    ) {
        itemsIndexed(countriesList) { index, country ->
            CountryDetailsCard(
                country = country,
                onCountryNameRead = { onCountryNameRead(country.nameCommon) },
                onCapitalNameRead = { onCapitalNameRead(country.capital ?: "_") },
                onImageClicked = { onImageClicked(index) },
                modifier = Modifier.wrapContentHeight()
            )

            if (index < countriesList.lastIndex) {
                HorizontalDivider(
                    color = Color(0xFFD0C6D2),
                    thickness = 1.dp
                )
            }
        }
    }
}

@Composable
private fun CountryDetailsCard(
    country: Country,
    onImageClicked: () -> Unit,
    onCountryNameRead: () -> Unit,
    onCapitalNameRead: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxHeight(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(country.flagIconResId ?: R.drawable.broken_image),
            contentDescription = country.nameCommon,
            modifier = Modifier
                .size(80.dp)
                .clickable(
                    role = Role.Image,
                    onClick = onImageClicked
                )
        )

        Spacer(Modifier.width(24.dp))

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .padding(all = 4.dp)
                    .clickable(
                        role = Role.Tab,
                        onClick = onCountryNameRead
                    )
            ) {
                Text(
                    text = country.nameCommon,
                    style = MaterialTheme.typography.headlineSmall,
                    //fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF242127)
                )

                Icon(
                    painter = painterResource(R.drawable.volume_up),
                    contentDescription = stringResource(R.string.speech_icon)
                )
            }

            //Spacer(modifier = Modifier.height(4.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .padding(all = 4.dp)
                    .clickable(
                        role = Role.Tab,
                        onClick = onCapitalNameRead
                    )
            ) {
                Text(
                    text = stringResource(R.string.capital, country.capital ?: "_"),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF514A55)
                )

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

@Preview(device = PIXEL_XL)
@Composable
private fun DetailsScreenPreview() {
    FlagsTheme {
        DetailsScreen(continentIndex = 2)
    }
}