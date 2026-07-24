package com.nesyou.swiftshare

import android.app.Application
import com.nesyou.swiftshare.di.AndroidApplicationComponent
import com.nesyou.swiftshare.di.create

class SwiftShareApp : Application() {

    val component: AndroidApplicationComponent = AndroidApplicationComponent.create(this)

}