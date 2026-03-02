package com.zaher.thmanyahtask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.zaher.thmanyahtask.presentation.navigation.AppNavigation
import com.zaher.thmanyahtask.ui.theme.ThmanyahTaskTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ThmanyahTaskTheme {
                AppNavigation()
            }
        }
    }
}
