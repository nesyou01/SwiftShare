package com.nesyou.swiftshare.ui.root.di

import com.nesyou.swiftshare.data.connection.server.routing.CommonRouting
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.shared.di.SharedAppComponent
import me.tatarka.inject.annotations.Component

@Component
@Singleton
abstract class IosAppComponent : SharedAppComponent {

    abstract val appRouting: CommonRouting

    companion object

}