package com.nesyou.swiftshare.di

import android.app.Application
import android.content.Context
import com.nesyou.swiftshare.SwiftShareApp
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.ui.shared.di.SharedAppComponent
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Singleton
@Component
abstract class AndroidApplicationComponent(
    @get:Provides val application: Application,
) : SharedAppComponent {


    @Provides
    fun provideContext(app: Application): Context = app.applicationContext


    companion object {
        fun from(context: Context): AndroidApplicationComponent {
            return (context.applicationContext as SwiftShareApp).component
        }
    }

}