package com.nesyou.swiftshare.ui.shared.di

import com.nesyou.swiftshare.data.db.di.DBComponent
import com.nesyou.swiftshare.data.media.di.DataMediaComponent

interface SharedAppComponent
    : DataMediaComponent,
    DBComponent {

}