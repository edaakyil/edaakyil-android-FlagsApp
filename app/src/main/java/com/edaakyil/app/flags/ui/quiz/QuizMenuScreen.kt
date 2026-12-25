package com.edaakyil.app.flags.ui.quiz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.data.imageContinentOnGlobeUri
import com.edaakyil.app.flags.model.Continent
import com.edaakyil.app.flags.ui.components.ShadowedAsyncImage
import com.edaakyil.app.flags.ui.components.ShadowedIcon
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun QuizMenuScreen(
    onStartQuiz: (Int, String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: QuizMenuViewModel = hiltViewModel()
) {
    val quizTypes = listOf("Flags", "Capitals")
    var quizTypeIndex by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = modifier.padding(vertical = 24.dp, horizontal = 32.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            ) {
                ContinentOptionElement(
                    continent = viewModel.currentContinent,
                    onNextButtonClicked = { viewModel.onNextButtonClicked() },
                    onPreviousButtonClicked = { viewModel.onPreviousButtonClicked() },
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                SingleChoiceSegmentedButton(
                    options = quizTypes,
                    selectedIndex = quizTypeIndex,
                    onQuizTypeChanged = { quizTypeIndex = it },
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        
        Button(
            onClick = { onStartQuiz(quizTypeIndex, viewModel.currentContinent.code) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.start_quiz),
                style = MaterialTheme.typography.titleMedium,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun ContinentOptionElement(
    continent: Continent,
    onNextButtonClicked: () -> Unit,
    onPreviousButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = continent.name,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.paddingFromBaseline(bottom = 24.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            IconButton(
                onClick = onPreviousButtonClicked,
                modifier = Modifier.size(36.dp)
            ) {
                ShadowedIcon(
                    painter = painterResource(R.drawable.arrow_back_ios),
                    contentDescription = stringResource(R.string.back)
                )
            }

            ShadowedAsyncImage(
                model = continent.imageContinentOnGlobeUri,
                contentDescription = continent.name,
                modifier = Modifier.weight(1f).height(120.dp)
            )

//            AsyncImage(
//                model = continent.imageContinentOnGlobeUri,
//                contentDescription = continent.name,
//                modifier = Modifier.weight(1f).height(120.dp)
//            )

            IconButton(
                onClick = onNextButtonClicked,
                modifier = Modifier.size(36.dp)
            ) {
                ShadowedIcon(
                    scaleX = -1f,
                    painter = painterResource(R.drawable.arrow_back_ios),
                    contentDescription = stringResource(R.string.forward),
                )
            }
        }
    }
}

@Composable
fun SingleChoiceSegmentedButton(
    options: List<String>,
    selectedIndex: Int,
    onQuizTypeChanged: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    SingleChoiceSegmentedButtonRow(modifier = modifier) {
        options.forEachIndexed { index, label ->
            SegmentedButton(
                selected = index == selectedIndex,
                onClick = { onQuizTypeChanged(index) },
                label = { Text(text = label, style = MaterialTheme.typography.titleMedium) },
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = options.size
                )
            )
        }
    }
}

@Preview
@Composable
private fun QuizMenuScreenPreview() {
    FlagsTheme {
        QuizMenuScreen(
            onStartQuiz = { _, _ -> }
        )
    }
}