package com.nesyou.swiftshare.ui.filepicker.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.files_security
import org.jetbrains.compose.resources.painterResource

@Composable
internal fun PermissionBadge() {
    Card(
        shape = CircleShape,
        modifier = Modifier
            .widthIn(max = 200.dp)
            .fillMaxWidth()
            .aspectRatio(1F),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Image(
            painter = painterResource(Res.drawable.files_security),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .padding(40.dp),
        )
    }
}
