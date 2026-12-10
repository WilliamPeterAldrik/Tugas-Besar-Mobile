package com.example.tugasbesarmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tugasbesarmobile.ui.home.HomeScreen
import com.example.tugasbesarmobile.ui.theme.TugasBesarMobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TugasBesarMobileTheme {
                HomeScreen()
            }
        }
    }
}