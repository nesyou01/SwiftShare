package com.nesyou.swiftshare.ui.send.select_receiver

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ensure_bluetooth_and_wifi_enabled
import com.nesyou.swiftshare.common.resources.ic_scan_qr_code
import com.nesyou.swiftshare.common.resources.nearby_devices_count
import com.nesyou.swiftshare.common.resources.scan_qr_code
import com.nesyou.swiftshare.common.resources.scanning
import com.nesyou.swiftshare.common.resources.searching_for_nearby_devices
import com.nesyou.swiftshare.common.resources.select_receiver
import com.nesyou.swiftshare.ui.navigation.SelectReceiverScreen
import com.nesyou.swiftshare.ui.send.components.NearbyDeviceRow
import com.nesyou.swiftshare.ui.send.components.RadarView
import com.nesyou.swiftshare.ui.send.components.ThisDeviceCard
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
    val devicesCount = state.devices.size

    Scaffold(
        modifier = modifier,
        topBar = {
            SelectReceiverTopBar(
                onBackClicked = { eventSink(SelectReceiverEvent.PopBackStack) },
                onScanQRClicked = { eventSink(SelectReceiverEvent.ScanQRCode) }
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
            item {
                RadarView(
                    totalDevices = devicesCount
                )
            }

            item {
                SearchingForOthersText()
            }

            item {
                ThisDeviceCard()
            }

            item {
                NearbyDevicesHeader(
                    devicesCount = devicesCount
                )
            }

            items(state.devices) { device ->
                NearbyDeviceRow(
                    device = device,
                    onSend = { eventSink(SelectReceiverEvent.Send(device)) }
                )
            }
        }
    }
}

@Composable
private fun SelectReceiverTopBar(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit,
    onScanQRClicked: () -> Unit,
) {
    CenterAlignedTopAppBar(
        navigationIcon = {
            BackIconButton(onClick = onBackClicked)
        },
        title = {
            Text(stringResource(Res.string.select_receiver))
        },
        modifier = modifier,
        actions = {
            IconButton(onClick = onScanQRClicked) {
                Icon(
                    painter = painterResource(Res.drawable.ic_scan_qr_code),
                    contentDescription = stringResource(Res.string.scan_qr_code),
                    modifier = Modifier.size(30.dp)
                )
            }
        }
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


@Composable
private fun NearbyDevicesHeader(devicesCount: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(Res.string.nearby_devices_count, devicesCount),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Spacer(
                modifier = Modifier.size(6.dp)
                    .background(MaterialTheme.colorScheme.onPrimaryContainer, CircleShape),
            )

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = stringResource(Res.string.scanning),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}
