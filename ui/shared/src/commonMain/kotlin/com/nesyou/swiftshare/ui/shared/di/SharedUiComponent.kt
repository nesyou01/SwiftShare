package com.nesyou.swiftshare.ui.shared.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.shared.app.AppContent
import com.nesyou.swiftshare.ui.shared.app.SharedAppContent
import me.tatarka.inject.annotations.Provides


interface SharedUiComponent {

    @Provides
    @ActivityScope
    fun provideAppContent(impl: SharedAppContent): AppContent = impl

}