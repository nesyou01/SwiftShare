package com.nesyou.swiftshare.ui.shared

import androidx.compose.ui.window.ComposeUIViewController
import me.tatarka.inject.annotations.Inject

@Inject
class MainViewController(
) : IOSContent {

    override fun controller() = ComposeUIViewController { }

}

