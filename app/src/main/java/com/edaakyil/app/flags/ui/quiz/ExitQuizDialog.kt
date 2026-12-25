package com.edaakyil.app.flags.ui.quiz

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.edaakyil.app.flags.R

@Composable
fun ExitQuizDialog(
    onCancel: () -> Unit,
    onExitQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    AlertDialog(
        title = { Text(text = stringResource(R.string.exit_quiz)) },
        text = { Text(text = stringResource(R.string.exit_quiz_message)) },
        onDismissRequest = onCancel,
        dismissButton = {
            TextButton(onClick = onCancel) {
                Text(text = stringResource(R.string.cancel))
            }
        },
        confirmButton = {
            TextButton(onClick = onExitQuiz) {
                Text(text = stringResource(R.string.exit))
            }
        },
        modifier = modifier
    )
}