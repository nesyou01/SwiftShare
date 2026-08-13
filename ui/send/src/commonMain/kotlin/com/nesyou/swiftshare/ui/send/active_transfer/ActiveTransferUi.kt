package com.nesyou.swiftshare.ui.send.active_transfer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.appxup.swiftshare.ui.core.theme.ScreenDefaultPaddingValues
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.active_transfer
import com.nesyou.swiftshare.common.resources.ic_speed_filled
import com.nesyou.swiftshare.common.resources.ic_time_filled
import com.nesyou.swiftshare.common.resources.remaining_uppercase
import com.nesyou.swiftshare.common.resources.speed_uppercase
import com.nesyou.swiftshare.ui.navigation.ActiveTransferScreen
import com.nesyou.swiftshare.ui.send.components.CancelButton
import com.nesyou.swiftshare.ui.send.components.DeviceConnectionRow
import com.nesyou.swiftshare.ui.send.components.FileInfoCard
import com.nesyou.swiftshare.ui.send.components.PauseButton
import com.nesyou.swiftshare.ui.send.components.StatCard
import com.nesyou.swiftshare.ui.send.components.UploadProgressRing
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.stringResource

@Inject
class ActiveTransferUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is ActiveTransferScreen -> ui<ActiveTransferState> { state, modifier ->
            ActiveTransferUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}

@Composable
fun ActiveTransferUi(state: ActiveTransferState, modifier: Modifier = Modifier) {
    val eventSink = state.eventSink
    val progress: Float = 0.65f
    val speedLabel: String = "12.4 MB/s"
    val remainingLabel: String = "2m 15s"
    val fileName: String = "Project_Assets.zip"
    val fileProgressLabel: String = "780 MB / 1.2 GB"
    val sourceDeviceLabel: String = "My MacBook"
    val targetDeviceLabel: String = "Nexus Phone"
    val onPause: () -> Unit = {}
    val onCancel: () -> Unit = {}

    Scaffold(
        modifier = modifier,
        topBar = {
            ActiveTransferTopBar(
                onBackClicked = { eventSink(ActiveTransferEvent.PopBackStack) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(ScreenDefaultPaddingValues),
            verticalArrangement = Arrangement.spacedBy(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            UploadProgressRing(
                progress = progress
            )

            Row(
                modifier = Modifier
                    .widthIn(max = 450.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Res.drawable.ic_speed_filled,
                    label = stringResource(Res.string.speed_uppercase),
                    value = speedLabel,
                )

                Spacer(Modifier.width(16.dp))

                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Res.drawable.ic_time_filled,
                    label = stringResource(Res.string.remaining_uppercase),
                    value = remainingLabel,
                    iconColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            FileInfoCard(
                fileName = fileName,
                progressLabel = fileProgressLabel
            )

            DeviceConnectionRow(
                sourceLabel = sourceDeviceLabel,
                targetLabel = targetDeviceLabel,
            )

            Row {
                PauseButton(
                    modifier = Modifier.weight(1f),
                    onClick = onPause
                )

                Spacer(Modifier.width(14.dp))

                CancelButton(
                    modifier = Modifier.weight(1f),
                    onClick = onCancel
                )
            }
        }
    }
}

@Composable
private fun ActiveTransferTopBar(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit
) {
    CenterAlignedTopAppBar(
        navigationIcon = {
            BackIconButton(onClick = onBackClicked)
        },
        title = {
            Text(stringResource(Res.string.active_transfer))
        },
        modifier = modifier
    )
}


