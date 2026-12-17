package com.edaakyil.app.flags.ui.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.data.flagUri
import com.edaakyil.app.flags.ui.components.QuizButtonGroup
import com.edaakyil.app.flags.ui.components.StarButton
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun FlagsQuizScreen(
    modifier: Modifier = Modifier,
    viewModel: FlagsQuizViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    //val options = CountriesData.southAmericaCountries.take(4).map { it.name }
    //val (selectedOption, onOptionSelected) = rememberSaveable { mutableStateOf(options[0]) }

    Column(
        modifier = modifier
            .statusBarsPadding()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
    ) {
        Spacer(Modifier.height(48.dp))

        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.game_score, uiState.score),
                    style = MaterialTheme.typography.titleLarge
                )

                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(R.drawable.exit),
                        contentDescription = stringResource(R.string.exit)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            QuestionCard(
                flagCount = uiState.currentFlagCount,
                isStarted = false,
                flagUri = uiState.currentCountry.flagUri,
                onStarIconClicked = {},
            )

            Spacer(Modifier.height(32.dp))

            OptionsGroup(
                options = uiState.currentOptions,
                selectedOptionIndex = viewModel.userGuess,
                onOptionSelected = { viewModel.updateUserGuess(it) },
                modifier = Modifier.align(Alignment.Start)
            )
        }

        QuizButtonGroup(
            onSkipButtonClicked = { viewModel.skipFlag() },
            onSubmitButtonClicked = { viewModel.checkUserGuess() },
            modifier = Modifier.padding(bottom = 32.dp)
        )
    }
}

@Composable
private fun QuestionCard(
    flagCount: Int,
    flagUri: String,
    isStarted: Boolean,
    onStarIconClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(
            modifier = Modifier.padding(all = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StarButton(
                    isStarted = isStarted,
                    onStarIconClicked = onStarIconClicked,
                    modifier = Modifier.size(32.dp)
                )

                Text(
                    text = stringResource(R.string.game_count, flagCount),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.medium)
                        .background(MaterialTheme.colorScheme.surfaceTint)
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        //.align(Alignment.End)
                )
            }

            AsyncImage(
                model = flagUri,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp, horizontal = 24.dp)
                    //.shadow(elevation = 2.dp)
            )

            Text(
                text = "Which country does this flag belong to?",
                fontSize = 17.sp
            )
        }
    }
}

@Composable
private fun OptionsGroup(
    options: List<String>,
    selectedOptionIndex: Int?,
    onOptionSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val labels = listOf('A', 'B', 'C', 'D')
    //val op = listOf('A', 'B', 'C', 'D').zip(options).toMap()

    Column(modifier = modifier.selectableGroup()) {
        options.forEachIndexed { index, option ->
            OptionButton(
                text = option,
                label = "${labels[index]}.",
                isSelected = index == selectedOptionIndex,
                onOptionSelected= { onOptionSelected(index) }
            )
        }
    }
}

@Composable
private fun OptionButton(
    text: String,
    label: String,
    isSelected: Boolean,
    onOptionSelected: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(48.dp)
            .padding(horizontal = 16.dp)
            .selectable(
                selected = isSelected,
                onClick = onOptionSelected,
                role = Role.RadioButton
            )
    ) {
        if (isSelected) {
            RadioButton(
                selected = isSelected,
                onClick = null,
                modifier = Modifier.width(24.dp)
            )
        } else {
            Text(
                text = label,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.width(24.dp)
            )
        }

        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(start = 16.dp)
        )
    }
}

@Preview
@Composable
private fun FlagsQuizScreenPreview() {
    FlagsTheme {
        FlagsQuizScreen()
    }
}