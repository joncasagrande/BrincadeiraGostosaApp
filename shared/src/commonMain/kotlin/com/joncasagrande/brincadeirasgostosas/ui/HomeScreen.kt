package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.app_name
import brincadeirasgostosas.shared.generated.resources.play_game
import brincadeirasgostosas.shared.generated.resources.settings
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.events.HomeEvents
import com.joncasagrande.brincadeirasgostosas.navigation.HomeComponent
import org.jetbrains.compose.resources.stringResource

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
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(stringResource(Res.string.app_name))

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onPlayClick() }) {
                Text(stringResource(Res.string.play_game))
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onSettingsClick() }) {
                Text(stringResource(Res.string.settings))
            }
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