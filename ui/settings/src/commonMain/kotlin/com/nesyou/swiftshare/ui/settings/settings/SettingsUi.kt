package com.nesyou.swiftshare.ui.settings.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.LocalBottomBarHeight
import com.appxup.swiftshare.ui.core.utils.EmptyWindowInsets
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.about
import com.nesyou.swiftshare.common.resources.connected_to_
import com.nesyou.swiftshare.common.resources.device_and_discovery
import com.nesyou.swiftshare.common.resources.download_location
import com.nesyou.swiftshare.common.resources.hotspot
import com.nesyou.swiftshare.common.resources.ic_devices
import com.nesyou.swiftshare.common.resources.ic_folder
import com.nesyou.swiftshare.common.resources.ic_info
import com.nesyou.swiftshare.common.resources.ic_wifi
import com.nesyou.swiftshare.common.resources.network_preferences
import com.nesyou.swiftshare.common.resources.setup_hotspot
import com.nesyou.swiftshare.common.resources.storage_and_downloads
import com.nesyou.swiftshare.common.resources.visibility
import com.nesyou.swiftshare.common.resources.visible_tp_everyone
import com.nesyou.swiftshare.common.resources.wifi
import com.nesyou.swiftshare.ui.navigation.SettingsScreen
import com.nesyou.swiftshare.ui.settings.components.ProfileCard
import com.nesyou.swiftshare.ui.settings.components.SettingRow
import com.nesyou.swiftshare.ui.settings.components.SettingsSection
import com.nesyou.swiftshare.ui.shared.LocalWifiSSID
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Inject
class SettingsUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is SettingsScreen -> ui<SettingsState> { state, modifier ->
            SettingsUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}

@Composable
fun SettingsUi(state: SettingsState, modifier: Modifier = Modifier) {
    val eventSink = state.eventSink

    Scaffold(
        modifier = modifier,
        contentWindowInsets = EmptyWindowInsets
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(
                    start = 16.dp,
                    bottom = 22.dp + LocalBottomBarHeight.current,
                    top = 22.dp,
                    end = 16.dp
                ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            ProfileCard(
                onClick = {},
                name = state.settings?.deviceName ?: ""
            )

            SettingsSection(
                icon = Res.drawable.ic_devices,
                title = stringResource(Res.string.device_and_discovery)
            ) {
                SettingRow(
                    title = stringResource(Res.string.visibility),
                    subtitle = stringResource(Res.string.visible_tp_everyone),
                    trailing = {
                        Switch(
                            checked = state.settings?.isVisible ?: true,
                            onCheckedChange = { },
                        )
                    },
                )
            }


            SettingsSection(
                icon = Res.drawable.ic_wifi,
                title = stringResource(Res.string.network_preferences)
            ) {
                SettingRow(
                    title = stringResource(Res.string.wifi),
                    subtitle = LocalWifiSSID.current?.let {
                        stringResource(
                            Res.string.connected_to_,
                            it
                        )
                    }
                )

                HorizontalDivider()

                SettingRow(
                    title = stringResource(Res.string.hotspot),
                    subtitle = stringResource(Res.string.setup_hotspot)
                )
            }


            SettingsSection(
                icon = Res.drawable.ic_folder,
                title = stringResource(Res.string.storage_and_downloads)
            ) {
                SettingRow(
                    title = stringResource(Res.string.download_location),
                    subtitle = "/Internal Storage/NexusShare",
                )

                HorizontalDivider()

                SettingRow(
                    title = "Auto-cleanup",
                    subtitle = "Delete cache older than 30 days",
                    trailing = {
                        Switch(
                            checked = false,
                            onCheckedChange = {},
                        )
                    },
                )
            }


            SettingsSection(
                icon = Res.drawable.ic_info,
                title = stringResource(Res.string.about)
            ) {
                SettingRow(
                    title = "Version",
                    trailing = {
                        Text(
                            text = "v2.4.0",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    },
                )

                HorizontalDivider()

                SettingRow(
                    title = "Legal & Privacy Policy"
                )

                HorizontalDivider()

                SettingRow(
                    title = "Help & Support"
                )
            }
        }
    }
}


@Composable
private fun TrailingIcon(icon: DrawableResource, rotateDown: Boolean = false) {
    Icon(
        painter = painterResource(icon),
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .size(20.dp)
            .then(if (rotateDown) Modifier.rotate(90f) else Modifier),
    )
}

