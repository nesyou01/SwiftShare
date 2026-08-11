package com.nesyou.swiftshare.ui.settings.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.settings.settings.SettingsPresenterFactory
import com.nesyou.swiftshare.ui.settings.settings.SettingsUiFactory
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import me.tatarka.inject.annotations.IntoSet
import me.tatarka.inject.annotations.Provides

interface UiSettingsComponent {


    @Provides
    @IntoSet
    @ActivityScope
    fun providesSettingsUiFactory(impl: SettingsUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesSettingsPresenterFactory(impl: SettingsPresenterFactory): Presenter.Factory = impl


}