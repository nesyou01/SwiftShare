package com.nesyou.swiftshare.shared.di

import com.nesyou.swiftshare.data.media.di.DataMediaComponent

interface SharedAppComponent
    : DataMediaComponent,
    PlatformAppComponent,
    DBComponent {

}