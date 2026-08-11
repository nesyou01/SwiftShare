package com.nesyou.swiftshare.ui.navigation

import com.slack.circuit.runtime.screen.PopResult
import kotlinx.serialization.Serializable


@Serializable
@Parcelize
data object MainScreen : AppScreen


@Serializable
@Parcelize
data object HomeScreen : AppScreen


@Serializable
@Parcelize
data object FilesPickerScreen : AppScreen


@Serializable
@Parcelize
data class SelectReceiverScreen(val ids: List<Long>) : AppScreen


@Serializable
@Parcelize
data object ActiveTransferScreen : AppScreen

@Serializable
@Parcelize
data object PairScreen : AppScreen

@Serializable
@Parcelize
data object SettingsScreen : AppScreen


@Serializable
@Parcelize
data object QRScannerScreen : AppScreen {


    @Parcelize
    @Serializable
    data class Result(
        val data: String
    ) : PopResult
}