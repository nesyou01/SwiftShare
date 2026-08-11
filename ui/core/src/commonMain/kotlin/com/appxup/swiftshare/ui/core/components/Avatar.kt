package com.appxup.swiftshare.ui.core.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ic_phone
import org.jetbrains.compose.resources.painterResource

@Composable
fun Avatar(
    size: Dp = 87.dp
) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier.size(size),
    ) {
        Icon(
            painter = painterResource(Res.drawable.ic_phone),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(18.dp),
        )
    }
}