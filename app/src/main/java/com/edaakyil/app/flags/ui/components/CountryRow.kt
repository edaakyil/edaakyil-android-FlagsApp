package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.ui.util.annotatedString
import com.edaakyil.app.flags.ui.util.inlineContent

@Composable
fun CountryRow(
    country: Country,
    onImageClicked: () -> Unit,
    onCountryNameRead: () -> Unit,
    onCapitalNameRead: () -> Unit,
    modifier: Modifier = Modifier
) {
    /*val volumeId = "volumeIcon"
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
    )*/

    Row(
        modifier = modifier.fillMaxHeight(),
        verticalAlignment = Alignment.Top
    ) {
        CountryFlagImage(
            country = country,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(104.dp)
                .fillMaxWidth()
                //.dropShadow(
                //    shape = RectangleShape,
                //    shadow = Shadow(radius = 0.dp, spread = 1.dp, alpha = 0.2f, offset = DpOffset(x = 0.1.dp, y = 0.1.dp))
                //)
                .shadow(elevation = 2.dp, clip = false)
                .clip(RectangleShape)
                .clickable(role = Role.Image, onClick = onImageClicked)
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
                text = annotatedString(text = country.names.common, iconId = "volumeIcon", alternateText = "volume"),
                inlineContent = inlineContent(
                    iconId = "volumeIcon",
                    painter = painterResource(R.drawable.volume_up),
                    iconContentDescription = stringResource(R.string.speech_icon),
                    iconWidth = 24.sp,
                    iconHeight = 24.sp,
                    iconTint = Color(0xFF242127),
                    placeholderVerticalAlign = PlaceholderVerticalAlign.Center,
                    modifier= Modifier
                        .clickable(role = Role.Tab, onClick = onCountryNameRead)
                        .padding(bottom = 8.dp)
                ),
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