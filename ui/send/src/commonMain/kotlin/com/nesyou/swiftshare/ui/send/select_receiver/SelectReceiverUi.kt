package com.nesyou.swiftshare.ui.send.select_receiver

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.connect
import com.nesyou.swiftshare.common.resources.current
import com.nesyou.swiftshare.common.resources.ensure_bluetooth_and_wifi_enabled
import com.nesyou.swiftshare.common.resources.ic_devices
import com.nesyou.swiftshare.common.resources.ic_phone
import com.nesyou.swiftshare.common.resources.ic_time
import com.nesyou.swiftshare.common.resources.nearby_devices
import com.nesyou.swiftshare.common.resources.searching_for_nearby_devices
import com.nesyou.swiftshare.common.resources.select_receiver
import com.nesyou.swiftshare.ui.navigation.SelectReceiverScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Inject
class SelectReceiverUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is SelectReceiverScreen -> ui<SelectReceiverState> { state, modifier ->
            SelectReceiverUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}

@Composable
fun SelectReceiverUi(state: SelectReceiverState, modifier: Modifier = Modifier) {
    val eventSink = state.eventSink

    Scaffold(
        modifier = modifier,
        topBar = {
            SelectReceiverTopBar(
                onBackClicked = { eventSink(SelectReceiverEvent.PopBackStack) }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 30.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            item { RadarView() }

            item {
                SearchingForOthersText()
            }

            item { ThisDeviceCard() }

            item { NearbyDevicesHeader() }

            items(sampleDevices) { device ->
                NearbyDeviceRow(
                    device = device,
                    onConnect = { }
                )
            }
        }
    }
}

@Composable
private fun SelectReceiverTopBar(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit
) {
    TopAppBar(
        navigationIcon = {
            BackIconButton(onClick = onBackClicked)
        },
        title = {
            Text(stringResource(Res.string.select_receiver))
        },
        modifier = modifier
    )
}


@Composable
private fun SearchingForOthersText() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp, horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(Res.string.searching_for_nearby_devices),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = stringResource(Res.string.ensure_bluetooth_and_wifi_enabled),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 450.dp)
        )
    }
}

enum class SignalStrength(val label: String, val bars: Int) {
    STRONG("Strong signal", 3),
    MEDIUM("Medium signal", 2),
    WEAK("Weak signal", 1),
}

data class NearbyDevice(
    val name: String,
    val signal: SignalStrength,
)

private val sampleDevices = listOf(
    NearbyDevice("MacBook Pro", SignalStrength.STRONG),
    NearbyDevice("Sarah's iPhone", SignalStrength.MEDIUM),
    NearbyDevice("Office-Workstation", SignalStrength.WEAK),
)


private data class RadarBlip(val x: Float, val y: Float, val highlighted: Boolean = false)

private val sampleBlips = listOf(
    RadarBlip(x = 0.55f, y = -0.62f, highlighted = true),
    RadarBlip(x = -0.75f, y = -0.05f),
    RadarBlip(x = -0.35f, y = 0.55f),
)


@Composable
private fun RadarView() {
    val infinite = rememberInfiniteTransition(label = "radar_pulse")
    val pulse by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1500, easing = LinearOutSlowInEasing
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
        label = "pulse",
    )

    val circleColor = MaterialTheme.colorScheme.surfaceDim.copy(0.2F)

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


            sampleBlips.forEach { blip ->
                val blipCenter = Offset(
                    x = center.x + blip.x * radius,
                    y = center.y + blip.y * radius,
                )
                drawCircle(
                    color = Color.Cyan,
                    radius = 5.dp.toPx(),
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

@Composable
private fun ThisDeviceCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.size(44.dp),
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_devices),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Nexus-Alpha (This Device)",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(Modifier.height(2.dp))

                Text(
                    text = "Electric Blue • Active",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                shape = MaterialTheme.shapes.extraSmall,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = stringResource(Res.string.current),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                )
            }
        }
    }
}

@Composable
private fun NearbyDevicesHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(Res.string.nearby_devices),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(6.dp),
            ) {}
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Scanning",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun NearbyDeviceRow(device: NearbyDevice, onConnect: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Spacer(Modifier.width(9.dp))

            Icon(
                painter = painterResource(Res.drawable.ic_time),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .size(26.dp),
            )

            Spacer(Modifier.width(22.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = device.name,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Medium
                )

                Spacer(Modifier.height(2.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    SignalBars(bars = device.signal.bars)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = device.signal.label,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Button(
                onClick = onConnect,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceDim,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            ) {
                Text(
                    text = stringResource(Res.string.connect),
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }
}

@Composable
private fun SignalBars(bars: Int) {
    val activeColor = MaterialTheme.colorScheme.secondary
    val inactiveColor = MaterialTheme.colorScheme.outline

    Row(verticalAlignment = Alignment.Bottom) {
        for (i in 1..3) {
            Box(
                modifier = Modifier
                    .padding(end = 2.dp)
                    .width(3.dp)
                    .height((6 + i * 3).dp)
                    .background(
                        color = if (i <= bars) activeColor else inactiveColor,
                        shape = MaterialTheme.shapes.extraSmall,
                    )
            )
        }
    }
}
