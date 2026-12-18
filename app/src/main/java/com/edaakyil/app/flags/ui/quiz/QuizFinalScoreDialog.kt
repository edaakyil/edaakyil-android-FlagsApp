package com.edaakyil.app.flags.ui.quiz

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.edaakyil.app.flags.R

@Composable
fun QuizFinalScoreDialog(
    score: Int,
    onExitQuiz: () -> Unit,
    onRestartQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    AlertDialog(
        onDismissRequest = {},
        title = { Text(text = stringResource(R.string.congratulations)) },
        text = { Text(text = stringResource(R.string.you_scored, score)) },
        dismissButton = {
            TextButton(onClick = onExitQuiz) {
                Text(text = stringResource(R.string.exit))
            }
        },
        confirmButton = {
            TextButton(onClick = onRestartQuiz) {
                Text(text = stringResource(R.string.try_again))
            }
        },
        modifier = modifier
    )
}