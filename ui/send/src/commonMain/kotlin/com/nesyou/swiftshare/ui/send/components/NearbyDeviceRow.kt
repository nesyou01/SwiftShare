package com.nesyou.swiftshare.ui.send.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.common.domain.models.DeviceType
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ic_devices
import com.nesyou.swiftshare.common.resources.ic_phone
import com.nesyou.swiftshare.common.resources.ic_phone2
import com.nesyou.swiftshare.common.resources.send
import com.nesyou.swiftshare.common.resources.unknown
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun NearbyDeviceRow(
    device: Device,
    onSend: () -> Unit
) {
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
                painter = painterResource(device.type.icon()),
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
                    text = device.name ?: stringResource(Res.string.unknown),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Medium
                )

                Spacer(Modifier.height(2.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    SignalBars(bars = 2)

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = device.address,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Spacer(Modifier.width(12.dp))

            Button(
                onClick = onSend,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceDim,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            ) {
                Text(
                    text = stringResource(Res.string.send),
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }
}


@Stable
private fun DeviceType?.icon(): DrawableResource =
    when (this) {
        DeviceType.ANDROID -> Res.drawable.ic_phone
        DeviceType.IOS -> Res.drawable.ic_phone2
        else -> Res.drawable.ic_devices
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

