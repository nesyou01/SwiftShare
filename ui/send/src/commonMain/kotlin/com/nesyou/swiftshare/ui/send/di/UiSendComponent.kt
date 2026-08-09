package com.nesyou.swiftshare.ui.send.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.send.active_transfer.ActiveTransferPresenterFactory
import com.nesyou.swiftshare.ui.send.active_transfer.ActiveTransferUiFactory
import com.nesyou.swiftshare.ui.send.files_picker.FilesPickerPresenterFactory
import com.nesyou.swiftshare.ui.send.files_picker.FilesPickerUiFactory
import com.nesyou.swiftshare.ui.send.qrscanner.QRScannerPresenterFactory
import com.nesyou.swiftshare.ui.send.qrscanner.QRScannerUiFactory
import com.nesyou.swiftshare.ui.send.select_receiver.SelectReceiverPresenterFactory
import com.nesyou.swiftshare.ui.send.select_receiver.SelectReceiverUiFactory
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import me.tatarka.inject.annotations.IntoSet
import me.tatarka.inject.annotations.Provides

interface UiSendComponent {

    @Provides
    @IntoSet
    @ActivityScope
    fun providesFilesPickerUiFactory(impl: FilesPickerUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesFilesPickerPresenterFactory(impl: FilesPickerPresenterFactory): Presenter.Factory = impl

    @Provides
    @IntoSet
    @ActivityScope
    fun providesQRScannerUiFactory(impl: QRScannerUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesQRScannerPresenterFactory(impl: QRScannerPresenterFactory): Presenter.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesSelectReceiverUiFactory(impl: SelectReceiverUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesSelectReceiverPresenterFactory(impl: SelectReceiverPresenterFactory): Presenter.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesActiveTransferUiFactory(impl: ActiveTransferUiFactory): Ui.Factory = impl


    @Provides
    @IntoSet
    @ActivityScope
    fun providesActiveTransferPresenterFactory(impl: ActiveTransferPresenterFactory): Presenter.Factory = impl

}