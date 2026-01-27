package com.thesubodhgupta.spacerocketca.presentation.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.thesubodhgupta.spacerocketca.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    LaunchedEffect(Unit) {
        // Short delay before navigating to the list screen
        delay(1200)
        onSplashFinished()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            // Use a drawable resource that is a regular vector/bitmap, not an adaptive icon
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "SpaceRocket logo"
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "SpaceRocket",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

