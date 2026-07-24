package com.nesyou.swiftshare.ui.shared

import androidx.compose.ui.window.ComposeUIViewController
import com.nesyou.swiftshare.ui.shared.app.AppContent
import me.tatarka.inject.annotations.Inject

@Inject
class MainViewController(
    private val appContent: AppContent
) : IOSContent {

    override fun controller() = ComposeUIViewController { appContent() }

}

