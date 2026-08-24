package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.events.HomeEvents
import com.joncasagrande.brincadeirasgostosas.navigation.HomeComponent

@Composable
fun HomeScreen(component: HomeComponent) {
    HomeView(
        onPlayClick = { component.onEvent(HomeEvents.onPlayClick) },
        onSettingsClick = { component.onEvent(HomeEvents.onSettingsClick) }
    )
}

@Composable
private fun HomeView(
    onPlayClick: () -> Unit,
    onSettingsClick: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Brincadeira Gostosa")

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = DEFAULT_PADDING),
            onClick = { onPlayClick() }) {
            Text("Play Game")
        }

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = DEFAULT_PADDING),
            onClick = { onSettingsClick() }) {
            Text("Settings")
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeView(
        onPlayClick = {},
        onSettingsClick = {}
    )
}