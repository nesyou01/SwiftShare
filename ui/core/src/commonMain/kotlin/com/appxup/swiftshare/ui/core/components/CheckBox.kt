package com.appxup.swiftshare.ui.core.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ic_check
import org.jetbrains.compose.resources.painterResource

@Composable
fun AppCheckBox(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(6.0.dp),
    isSelected: Boolean
) {
    val color = animateColorAsState(
        if (isSelected) MaterialTheme.colorScheme.surfaceDim
        else MaterialTheme.colorScheme.surfaceContainerHighest
    )

    Box(
        modifier = modifier
            .size(24.dp)
            .clip(shape)
            .drawBehind {
                drawRect(
                    color = color.value
                )
            }
            .semantics {
                role = Role.Checkbox
            }
            .then(
                if (!isSelected) Modifier.border(
                    1.dp,
                    MaterialTheme.colorScheme.onSurface.copy(0.2F),
                    shape
                ) else Modifier
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (isSelected) {
            Icon(
                painter = painterResource(Res.drawable.ic_check),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(14.dp),
            )
        }
    }
}