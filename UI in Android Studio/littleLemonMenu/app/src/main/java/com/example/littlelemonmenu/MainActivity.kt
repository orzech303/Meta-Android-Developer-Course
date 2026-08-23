package com.example.littlelemonmenu

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.littlelemonmenu.ui.theme.Pink80
import com.example.littlelemonmenu.ui.theme.Purple80
import com.example.littlelemonmenu.ui.theme.PurpleGrey80

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val materialBlue700 = Color(0xFF1976D2)
            val drawerState = rememberDrawerState(initialValue = DrawerValue.Open)
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(resources.getString(R.string.app_name)) },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = materialBlue700,
                            titleContentColor = Color.White
                        )
                    )
                },
                content = { paddingValues ->
                    MenuContent(paddingValues = paddingValues)
                }
            )
        }
    }
}

@Composable
fun MenuContent(paddingValues: PaddingValues) {
    Surface(modifier = Modifier.padding(paddingValues)) {
        val configuration = LocalConfiguration.current
        val menuPadding = 8.dp
        when (configuration.orientation) {
            Configuration.ORIENTATION_LANDSCAPE -> {
                Column {
                    Row(modifier = Modifier.weight(0.5f)) {
                        Text(
                            "Appetizers",
                            modifier = Modifier
                                .weight(0.25f)
                                .background(Purple80)
                                .padding(menuPadding)
                                .fillMaxHeight()
                        )
                        Text(
                            "Salads",
                            modifier = Modifier
                                .weight(0.25f)
                                .padding(menuPadding)
                                .fillMaxHeight()
                        )
                    }

                    Row(modifier = Modifier.weight(0.5f)) {
                        Text(
                            "Drinks",
                            modifier = Modifier
                                .weight(0.25f)
                                .background(Pink80)
                                .padding(menuPadding)
                                .fillMaxHeight()
                        )
                        Text(
                            "Mains",
                            modifier = Modifier
                                .weight(0.25f)
                                .background(PurpleGrey80)
                                .padding(menuPadding)
                                .fillMaxHeight()
                        )
                    }
                }
            }

            else -> {
                    Column {
                        Text(
                            "Appetizers",
                            modifier = Modifier
                                .weight(0.25f)
                                .background(Purple80)
                                .padding(menuPadding)
                                .fillMaxWidth()
                        )
                        Text(
                            "Salads",
                            modifier = Modifier
                                .weight(0.25f)
                                .padding(menuPadding)
                                .fillMaxWidth()
                        )
                        Text(
                            "Drinks",
                            modifier = Modifier
                                .weight(0.25f)
                                .background(Pink80)
                                .padding(menuPadding)
                                .fillMaxWidth()
                        )
                        Text(
                            "Mains",
                            modifier = Modifier
                                .weight(0.25f)
                                .background(PurpleGrey80)
                                .padding(menuPadding)
                                .fillMaxWidth()
                        )
                    }
                }
    }
            }
}