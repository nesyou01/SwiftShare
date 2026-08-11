package com.nesyou.swiftshare.ui.settings.settings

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.Avatar
import com.appxup.swiftshare.ui.core.components.LocalBottomBarHeight
import com.appxup.swiftshare.ui.core.utils.EmptyWindowInsets
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.about
import com.nesyou.swiftshare.common.resources.device_and_discovery
import com.nesyou.swiftshare.common.resources.ic_arrow_next_ios
import com.nesyou.swiftshare.common.resources.ic_devices
import com.nesyou.swiftshare.common.resources.ic_folder
import com.nesyou.swiftshare.common.resources.ic_info
import com.nesyou.swiftshare.common.resources.ic_time
import com.nesyou.swiftshare.common.resources.ic_wifi
import com.nesyou.swiftshare.common.resources.network_preferences
import com.nesyou.swiftshare.common.resources.pro_uppercase
import com.nesyou.swiftshare.common.resources.storage_and_downloads
import com.nesyou.swiftshare.ui.navigation.SettingsScreen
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
                                colors = settingsSwitchColors(),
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
                                colors = settingsSwitchColors(),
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
private fun ProfileCard(
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Avatar(
                size = 60.dp
            )


            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp)
            ) {
                Text(
                    text = "Nexus-Alpha",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(Modifier.height(2.dp))

                Text(
                    text = "nexus_id_4829",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Surface(
                shape = MaterialTheme.shapes.extraLarge,
                color = MaterialTheme.colorScheme.primaryContainer,
            ) {
                Text(
                    text = stringResource(Res.string.pro_uppercase),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Icon(
                painter = painterResource(Res.drawable.ic_arrow_next_ios),
                contentDescription = null,
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(12.dp)
            )
        }
    }
}

@Composable
private fun SettingsSection(
    icon: DrawableResource,
    title: String,
    content: @Composable () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(vertical = 18.dp)
        ) {
            Row(
                modifier = Modifier.padding(start = 18.dp, end = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(22.dp),
                )

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            HorizontalDivider()

            content()
        }
    }
}

@Composable
private fun SettingRow(
    title: String,
    subtitle: String? = null,
    trailing: @Composable () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )

            if (subtitle != null) {
                Spacer(Modifier.height(2.dp))

                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        trailing()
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

@Composable
private fun settingsSwitchColors() = SwitchDefaults.colors(
    checkedTrackColor = MaterialTheme.colorScheme.primary,
    checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
    uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant,
    uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
    uncheckedBorderColor = Color.Transparent,
    checkedBorderColor = Color.Transparent,
)
