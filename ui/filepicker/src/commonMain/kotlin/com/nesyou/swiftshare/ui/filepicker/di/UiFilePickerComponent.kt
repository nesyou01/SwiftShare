package com.nesyou.swiftshare.ui.filepicker.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.filepicker.FilesPickerPresenterFactory
import com.nesyou.swiftshare.ui.filepicker.FilesPickerUiFactory
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import me.tatarka.inject.annotations.IntoSet
import me.tatarka.inject.annotations.Provides

interface UiFilePickerComponent {


    @Provides
    @IntoSet
    @ActivityScope
    fun providesFilesPickerUiFactory(impl: FilesPickerUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesFilesPickerPresenterFactory(impl: FilesPickerPresenterFactory): Presenter.Factory = impl

}