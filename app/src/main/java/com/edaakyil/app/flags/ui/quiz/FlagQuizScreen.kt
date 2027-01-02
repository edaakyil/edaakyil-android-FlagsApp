package com.edaakyil.app.flags.ui.quiz

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.model.flagUri
import com.edaakyil.app.flags.ui.components.BookmarkButton
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun FlagQuizScreen(
    onExitQuiz: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FlagQuizViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .safeDrawingPadding()
            .padding(horizontal = 24.dp)
    ) {
        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.game_score, uiState.score),
                style = MaterialTheme.typography.titleLarge
            )

            IconButton(onClick = { viewModel.dismissExitQuizDialog(true) }) {
                Icon(
                    painter = painterResource(R.drawable.exit_line_regular),
                    contentDescription = stringResource(R.string.exit),
                    modifier = Modifier.size(30.dp)
                )
            }
        }

        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.errorMessage != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = uiState.errorMessage.orEmpty(),
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center
                        )
                        Button(onClick = { viewModel.resetQuiz() }) {
                            Text(stringResource(R.string.try_again))
                        }
                    }
                }
            }

            uiState.currentCountry != null -> {
                val currentCountry = requireNotNull(uiState.currentCountry)
                val currentCountryCode = currentCountry.codes.alpha3
                //val isBookmarked = rememberSaveable(currentCountryCode, uiState.bookmarkedCountryCodes) {
                //    currentCountryCode in uiState.bookmarkedCountryCodes
                //}

                Column(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    QuestionCard(
                        flagUri = currentCountry.flagUri,
                        totalQuestionCount = uiState.totalQuestionCount,
                        currentQuestionNumber = uiState.currentQuestionNumber,
                        isBookmarked = viewModel.isBookmarked(currentCountryCode),
                        onBookmarkClicked = { viewModel.toggleBookmark(currentCountryCode) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f, fill = false)
                    )

                    OptionsGroup(
                        options = uiState.currentOptions,
                        enabled = uiState.isAnswerWrong != false,
                        selectedOptionIndex = uiState.userSelectedOptionIndex,
                        onOptionSelected = { viewModel.updateUserAnswer(it) },
                        modifier = Modifier
                            .align(Alignment.Start)
                            .padding(top = 4.dp)
                    )
                }

                Box(
                    contentAlignment = Alignment.CenterStart,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 32.dp)
                ) {
                    AnimatedContent(
                        label = "AnswerFeedbackAnimation",
                        targetState = uiState.isAnswerWrong,
                        transitionSpec = {
                            (fadeIn(animationSpec = tween(220)) +
                                    slideInVertically(animationSpec = tween(220)) { height -> height / 3 })
                                .togetherWith(
                                    fadeOut(animationSpec = tween(160)) +
                                            slideOutVertically(animationSpec = tween(160)) { height -> -height / 4 }
                                )
                        }
                    ) { isAnswerWrong ->
                        when (isAnswerWrong) {
                            true -> Text(
                                text = "Wrong answer",
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                style = MaterialTheme.typography.bodyLarge,
                                fontSize = 18.sp,
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .fillMaxWidth()
                                    .wrapContentSize()
                                    .clip(MaterialTheme.shapes.medium)
                                    .border(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.error.copy(alpha = 0.35f),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .background(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
                                    )
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                            )

                            false -> Text(
                                text = "You got it. Go to next question.",
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                style = MaterialTheme.typography.bodyLarge,
                                fontSize = 18.sp,
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .fillMaxWidth()
                                    .wrapContentSize()
                                    .clip(MaterialTheme.shapes.medium)
                                    .border(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .background(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                                    )
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                            )

                            null -> Spacer(Modifier.height(32.dp))
                        }
                    }
                }

                QuizControlButtons(
                    enabled = uiState.isSubmitMessageEnabled,
                    isAnswerWrong = uiState.isAnswerWrong,
                    onSkipButtonClicked = { viewModel.skipFlag() },
                    onSubmitButtonClicked = { viewModel.checkUserGuess() },
                    modifier = Modifier.padding(bottom = 24.dp)
                )
            }
        }

        if (uiState.isGameOver) {
            QuizFinalScoreDialog(
                score = uiState.score,
                onExitQuiz = onExitQuiz,
                onRestartQuiz = { viewModel.resetQuiz() }
            )
        }

        if (uiState.isQuizEnded) {
            ExitQuizDialog(
                onCancel = { viewModel.dismissExitQuizDialog(false) },
                onExitQuiz = onExitQuiz
            )
        }
    }
}

@Composable
private fun QuestionCard(
    flagUri: String,
    totalQuestionCount: Int,
    currentQuestionNumber: Int,
    isBookmarked: Boolean,
    onBookmarkClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Card(
                modifier = modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth().padding(end = 12.dp, start = 4.dp)
                ) {
                    BookmarkButton(
                        iconSize = 30.dp,
                        isMarked = isBookmarked,
                        onIconClicked = onBookmarkClicked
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
                    )
                }
            }

            AsyncImage(
                model = flagUri,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(172.dp)
                    .fillMaxSize()
                    .wrapContentSize()
                    .padding(horizontal = 12.dp, vertical = 4.dp)
                    .dropShadow(
                        shape = RectangleShape,
                        shadow = Shadow(
                            radius = 0.dp,
                            spread = 1.dp,
                            alpha = 0.15f,
                            offset = DpOffset(x = 0.1.dp, y = 0.5.dp)
                        )
                    )
            )

            Text(
                text = "Which country does this flag belong to?",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                fontSize = 17.sp,
                maxLines = 1,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

@Composable
private fun OptionsGroup(
    enabled: Boolean,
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
            val labelText = labels.getOrNull(index)?.let { "$it." } ?: "${index + 1}."
            OptionButton(
                text = option,
                label = labelText,
                enabled = enabled,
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
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(40.dp)
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .selectable(
                enabled = enabled,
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
private fun FlagQuizScreenPreview() {
    FlagsTheme {
        FlagQuizScreen(onExitQuiz = {})
    }
}