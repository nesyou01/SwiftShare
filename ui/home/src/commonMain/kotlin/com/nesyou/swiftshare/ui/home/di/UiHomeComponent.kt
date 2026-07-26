package com.nesyou.swiftshare.ui.home.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.home.home.HomePresenterFactory
import com.nesyou.swiftshare.ui.home.home.HomeUiFactory
import com.nesyou.swiftshare.ui.home.main.MainPresenterFactory
import com.nesyou.swiftshare.ui.home.main.MainUiFactory
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import me.tatarka.inject.annotations.IntoSet
import me.tatarka.inject.annotations.Provides

interface UiHomeComponent {


    @Provides
    @IntoSet
    @ActivityScope
    fun providesMainUiFactory(impl: MainUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesMainPresenterFactory(impl: MainPresenterFactory): Presenter.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesHomeUiFactory(impl: HomeUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesHomePresenterFactory(impl: HomePresenterFactory): Presenter.Factory = impl


}