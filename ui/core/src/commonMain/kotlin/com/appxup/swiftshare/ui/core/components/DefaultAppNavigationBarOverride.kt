package com.appxup.swiftshare.ui.core.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.ExperimentalMaterial3ComponentOverrideApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.NavigationBarOverride
import androidx.compose.material3.NavigationBarOverrideScope
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@ExperimentalMaterial3ComponentOverrideApi
object DefaultNavigationBarOverride : NavigationBarOverride {

    @Composable
    override fun NavigationBarOverrideScope.NavigationBar() {
        Column {
            HorizontalDivider(
                thickness = 2.0.dp
            )

            Surface(
                color = containerColor,
                contentColor = contentColor,
                tonalElevation = 0.dp,
                modifier = modifier,
            ) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 20.0.dp)
                        .fillMaxWidth()
                        .windowInsetsPadding(windowInsets)
                        .defaultMinSize(minHeight = 85.0.dp)
                        .selectableGroup(),
                    horizontalArrangement = Arrangement.spacedBy(8.0.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    content = content,
                )
            }
        }
    }

}
