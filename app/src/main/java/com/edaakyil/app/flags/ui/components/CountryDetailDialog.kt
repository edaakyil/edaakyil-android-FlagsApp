package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Devices.PIXEL_XL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.model.CountryCodes
import com.edaakyil.app.flags.model.Names
import com.edaakyil.app.flags.ui.theme.FlagsTheme
import com.edaakyil.app.flags.ui.util.annotatedString
import com.edaakyil.app.flags.ui.util.inlineContent

@Composable
fun CountryDetailDialog(
    country: Country,
    isBookmarked: Boolean,
    onRead: (String) -> Unit,
    onBookmarkedClicked: (String) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Card(
            modifier = modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
            )
        ) {
            Column(
                horizontalAlignment = Alignment.Start
            ) {
                CountryFlagImage(
                    country = country,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 160.dp)
                        .shadow(elevation = 4.dp, clip = false)
                        .clip(RoundedCornerShape(topEnd = 16.dp))
                        //.dropShadow(
                        //    shape = RoundedCornerShape(topEnd = 16.dp),
                        //    shadow = Shadow(radius = 0.dp, spread = 0.5.dp, alpha = 0.15f, offset = DpOffset(x = 0.dp, y = 0.5.dp))
                        //)
                )

                Spacer(modifier = Modifier.height(8.dp))

                BookmarkButton(
                    isMarked = isBookmarked,
                    onIconClicked = { onBookmarkedClicked(country.codes.alpha3) },
                    modifier = Modifier.offset(x = 3.dp, y = 3.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = annotatedString(text = country.names.common, iconId = "volumeIcon", alternateText = "volume"),
                    inlineContent = inlineContent(
                        iconId = "volumeIcon",
                        painter = painterResource(R.drawable.volume_up),
                        iconContentDescription = stringResource(R.string.speech_icon),
                        iconWidth = 24.sp,
                        iconHeight = 24.sp,
                        iconTint = Color(0xFF242127),
                        placeholderVerticalAlign = PlaceholderVerticalAlign.Center,
                    ),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,  // Color(0xFF242127)
                    modifier = Modifier
                        .clickable(role = Role.Tab, onClick = { onRead(country.names.common) })
                        .padding(start = 24.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.clickable(role = Role.Tab, onClick = { onRead(country.capital ?: "") })
                ) {
                    Text(
                        text = country.capital ?: "_",
                        style = MaterialTheme.typography.bodyLarge,
                        fontStyle = FontStyle.Italic,
                        color = Color(0xFF514A55),
                        modifier = Modifier.padding(start = 24.dp)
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

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Preview(device = PIXEL_XL, showSystemUi = true)
@Composable
private fun CountryDetailDialogPreview() {
    val country = Country(
        codes = CountryCodes(alpha2 = "AR", alpha3 = "ARG"),
        names = Names(common = "Argentina", official = "Argentine Republic"),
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
        CountryDetailDialog(
            country = country,
            isBookmarked = false,
            onRead = {},
            onBookmarkedClicked = {},
            onDismissRequest = {}
        )
    }
}