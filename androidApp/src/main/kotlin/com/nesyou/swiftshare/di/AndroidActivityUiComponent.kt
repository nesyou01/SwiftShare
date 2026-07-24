package com.nesyou.swiftshare.di

import android.app.Activity
import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.shared.app.AppContent
import com.nesyou.swiftshare.ui.shared.di.SharedUiComponent
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@ActivityScope
@Component
abstract class AndroidActivityUiComponent(
    @Component val applicationComponent: AndroidApplicationComponent,
    @get:Provides val activity: Activity,
) : SharedUiComponent {

    abstract val appContent: AppContent

    companion object
}