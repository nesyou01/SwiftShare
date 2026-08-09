package com.nesyou.swiftshare.ui.navigation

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
data object QRScannerScreen : AppScreen