package com.edaakyil.app.flags.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.ui.theme.FlagsTheme
import com.edaakyil.app.flags.ui.theme.pattaya

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.greeting_message),
            fontFamily = pattaya,
            //fontStyle = FontStyle.Italic,
            fontSize = 32.sp,
            //style = MaterialTheme.typography.headlineLargeEmphasized,
            modifier = Modifier.paddingFromBaseline(bottom = 48.dp, top = 56.dp)
        )

        HorizontalDivider()
        Text("Your Score & Progress")
        HorizontalDivider()
        Text("List of Continents")
        //ContinentsCardsRow()
        HorizontalDivider()
        Text("List of Countries")
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    FlagsTheme {
        HomeScreen()
    }
}