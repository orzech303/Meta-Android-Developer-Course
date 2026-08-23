package com.example.lllazygrids

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.lllazygrids.ui.theme.LlLazyGridsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LlLazyGridsTheme {
                AppScreen()
            }
        }
    }
}

@Composable
private fun AppScreen() {
    LazyGrid()
}

@Composable
fun LazyGrid(){
    LazyVerticalGrid(columns = GridCells.Adaptive(140.dp)) {
        items(1000){
            MyGridCell()
        }
    }
}

