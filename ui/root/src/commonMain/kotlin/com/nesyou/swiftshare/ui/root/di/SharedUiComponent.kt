package com.nesyou.swiftshare.ui.root.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.home.di.UiHomeComponent
import com.nesyou.swiftshare.ui.receive.di.UiReceiveComponent
import com.nesyou.swiftshare.ui.root.app.AppContent
import com.nesyou.swiftshare.ui.root.app.SharedAppContent
import com.nesyou.swiftshare.ui.send.di.UiSendComponent
import com.nesyou.swiftshare.ui.settings.di.UiSettingsComponent
import com.slack.circuit.foundation.Circuit
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.serialization.SerializableCircuitSaver
import me.tatarka.inject.annotations.Provides


interface SharedUiComponent :
    UiHomeComponent,
    UiSendComponent,
    UiSettingsComponent,
    UiReceiveComponent {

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