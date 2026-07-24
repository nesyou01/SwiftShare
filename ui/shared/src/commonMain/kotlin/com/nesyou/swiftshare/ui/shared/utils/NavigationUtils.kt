package com.nesyou.swiftshare.ui.shared.utils

import androidx.compose.runtime.Composable
import com.slack.circuit.backstack.BackStack
import com.slack.circuit.backstack.BackStack.Record
import com.slack.circuit.runtime.Navigator

@Composable
expect fun rememberCircuitNavigator(backStack: BackStack<out Record>): Navigator