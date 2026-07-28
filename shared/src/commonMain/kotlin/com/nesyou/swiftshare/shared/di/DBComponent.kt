package com.nesyou.swiftshare.shared.di

import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.media.local.daos.MediaDao
import com.nesyou.swiftshare.shared.db.AppDatabase
import me.tatarka.inject.annotations.Provides

interface DBComponent {


    @Provides
    @Singleton
    fun providesMediaDao(db: AppDatabase): MediaDao = db.mediaDao()

}