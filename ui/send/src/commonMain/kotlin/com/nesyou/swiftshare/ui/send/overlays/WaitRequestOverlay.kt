package com.nesyou.swiftshare.ui.send.overlays

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.AppDialog
import com.appxup.swiftshare.ui.core.components.AppOutlinedButton
import com.appxup.swiftshare.ui.core.components.Avatar
import com.appxup.swiftshare.ui.core.components.EncryptedP2P
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.cancel_request
import com.nesyou.swiftshare.common.resources.ic_cancel
import com.nesyou.swiftshare.common.resources.waiting_for_receiver
import com.slack.circuit.overlay.Overlay
import com.slack.circuit.overlay.OverlayNavigator
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

class WaitRequestOverlay : Overlay<Unit> {

    @Composable
    override fun Content(navigator: OverlayNavigator<Unit>) {
        AppDialog(
            onDismissRequest = { }
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Avatar()

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Waiting for recipientName",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.height(16.dp))

                FileChip(fileName = "fileName", sizeLabel = "12 MB")

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = stringResource(Res.string.waiting_for_receiver),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(40.dp))

                AppOutlinedButton(
                    onClick = { navigator.finish(Unit) },
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_cancel),
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        stringResource(Res.string.cancel_request),
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                EncryptedP2P()
            }
        }
    }


}


@Composable
private fun FileChip(
    fileName: String,
    sizeLabel: String
) {
    Card(
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "\"$fileName\"",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = "($sizeLabel)",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}

