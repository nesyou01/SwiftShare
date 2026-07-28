package com.nesyou.swiftshare.ui.shared.di

import com.nesyou.swiftshare.data.core.scopes.ActivityScope
import com.nesyou.swiftshare.ui.shared.IOSContent
import me.tatarka.inject.annotations.Component


@ActivityScope
@Component
abstract class IosActivityUiComponent(
    @Component val applicationComponent: IosAppComponent
) : SharedUiComponent, IOSUiComponent {

    abstract val iosContent: IOSContent

    companion object

}