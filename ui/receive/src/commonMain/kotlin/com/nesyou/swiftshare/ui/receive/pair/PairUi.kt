package com.nesyou.swiftshare.ui.receive.pair

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.connect
import com.nesyou.swiftshare.common.resources.device_code_upercase
import com.nesyou.swiftshare.common.resources.device_visibility
import com.nesyou.swiftshare.common.resources.ic_copy
import com.nesyou.swiftshare.common.resources.ic_devices
import com.nesyou.swiftshare.common.resources.ic_wifi
import com.nesyou.swiftshare.common.resources.network
import com.nesyou.swiftshare.common.resources.visible_as
import com.nesyou.swiftshare.data.core.utils.deviceName
import com.nesyou.swiftshare.ui.navigation.PairScreen
import com.nesyou.swiftshare.ui.receive.components.PairTopHeaderText
import com.nesyou.swiftshare.ui.receive.components.QRCode
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Inject
class PairUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is PairScreen -> ui<PairState> { state, modifier ->
            PairUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}

@Composable
fun PairUi(state: PairState, modifier: Modifier = Modifier) {
    val eventSink = state.eventSink
    val deviceName = remember(::deviceName)

    Scaffold(
        modifier = modifier,
        topBar = {
            PairTopBar(
                onBackClicked = { eventSink(PairEvent.PopBackStack) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 45.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(35.dp)
        ) {
            PairTopHeaderText()

            QRCode()

            DeviceCode()

            Column {
                InfoCard(
                    icon = Res.drawable.ic_devices,
                    iconBackgroundColor = MaterialTheme.colorScheme.tertiary,
                    title = stringResource(Res.string.device_visibility),
                    subtitle = stringResource(Res.string.visible_as, deviceName),
                )

                Spacer(modifier = Modifier.height(16.dp))

                InfoCard(
                    icon = Res.drawable.ic_wifi,
                    iconBackgroundColor = MaterialTheme.colorScheme.primary,
                    title = stringResource(Res.string.network),
                    // TODO
                    subtitle = "Connected to: Nexus_Corp_5G",
                )
            }
        }
    }
}

@Composable
private fun PairTopBar(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit
) {
    TopAppBar(
        navigationIcon = {
            BackIconButton(onClick = onBackClicked)
        },
        title = {
            Text(stringResource(Res.string.connect))
        },
        modifier = modifier
    )
}


@Composable
fun DeviceCode(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(
            text = stringResource(Res.string.device_code_upercase),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            shape = MaterialTheme.shapes.medium,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "482–910",
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleLarge,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 2.sp
                )

                Spacer(Modifier.width(20.dp))

                Icon(
                    painter = painterResource(Res.drawable.ic_copy),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }

}


@Composable
fun InfoCard(
    icon: DrawableResource,
    iconBackgroundColor: Color,
    title: String,
    subtitle: String,
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(iconBackgroundColor, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = contentColorFor(iconBackgroundColor)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = subtitle,
                    color = Color(0xFFA0AAB9),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}



