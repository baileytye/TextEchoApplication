package com.joist.textechoapplication.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.joist.textechoapplication.ui.home.HomeScreen
import com.joist.textechoapplication.ui.theme.TextEchoApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel by lazy { TextEchoViewModel() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TextEchoApplicationTheme {
                Scaffold(modifier = Modifier.Companion.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        modifier = Modifier.Companion.padding(innerPadding),
                        viewModel
                    )
                }
            }
        }
    }
}