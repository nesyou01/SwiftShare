package com.nesyou.swiftshare.ui.home.main

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.AppNavigationBarItem
import com.appxup.swiftshare.ui.core.components.LocalBottomBarHeight
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.app_name
import com.nesyou.swiftshare.common.resources.history
import com.nesyou.swiftshare.common.resources.home
import com.nesyou.swiftshare.common.resources.ic_container
import com.nesyou.swiftshare.common.resources.ic_container_filled
import com.nesyou.swiftshare.common.resources.ic_network
import com.nesyou.swiftshare.common.resources.ic_settings
import com.nesyou.swiftshare.common.resources.ic_settings_filled
import com.nesyou.swiftshare.common.resources.ic_time
import com.nesyou.swiftshare.common.resources.ic_transfer
import com.nesyou.swiftshare.common.resources.settings
import com.nesyou.swiftshare.common.resources.transfer
import com.nesyou.swiftshare.ui.navigation.AppScreen
import com.nesyou.swiftshare.ui.navigation.HomeScreen
import com.nesyou.swiftshare.ui.navigation.MainScreen
import com.nesyou.swiftshare.ui.navigation.SettingsScreen
import com.nesyou.swiftshare.ui.shared.LocalWifiSSID
import com.slack.circuit.foundation.CircuitContent
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.HazeColorEffect
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import kotlinx.collections.immutable.persistentListOf
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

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
    val hazeState = rememberHazeState()
    val eventSink = state.eventSink

    Scaffold(
        modifier = modifier,
        bottomBar = {
            MainBottomBar(
                hazeState = hazeState,
                selectedIndex = state.selectedIndex,
                onIndexChanged = { eventSink(MainEvent.ChangeNavIndex(it)) }
            )
        },
        topBar = {
            MainTopBar()
        }
    ) { padding ->
        CompositionLocalProvider(
            LocalBottomBarHeight provides padding.calculateBottomPadding(),
            LocalWifiSSID provides state.wifiSSID
        ) {
            CircuitContent(
                screen = BottomNavItems[state.selectedIndex].screen,
                onNavEvent = { state.eventSink(MainEvent.NestedNav(it)) },
                modifier = Modifier
                    .padding(top = padding.calculateTopPadding())
                    .hazeSource(hazeState)
            )
        }
    }
}


@Composable
private fun MainTopBar(modifier: Modifier = Modifier) {
    TopAppBar(
        navigationIcon = {
            Icon(
                painter = painterResource(Res.drawable.ic_network),
                contentDescription = null,
                modifier = Modifier
                    .padding(start = 10.dp, end = 4.dp)
                    .size(24.0.dp)
            )
        },
        title = {
            Text(stringResource(Res.string.app_name))
        },
        modifier = modifier
    )
}


@Composable
private fun MainBottomBar(
    hazeState: HazeState,
    selectedIndex: Int,
    onIndexChanged: (Int) -> Unit
) {
    val containerColor = MaterialTheme.colorScheme.background

    NavigationBar(
        containerColor = Color.Transparent,
        modifier = Modifier.hazeBlur(
            input = HazeInput.Sources(hazeState),
            style = HazeBlurStyle {
                colorEffects(
                    listOf(
                        HazeColorEffect.tint(containerColor.copy(0.8F))
                    )
                )
            },
        ),
    ) {
        BottomNavItems.forEachIndexed { index, item ->
            val selected = selectedIndex == index

            AppNavigationBarItem(
                selected = selected,
                onClick = { onIndexChanged(index) },
                icon = painterResource(if (selected) (item.activeIcon ?: item.icon) else item.icon),
                label = stringResource(item.label)
            )
        }
    }
}

private data class BottomNavItem(
    val label: StringResource,
    val activeIcon: DrawableResource? = null,
    val icon: DrawableResource,
    val screen: AppScreen
)


private val BottomNavItems = persistentListOf(
    BottomNavItem(
        label = Res.string.home,
        activeIcon = Res.drawable.ic_container_filled,
        icon = Res.drawable.ic_container,
        screen = HomeScreen
    ),
    BottomNavItem(
        label = Res.string.transfer,
        icon = Res.drawable.ic_transfer,
        screen = HomeScreen
    ),
    BottomNavItem(
        label = Res.string.history,
        icon = Res.drawable.ic_time,
        screen = HomeScreen
    ),
    BottomNavItem(
        label = Res.string.settings,
        icon = Res.drawable.ic_settings,
        activeIcon = Res.drawable.ic_settings_filled,
        screen = SettingsScreen
    )
)