package com.nesyou.swiftshare.ui.send.components

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ic_phone
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

@Composable
internal fun RadarView(
    totalDevices: Int
) {
    val infinite = rememberInfiniteTransition(label = "radar_pulse")
    val pulse by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1900,
                easing = LinearOutSlowInEasing
            ),
            repeatMode = RepeatMode.Restart,
        ),
        label = "pulse",
    )
    val circlePulse by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500),
            repeatMode = RepeatMode.Restart,
        ),
        label = "circlePulse",
    )

    val circleColor = MaterialTheme.colorScheme.surfaceDim.copy(0.2F)
    val blipColor = MaterialTheme.colorScheme.onPrimaryContainer
    val blips = remember { mutableStateListOf<RadarBlip>() }

    LaunchedEffect(totalDevices) {
        delay(200.milliseconds)

        while (totalDevices != blips.size) {
            if (totalDevices > blips.size) {
                blips.add(
                    RadarBlip(
                        color = blipColor.copy(0.5f + Random.nextFloat() * 0.3f),
                        size = 8.dp * (0.5f + Random.nextFloat() * 0.3f)
                    )
                )
            } else {
                blips.removeLast()
            }
        }
    }

    Box(
        modifier = Modifier
            .widthIn(max = 460.dp)
            .padding(horizontal = 30.dp)
            .fillMaxWidth()
            .aspectRatio(1f),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {
            val radius = size.minDimension / 2f
            val center = Offset(size.width / 2f, size.height / 2f)

            rotate(360 * circlePulse) {
                drawCircle(
                    brush = Brush.linearGradient(
                        0F to circleColor.copy(0.1F),
                        0.5F to Color.Transparent,
                    ),
                    radius = radius,
                    center = center
                )
            }

            drawCircle(
                color = circleColor.copy(alpha = (1f - pulse) * 0.35f),
                radius = radius * (0.35f + pulse * 0.65f),
                center = center,
                style = Stroke(width = 2.dp.toPx()),
            )

            drawCircle(
                color = circleColor.copy(alpha = (1f - pulse) * 0.5f),
                radius = radius * (0.1f + pulse * 0.65f),
                center = center,
                style = Stroke(width = 2.dp.toPx()),
            )


            blips.fastForEach { blip ->
                val blipCenter = Offset(
                    x = center.x + blip.x * radius,
                    y = center.y + blip.y * radius,
                )
                drawCircle(
                    color = blip.color,
                    radius = blip.size.toPx(),
                    center = blipCenter,
                )
            }
        }


        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            border = BorderStroke(3.dp, circleColor),
            modifier = Modifier.size(70.dp),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_phone),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(30.dp),
                )
            }
        }
    }
}

private data class RadarBlip(
    val x: Float = randomFloat(),
    val y: Float = randomFloat(),
    val color: Color,
    val size: Dp,
    val highlighted: Boolean = false
)

private fun randomFloat(): Float {
    return if (Random.nextBoolean()) {
        // [-0.65f, -0.2)
        -0.65f + Random.nextFloat() * 0.45f
    } else {
        abRandomFloat()
    }
}

// [0.2, 0.65)
private fun abRandomFloat() = 0.2f + Random.nextFloat() * 0.45f