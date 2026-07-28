package com.nesyou.swiftshare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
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
        enableEdgeToEdge()

        super.onCreate(savedInstanceState)

        setContent {
            component.appContent()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
}