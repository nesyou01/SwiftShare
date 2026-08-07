package com.nesyou.swiftshare

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nesyou.swiftshare.di.AndroidActivityUiComponent
import com.nesyou.swiftshare.di.AndroidApplicationComponent
import com.nesyou.swiftshare.di.create


class MainActivity : ComponentActivity() {
    private val component: AndroidActivityUiComponent by lazy {
        AndroidActivityUiComponent.create(
            AndroidApplicationComponent.from(this), this
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        super.onCreate(savedInstanceState)

        setContent {
            component.appContent()
        }
    }

}
