package com.nesyou.swiftshare.ui.settings.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.LocalBottomBarHeight
import com.appxup.swiftshare.ui.core.utils.EmptyWindowInsets
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.about
import com.nesyou.swiftshare.common.resources.device_and_discovery
import com.nesyou.swiftshare.common.resources.ic_devices
import com.nesyou.swiftshare.common.resources.ic_folder
import com.nesyou.swiftshare.common.resources.ic_info
import com.nesyou.swiftshare.common.resources.ic_time
import com.nesyou.swiftshare.common.resources.ic_wifi
import com.nesyou.swiftshare.common.resources.network_preferences
import com.nesyou.swiftshare.common.resources.storage_and_downloads
import com.nesyou.swiftshare.ui.navigation.SettingsScreen
import com.nesyou.swiftshare.ui.settings.components.ProfileCard
import com.nesyou.swiftshare.ui.settings.components.SettingRow
import com.nesyou.swiftshare.ui.settings.components.SettingsSection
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
    var visibilityEnabled by remember { mutableStateOf(true) }
    var autoCleanupEnabled by remember { mutableStateOf(true) }

    Scaffold(
        modifier = modifier,
        contentWindowInsets = EmptyWindowInsets
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(
                start = 16.dp,
                bottom = 22.dp + LocalBottomBarHeight.current,
                top = 22.dp,
                end = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                ProfileCard(onClick = {})
            }

            item {
                SettingsSection(
                    icon = Res.drawable.ic_devices,
                    title = stringResource(Res.string.device_and_discovery)
                ) {
                    SettingRow(
                        title = "Device Name",
                        subtitle = "Nexus-Alpha",
                        trailing = { TrailingIcon(Res.drawable.ic_time) },
                    )
                    HorizontalDivider()
                    SettingRow(
                        title = "Visibility",
                        subtitle = "Visible to everyone in range",
                        trailing = {
                            Switch(
                                checked = visibilityEnabled,
                                onCheckedChange = { visibilityEnabled = it },
                            )
                        },
                    )
                }
            }

            item {
                SettingsSection(
                    icon = Res.drawable.ic_wifi,
                    title = stringResource(Res.string.network_preferences)
                ) {
                    SettingRow(
                        title = "Default Transfer Mode",
                        subtitle = "Wi-Fi / Hotspot (Fastest)",
                        trailing = {
                            TrailingIcon(
                                Res.drawable.ic_time,
                                rotateDown = true
                            )
                        },
                    )
                    HorizontalDivider()
                    SettingRow(
                        title = "Data Usage Limits",
                        subtitle = "No limit on cellular data",
                        trailing = { TrailingIcon(Res.drawable.ic_time) },
                    )
                }
            }

            item {
                SettingsSection(
                    icon = Res.drawable.ic_folder,
                    title = stringResource(Res.string.storage_and_downloads)
                ) {
                    SettingRow(
                        title = "Download Location",
                        subtitle = "/Internal Storage/NexusShare",
                        trailing = { TrailingIcon(Res.drawable.ic_time) },
                    )

                    HorizontalDivider()

                    SettingRow(
                        title = "Auto-cleanup",
                        subtitle = "Delete cache older than 30 days",
                        trailing = {
                            Switch(
                                checked = autoCleanupEnabled,
                                onCheckedChange = { autoCleanupEnabled = it },
                            )
                        },
                    )
                }
            }

            item {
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
                        title = "Legal & Privacy Policy",
                        trailing = { TrailingIcon(Res.drawable.ic_time) },
                    )
                    HorizontalDivider()
                    SettingRow(
                        title = "Help & Support",
                        trailing = { TrailingIcon(Res.drawable.ic_time) },
                    )
                }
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

