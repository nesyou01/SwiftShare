package com.nesyou.swiftshare.ui.shared.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.filepicker.di.UiFilePickerComponent
import com.nesyou.swiftshare.ui.home.di.UiHomeComponent
import com.nesyou.swiftshare.ui.shared.app.AppContent
import com.nesyou.swiftshare.ui.shared.app.SharedAppContent
import com.slack.circuit.foundation.Circuit
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.serialization.SerializableCircuitSaver
import me.tatarka.inject.annotations.Provides


interface SharedUiComponent :
    UiHomeComponent,
    UiFilePickerComponent {

    @Provides
    @ActivityScope
    fun provideAppContent(impl: SharedAppContent): AppContent = impl


    @Provides
    @ActivityScope
    fun provideCircuitConfig(
        uiFactories: Set<Ui.Factory>,
        presenterFactories: Set<Presenter.Factory>,
    ): Circuit = Circuit.Builder()
        .addPresenterFactories(presenterFactories)
        .addUiFactories(uiFactories)
        .setCircuitSaver(SerializableCircuitSaver())
        .build()

}