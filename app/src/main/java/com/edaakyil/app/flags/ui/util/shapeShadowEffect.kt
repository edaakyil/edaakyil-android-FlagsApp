package com.edaakyil.app.flags.ui.util

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.shapeShadowEffect(
    offsetX: Dp = 0.dp,
    offsetY: Dp = 2.dp,
    blurRadius: Dp = 3.dp
): Modifier = this.graphicsLayer {
    translationX = offsetX.toPx()
    translationY = offsetY.toPx()
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && blurRadius > 0.dp) {
        renderEffect = RenderEffect
            .createBlurEffect(blurRadius.toPx(), blurRadius.toPx(), Shader.TileMode.DECAL)
            .asComposeRenderEffect()
    }
}