package com.nesyou.swiftshare.ui.send.active_transfer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ic_phone
import com.nesyou.swiftshare.ui.send.components.DeviceNode

@Composable
internal fun DeviceConnectionRow(
    sourceLabel: String,
    targetLabel: String
) {
    Row(
        modifier = Modifier
            .padding(vertical = 10.dp)
            .widthIn(max = 270.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        DeviceNode(
            icon = Res.drawable.ic_phone,
            label = sourceLabel
        )

        HorizontalDivider(
            modifier = Modifier
                .weight(1F)
                .padding(
                    bottom = 25.dp,
                    start = 5.dp,
                    end = 5.dp
                ),
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(0.4F),
            thickness = 3.dp,

        )

        DeviceNode(
            icon = Res.drawable.ic_phone,
            label = targetLabel
        )
    }
}
