package com.example.llgrid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import com.example.llgrid.ui.theme.LlNavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LlNavigationTheme() {
                AppScreen()
            }
        }
    }
}

@Composable
fun AppScreen() {
    ScrollableGalleryScreen()
}

