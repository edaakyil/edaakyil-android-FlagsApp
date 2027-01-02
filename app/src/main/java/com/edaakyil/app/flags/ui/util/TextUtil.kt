package com.edaakyil.app.flags.ui.util

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.material3.Icon
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

fun inlineContent(
    iconId: String,
    painter: Painter,
    modifier: Modifier = Modifier,
    iconWidth: TextUnit = 24.sp,
    iconHeight: TextUnit = 24.sp,
    iconTint: Color = Color(0xFF242127),
    iconContentDescription: String? = null,
    placeholderVerticalAlign: PlaceholderVerticalAlign = PlaceholderVerticalAlign.Center,
): Map<String, InlineTextContent> =
    mapOf(
        iconId to InlineTextContent(
            placeholder = Placeholder(
                width = iconWidth,
                height = iconHeight,
                placeholderVerticalAlign = placeholderVerticalAlign
            )
        ) {
            Icon(
                painter = painter,
                contentDescription = iconContentDescription,
                tint = iconTint,
                modifier = modifier.fillMaxSize()
            )
        }
    )

fun annotatedString(
    text: String,
    iconId: String,
    alternateText: String,
): AnnotatedString =
    buildAnnotatedString {
        append(text)
        append(" ")
        appendInlineContent(iconId, "[$alternateText]")
    }