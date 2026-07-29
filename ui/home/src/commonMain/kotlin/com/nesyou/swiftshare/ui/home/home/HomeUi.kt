package com.nesyou.swiftshare.ui.home.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import com.appxup.swiftshare.ui.core.components.LocalBottomBarHeight
import com.appxup.swiftshare.ui.core.theme.PREMIUM_BRUSH
import com.appxup.swiftshare.ui.core.theme.PRIMARY_BRUSH
import com.appxup.swiftshare.ui.core.theme.ScreenDefaultPaddingValues
import com.appxup.swiftshare.ui.core.utils.EmptyWindowInsets
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.go_premium_text
import com.nesyou.swiftshare.common.resources.go_pro_to_remove_ads
import com.nesyou.swiftshare.common.resources.ic_arrows_left_right
import com.nesyou.swiftshare.common.resources.ic_badge_premium
import com.nesyou.swiftshare.common.resources.ic_check_circle
import com.nesyou.swiftshare.common.resources.ic_check_filled
import com.nesyou.swiftshare.common.resources.ic_download_filled
import com.nesyou.swiftshare.common.resources.ic_nearby
import com.nesyou.swiftshare.common.resources.ic_network
import com.nesyou.swiftshare.common.resources.ic_qr_code
import com.nesyou.swiftshare.common.resources.ic_time
import com.nesyou.swiftshare.common.resources.ic_upload_filled
import com.nesyou.swiftshare.common.resources.ic_wifi
import com.nesyou.swiftshare.common.resources.nearby_discovery
import com.nesyou.swiftshare.common.resources.receive_files
import com.nesyou.swiftshare.common.resources.recent_transfers
import com.nesyou.swiftshare.common.resources.scan_qr_code
import com.nesyou.swiftshare.common.resources.send_files
import com.nesyou.swiftshare.common.resources.upgrade
import com.nesyou.swiftshare.common.resources.view_history
import com.nesyou.swiftshare.ui.navigation.HomeScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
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
            DeviceHeaderCard()

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                ActionTile(
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.send_files),
                    icon = Res.drawable.ic_upload_filled,
                    brush = PRIMARY_BRUSH,
                )

                Spacer(Modifier.width(16.0.dp))

                ActionTile(
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.receive_files),
                    icon = Res.drawable.ic_download_filled,
                    brush = SolidColor(MaterialTheme.colorScheme.surfaceContainerHighest),
                    borderStroke = BorderStroke(2.0.dp, MaterialTheme.colorScheme.outlineVariant),
                    contentColor = MaterialTheme.colorScheme.surfaceDim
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
private fun DeviceHeaderCard() {
    Card(
        modifier = Modifier
            .padding(top = 15.dp)
            .fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(48.dp)
                ) {}

                Spacer(
                    modifier = Modifier.size(11.0.dp)
                        .background(
                            MaterialTheme.colorScheme.tertiary,
                            CircleShape
                        ),
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Nexus-Alpha",
                        style = MaterialTheme.typography.titleMedium,
                    )

                    Spacer(modifier = Modifier.width(6.0.dp))

                    Icon(
                        painter = painterResource(Res.drawable.ic_check_filled),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Spacer(Modifier.height(2.0.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_wifi),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.0.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = "Connected: Office_5G_Home",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Icon(
                painter = painterResource(Res.drawable.ic_arrows_left_right),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.surfaceDim,
            )
        }
    }
}

@Composable
private fun ActionTile(
    modifier: Modifier = Modifier,
    label: String,
    icon: DrawableResource,
    brush: Brush,
    shape: Shape = MaterialTheme.shapes.medium,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
    borderStroke: BorderStroke? = null,
) {
    Box(
        modifier = modifier
            .aspectRatio(1.05f)
            .background(brush, shape)
            .then(if (borderStroke == null) Modifier else Modifier.border(borderStroke, shape))
            .clip(shape)
            .clickable {},
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Surface(
                shape = CircleShape,
                color = contentColor.copy(alpha = 0.16f),
                modifier = Modifier.width(52.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(vertical = 16.dp)
                ) {
                    Icon(
                        painter = painterResource(icon),
                        contentDescription = label,
                        tint = contentColor,
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                color = contentColor,
            )
        }
    }
}

@Composable
private fun SecondaryPillButton(
    modifier: Modifier = Modifier,
    label: String,
    icon: DrawableResource,
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
        border = BorderStroke(2.0.dp, MaterialTheme.colorScheme.outlineVariant),
        onClick = { },
    ) {
        Row(
            modifier = Modifier.padding(vertical = 18.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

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

@Composable
private fun TransferRow(item: TransferItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 20.dp)
        ) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.size(44.dp),
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(2.dp))

                Text(
                    text = item.meta,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(horizontalAlignment = Alignment.End) {
                if (item.isDone) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_check_circle),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = item.status,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiary,
                        )
                    }
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_time),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = item.status,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }


                if (item.time.isNotEmpty()) {
                    Spacer(Modifier.height(2.dp))

                    Text(
                        text = item.time,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun GoProBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(PREMIUM_BRUSH, MaterialTheme.shapes.large),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer,
                shape = MaterialTheme.shapes.small
            ) {
                Box(
                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_badge_premium),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(Res.string.go_pro_to_remove_ads),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(2.dp))

                Text(
                    text = stringResource(Res.string.go_premium_text),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary,
                ),
                contentPadding = PaddingValues(horizontal = 22.dp, vertical = 0.dp)
            ) {
                Text(
                    text = stringResource(Res.string.upgrade),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}


