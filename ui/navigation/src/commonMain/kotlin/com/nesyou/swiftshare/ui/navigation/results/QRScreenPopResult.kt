package com.nesyou.swiftshare.ui.navigation.results

import com.nesyou.swiftshare.ui.navigation.Parcelize
import com.slack.circuit.runtime.screen.PopResult
import kotlinx.serialization.Serializable


@Parcelize
@Serializable
data class QRScreenPopResult(
    val data: String
) : PopResult
