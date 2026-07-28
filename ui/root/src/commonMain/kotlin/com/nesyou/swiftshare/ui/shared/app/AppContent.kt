package com.nesyou.swiftshare.ui.shared.app

import androidx.compose.runtime.Composable

interface AppContent {


    @Composable
    operator fun invoke()

}