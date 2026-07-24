package com.nesyou.swiftshare.ui.shared.utils

import androidx.compose.runtime.Composable
import com.slack.circuit.backstack.BackStack
import com.slack.circuit.runtime.Navigator

@Composable
actual fun rememberCircuitNavigator(backStack: BackStack<out BackStack.Record>): Navigator =
    com.slack.circuit.foundation.rememberCircuitNavigator(backStack) {}
