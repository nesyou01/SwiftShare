package com.nesyou.swiftshare.ui.receive.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.receive.pair.PairPresenterFactory
import com.nesyou.swiftshare.ui.receive.pair.PairUiFactory
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import me.tatarka.inject.annotations.IntoSet
import me.tatarka.inject.annotations.Provides

interface UiReceiveComponent {


    @Provides
    @IntoSet
    @ActivityScope
    fun providesPairUiFactory(impl: PairUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesPairPresenterFactory(impl: PairPresenterFactory): Presenter.Factory = impl



}
