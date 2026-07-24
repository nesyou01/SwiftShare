package com.nesyou.swiftshare.ui.shared.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.shared.IOSContent
import com.nesyou.swiftshare.ui.shared.MainViewController
import me.tatarka.inject.annotations.Provides


interface IOSUiComponent {

    @Provides
    @ActivityScope
    fun provideIOSContent(impl: MainViewController): IOSContent = impl


}