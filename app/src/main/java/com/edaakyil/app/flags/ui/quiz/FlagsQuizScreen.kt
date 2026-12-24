package com.edaakyil.app.flags.ui.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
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
import androidx.compose.ui.draw.shadow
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
import com.edaakyil.app.flags.ui.components.StarButton
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun FlagsQuizScreen(
    onExitQuiz: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FlagsQuizViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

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

                IconButton(onClick = onExitQuiz) {
                    Icon(
                        painter = painterResource(R.drawable.exit),
                        contentDescription = stringResource(R.string.exit),
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            QuestionCard(
                flagUri = uiState.currentCountry.flagUri,
                totalQuestionCount = uiState.totalQuestionCount,
                currentQuestionNumber = uiState.currentQuestionNumber,
                isStarted = false,
                onStarIconClicked = {}
            )

            Spacer(Modifier.height(32.dp))

            OptionsGroup(
                options = uiState.currentOptions,
                selectedOptionIndex = viewModel.userSelectedOptionIndex,
                onOptionSelected = { viewModel.updateUserAnswer(it) },
                modifier = Modifier.align(Alignment.Start)
            )
        }

        QuizControlButtons(
            isAnswerWrong = uiState.isAnswerWrong,
            onSkipButtonClicked = { viewModel.skipFlag() },
            onSubmitButtonClicked = { viewModel.checkUserGuess() },
            onNextButtonClicked = { viewModel.continueToNextQuestion() },
            modifier = Modifier.padding(bottom = 32.dp)
        )

        if (uiState.isGameOver) {
            QuizFinalScoreDialog(
                score = uiState.score,
                onExitQuiz = onExitQuiz,
                onRestartQuiz = { viewModel.resetQuiz() }
            )
        }
    }
}

@Composable
private fun QuestionCard(
    flagUri: String,
    totalQuestionCount: Int,
    currentQuestionNumber: Int,
    isStarted: Boolean,
    onStarIconClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, bottom = 24.dp, top = 16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StarButton(
                    iconSize = 30.dp,
                    isStarted = isStarted,
                    onStarIconClicked = onStarIconClicked,
                )

                Text(
                    text = "$currentQuestionNumber / $totalQuestionCount",
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 18.sp,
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
                modifier = Modifier
                    .height(172.dp)
                    .fillMaxSize()
                    .wrapContentSize()
                    .shadow(elevation = 2.dp)
                    .padding(bottom = 4.dp)
            )

            Text(
                text = "Which country does this flag belong to?",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                fontSize = 17.sp,
                maxLines = 1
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

    Column(
        modifier = modifier.selectableGroup()
    ) {
        options.forEachIndexed { index, option ->
            OptionButton(
                text = option,
                label = "${labels[index]}.",
                isSelected = index == selectedOptionIndex,
                onOptionSelected = { onOptionSelected(index) }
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
            .heightIn(40.dp)
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .selectable(
                selected = isSelected,
                onClick = onOptionSelected,
                role = Role.RadioButton
            )
    ) {
        if (isSelected) {
            RadioButton(
                selected = true,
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
            fontSize = 20.sp,
            modifier = Modifier.padding(start = 16.dp)
        )
    }
}

@Preview
@Composable
private fun FlagsQuizScreenPreview() {
    FlagsTheme {
        FlagsQuizScreen(onExitQuiz = {})
    }
}