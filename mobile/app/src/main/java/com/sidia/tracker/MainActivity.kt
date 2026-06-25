package com.sidia.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.sidia.tracker.di.AppModule
import com.sidia.tracker.navigation.AppNavGraph
import com.sidia.tracker.ui.theme.TesteSidiaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val appModule = AppModule(applicationContext)
        setContent {
            TesteSidiaTheme {
                AppNavGraph(appModule = appModule)
            }
        }
    }
}
