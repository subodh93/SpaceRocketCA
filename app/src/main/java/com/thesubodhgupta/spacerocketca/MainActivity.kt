package com.thesubodhgupta.spacerocketca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import com.thesubodhgupta.spacerocketca.presentation.navigation.SpaceRocketNavHost
import com.thesubodhgupta.spacerocketca.ui.theme.SpaceRocketCATheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpaceRocketCATheme {
                Surface(modifier = androidx.compose.ui.Modifier.fillMaxSize()) {
                    SpaceRocketNavHost()
                }
            }
        }
    }
}
