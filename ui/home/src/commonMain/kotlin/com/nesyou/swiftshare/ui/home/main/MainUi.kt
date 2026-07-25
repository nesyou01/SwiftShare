package com.nesyou.swiftshare.ui.home.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ic_container
import com.nesyou.swiftshare.ui.navigation.MainScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Inject
class MainUiFactory : Ui.Factory {
    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is MainScreen -> ui<MainState> { state, modifier ->
            MainUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }
}

@Composable
fun MainUi(state: MainState, modifier: Modifier = Modifier) {

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NexusShareBottomBar()
        }
    ) { padding ->

        Column(
            modifier = Modifier.padding(padding)
        ) {
            Text("Main")
        }

    }

}


data class BottomNavItem(
    val label: String,
    val icon: DrawableResource
)

val bottomNavItems = listOf(
    BottomNavItem("Home", Res.drawable.ic_container),
    BottomNavItem("Transfer", Res.drawable.ic_container),
    BottomNavItem("History", Res.drawable.ic_container),
    BottomNavItem("Settings", Res.drawable.ic_container)
)

@Composable
fun NexusShareBottomBar() {
    var selectedIndex by remember { mutableIntStateOf(0) }

    NavigationBar(
        modifier = Modifier.height(72.dp),
        containerColor = MaterialTheme.colorScheme.background,
        tonalElevation = 0.dp
    ) {
        bottomNavItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { selectedIndex = index },
                icon = {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.label
                    )
                },
                label = {
                    Text(text = item.label)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = MaterialTheme.colorScheme.secondaryContainer
                )
            )
        }
    }
}