package com.nesyou.swiftshare.ui.receive.overlays

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.AppButton
import com.appxup.swiftshare.ui.core.components.AppDialog
import com.appxup.swiftshare.ui.core.components.AppOutlinedButton
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.accept
import com.nesyou.swiftshare.common.resources.decline
import com.nesyou.swiftshare.common.resources.encrypted_connection
import com.nesyou.swiftshare.common.resources.ic_download
import com.nesyou.swiftshare.common.resources.ic_folder
import com.nesyou.swiftshare.common.resources.ic_phone
import com.nesyou.swiftshare.common.resources.ic_shield_check
import com.nesyou.swiftshare.data.connection.models.RequestSendData
import com.slack.circuit.overlay.Overlay
import com.slack.circuit.overlay.OverlayNavigator
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource


sealed interface ReceiveFilesRequestAction {

    data object Accept : ReceiveFilesRequestAction
    data object Decline : ReceiveFilesRequestAction
    data object Dismiss : ReceiveFilesRequestAction

}

class ReceiveFilesRequestOverlay(private val data: RequestSendData) :
    Overlay<ReceiveFilesRequestAction> {

    @Composable
    override fun Content(navigator: OverlayNavigator<ReceiveFilesRequestAction>) {
        AppDialog(
            onDismissRequest = { navigator.finish(ReceiveFilesRequestAction.Dismiss) }
        ) {
            SenderAvatar()

            Spacer(modifier = Modifier.height(16.dp))

            SenderName(
                name = data.deviceName
            )

            FileSummaryCard(
                fileName = data.fileName,
                sizeLabel = "156 MB",
                typeLabel = "Compressed Archive",
            )


            AppButton(
                onClick = { navigator.finish(ReceiveFilesRequestAction.Accept) }
            ) {
                Text(text = stringResource(Res.string.accept))

                Icon(
                    painter = painterResource(Res.drawable.ic_download),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            AppOutlinedButton(
                onClick = { navigator.finish(ReceiveFilesRequestAction.Decline) },
            ) {
                Text(
                    stringResource(Res.string.decline),
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(Res.drawable.ic_shield_check),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(14.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(Res.string.encrypted_connection),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }

}


@Composable
private fun SenderName(
    name: String
) {
    Text(
        text = name,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.SemiBold
    )

    Spacer(modifier = Modifier.height(4.dp))

    Text(
        text = "REQUESTING TO SHARE",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontWeight = FontWeight.Medium
    )
}

@Composable
private fun SenderAvatar() {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier.size(87.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth().height(84.dp)
        ) {
            Icon(
                painter = painterResource(Res.drawable.ic_phone),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(38.dp),
            )
        }
    }
}

@Composable
private fun FileSummaryCard(fileName: String, sizeLabel: String, typeLabel: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 35.dp),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surfaceTint,
                modifier = Modifier.size(50.dp),
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_folder),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = fileName,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.MiddleEllipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Row {
                    Text(
                        text = sizeLabel,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = typeLabel,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

