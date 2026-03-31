package com.smartsos.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.smartsos.app.ui.SmartSosApp
import com.smartsos.app.ui.theme.SmartSosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartSosTheme {
                SmartSosApp()
            }
        }
    }
}
