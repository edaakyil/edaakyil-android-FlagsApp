package com.edaakyil.app.flags.ui.components

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

@Composable
fun ShadowedArrowIcon(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    scaleX: Float = 1f,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        Icon(
            painter = painter,
            contentDescription = null,
            tint = Color.Black.copy(alpha = 0.25f),
            modifier = Modifier
                .offset(x = 0.dp, y = 2.dp)
                .graphicsLayer {
                    this.scaleX = scaleX

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        renderEffect = RenderEffect
                            .createBlurEffect(4f, 4f, Shader.TileMode.DECAL)
                            .asComposeRenderEffect()
                    }
                }
        )

        Icon(
            painter = painter,
            contentDescription = contentDescription,
            modifier = Modifier.graphicsLayer {
                this.scaleX = scaleX
            }
        )
    }
}