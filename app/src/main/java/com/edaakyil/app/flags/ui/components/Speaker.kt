package com.edaakyil.app.flags.ui.components

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.edaakyil.app.flags.ui.util.rememberTextToSpeech

@Composable
fun Speaker(
    text: String,
    modifier: Modifier = Modifier,
    languageTag: String = "en",
    utteranceId: String =  "country_capital_utterance",
    content: @Composable (Modifier) -> Unit
) {
    val tts = rememberTextToSpeech(languageTag = languageTag)

    content(
        modifier
            .clickable(
                role = Role.Tab,
                onClick = {
                    tts?.speak(
                        text,
                        TextToSpeech.QUEUE_FLUSH,
                        null,
                        utteranceId
                    )
                }
            )
    )
}