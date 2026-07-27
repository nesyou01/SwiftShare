package com.appxup.swiftshare.ui.core.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.go_to_the_previous_screen
import com.nesyou.swiftshare.common.resources.ic_arrow_back
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun BackIconButton(modifier: Modifier = Modifier, onClick: () -> Unit) {

    IconButton(
        onClick = onClick,
        modifier = modifier,
        content = {
            Icon(
                painter = painterResource(Res.drawable.ic_arrow_back),
                contentDescription = stringResource(Res.string.go_to_the_previous_screen),
                modifier = Modifier.size(18.dp)
            )
        }
    )

}