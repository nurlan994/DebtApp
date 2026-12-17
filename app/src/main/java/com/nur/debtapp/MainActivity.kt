package com.nur.debtapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import com.nur.debtapp.ui.theme.MainGreen
import com.nur.debtapp.ui.theme.SecondaryGreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                darkColorScheme(
                    primary = MainGreen,
                    secondary = SecondaryGreen,
                    tertiary = MainGreen,
                    primaryContainer = MainGreen,
                )
            ) {
                AppNavigation()
            }
        }
    }
}