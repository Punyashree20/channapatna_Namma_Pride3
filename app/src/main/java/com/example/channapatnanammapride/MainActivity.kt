package com.example.channapatnanammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.channapatnanammapride.ui.screens.MainScreen
import com.example.channapatnanammapride.ui.theme.ChannapatnaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChannapatnaTheme {
                MainScreen()
            }
        }
    }
}
