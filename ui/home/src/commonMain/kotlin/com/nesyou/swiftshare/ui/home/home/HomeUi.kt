package com.nesyou.swiftshare.ui.home.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import com.appxup.swiftshare.ui.core.components.LocalBottomBarHeight
import com.appxup.swiftshare.ui.core.theme.PRIMARY_BRUSH
import com.appxup.swiftshare.ui.core.theme.ScreenDefaultPaddingValues
import com.appxup.swiftshare.ui.core.utils.EmptyWindowInsets
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ic_download_filled
import com.nesyou.swiftshare.common.resources.ic_nearby
import com.nesyou.swiftshare.common.resources.ic_network
import com.nesyou.swiftshare.common.resources.ic_qr_code
import com.nesyou.swiftshare.common.resources.ic_upload_filled
import com.nesyou.swiftshare.common.resources.nearby_discovery
import com.nesyou.swiftshare.common.resources.receive_files
import com.nesyou.swiftshare.common.resources.recent_transfers
import com.nesyou.swiftshare.common.resources.scan_qr_code
import com.nesyou.swiftshare.common.resources.send_files
import com.nesyou.swiftshare.common.resources.view_history
import com.nesyou.swiftshare.ui.home.components.ActionTile
import com.nesyou.swiftshare.ui.home.components.DeviceHeaderCard
import com.nesyou.swiftshare.ui.home.components.GoProBanner
import com.nesyou.swiftshare.ui.home.components.SecondaryPillButton
import com.nesyou.swiftshare.ui.home.components.TransferRow
import com.nesyou.swiftshare.ui.navigation.HomeScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.stringResource

@Inject
class HomeUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is HomeScreen -> ui<HomeState> { state, modifier ->
            HomeUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}

@Composable
fun HomeUi(state: HomeState, modifier: Modifier = Modifier) {
    val eventSink = state.eventSink

    Scaffold(
        modifier = modifier,
        contentWindowInsets = EmptyWindowInsets
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(bottom = LocalBottomBarHeight.current)
                .padding(ScreenDefaultPaddingValues),
            verticalArrangement = Arrangement.spacedBy(25.dp)
        ) {
            DeviceHeaderCard(
                wifiSSID = state.wifiSSID
            )

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                ActionTile(
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.send_files),
                    icon = Res.drawable.ic_upload_filled,
                    brush = PRIMARY_BRUSH,
                    onClick = { eventSink(HomeEvent.SendFiles) }
                )

                Spacer(Modifier.width(16.0.dp))

                ActionTile(
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.receive_files),
                    icon = Res.drawable.ic_download_filled,
                    brush = SolidColor(MaterialTheme.colorScheme.surfaceContainerHighest),
                    borderStroke = BorderStroke(2.0.dp, MaterialTheme.colorScheme.outlineVariant),
                    contentColor = MaterialTheme.colorScheme.surfaceDim,
                    onClick = { eventSink(HomeEvent.ReceiveFiles) }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                SecondaryPillButton(
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.scan_qr_code),
                    icon = Res.drawable.ic_qr_code,
                )

                Spacer(Modifier.width(16.0.dp))

                SecondaryPillButton(
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.nearby_discovery),
                    icon = Res.drawable.ic_nearby,
                )
            }

            RecentTransfersHeader()

            sampleTransfers.fastForEach {
                TransferRow(it)
            }

            GoProBanner()
        }
    }
}


data class TransferItem(
    val icon: DrawableResource,
    val name: String,
    val meta: String,
    val status: String,
    val time: String,
    val isDone: Boolean,
)

private val sampleTransfers = listOf(
    TransferItem(
        icon = Res.drawable.ic_network,
        name = "Project_Presentation_V2.mp4",
        meta = "1.2 GB • Sent to MacBook Pro",
        status = "Done",
        time = "2m ago",
        isDone = true,
    ),
    TransferItem(
        icon = Res.drawable.ic_network,
        name = "Beach_Collection_HDR.zip",
        meta = "450 MB • Received from iPhone 15",
        status = "Done",
        time = "15m ago",
        isDone = true,
    ),
    TransferItem(
        icon = Res.drawable.ic_network,
        name = "Quarterly_Report_Draft.pdf",
        meta = "12.4 MB • Sent to Office-Workstation",
        status = "Yesterday",
        time = "",
        isDone = false,
    ),
)

@Composable
private fun RecentTransfersHeader() {
    Row(
        modifier = Modifier
            .padding(top = 12.0.dp, bottom = 5.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(Res.string.recent_transfers),
            style = MaterialTheme.typography.titleLarge,
        )

        Text(
            text = stringResource(Res.string.view_history),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.surfaceDim,
            modifier = Modifier.clickable { }
        )
    }
}

