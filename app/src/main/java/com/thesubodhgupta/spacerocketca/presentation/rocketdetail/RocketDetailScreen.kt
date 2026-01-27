package com.thesubodhgupta.spacerocketca.presentation.rocketdetail

import android.annotation.SuppressLint
import android.content.Intent
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.core.net.toUri

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RocketDetailScreen(
    viewModel: RocketDetailViewModel,
    rocketId: String,
    onBack: () -> Unit
) {
    // Collect StateFlow so loading / data / error updates are reflected in UI.
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(rocketId) {
        viewModel.load(rocketId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.rocket?.name ?: "Rocket Detail") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        when {
            uiState.isLoading && uiState.rocket == null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.error != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = uiState.error ?: "Something went wrong")
                }
            }

            uiState.rocket != null -> {
                RocketDetailContent(
                    state = uiState,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
private fun RocketDetailContent(
    state: RocketDetailUiState,
    modifier: Modifier = Modifier
) {
    val rocket = state.rocket!!
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (rocket.flickrImages.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rocket.flickrImages.forEach { imageUrl ->
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = rocket.name,
                        modifier = Modifier
                            .height(200.dp)
                            .fillMaxWidth(0.85f),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }

        Text(
            text = rocket.name,
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
        )

        Text(
            text = if (rocket.active) "Status: Active" else "Status: Inactive",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(text = "Cost per launch: $${rocket.costPerLaunch}")
        Text(text = "Success rate: ${rocket.successRatePct}%")

        val heightText = rocket.heightFeet?.let { String.format("%.1f ft", it) } ?: "N/A"
        val diameterText = rocket.diameterFeet?.let { String.format("%.1f ft", it) } ?: "N/A"

        Text(text = "Height: $heightText")
        Text(text = "Diameter: $diameterText")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = rocket.description)

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, rocket.wikipedia.toUri())
                context.startActivity(intent)
            }
        ) {
            Text(text = "Open Wikipedia")
        }
    }
}

