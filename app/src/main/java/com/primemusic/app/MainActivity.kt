package com.primemusic.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.primemusic.app.ui.PrimeMusicApp
import com.primemusic.app.ui.theme.PrimeMusicTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimeMusicTheme {
                PrimeMusicApp()
            }
        }
    }
}
