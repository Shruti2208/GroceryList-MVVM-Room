package com.example.mvvmlearning

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import com.example.mvvmlearning.ui.GroceryApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
        )
        val systemBars = WindowCompat.getInsetsController(window, window.decorView)
        setContent {
            GroceryApp(
                onSystemBarAppearanceChanged = { useDarkIcons ->
                    systemBars.isAppearanceLightStatusBars = useDarkIcons
                    systemBars.isAppearanceLightNavigationBars = useDarkIcons
                },
            )
        }
    }
}
