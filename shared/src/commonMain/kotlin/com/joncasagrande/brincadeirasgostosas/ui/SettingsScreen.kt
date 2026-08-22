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
import com.joncasagrande.brincadeirasgostosas.events.ConfigEvents
import com.joncasagrande.brincadeirasgostosas.navigation.SettingsComponent

@Composable
fun SettingsScreen(component: SettingsComponent) {
    SettingsView(
        onPlayerClick = { component.onEvent(ConfigEvents.onPlayerClick) },
        onChallengesClick = { component.onEvent(ConfigEvents.onChallengesClick) },
        onTimerClick = { component.onEvent(ConfigEvents.onTimerClick) },
        onResetClick = { component.onEvent(ConfigEvents.onResetClick) }
    )
}

@Composable
private fun SettingsView(
    onPlayerClick: () -> Unit,
    onChallengesClick: () -> Unit,
    onTimerClick: () -> Unit,
    onResetClick: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Configurações")

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
            onClick = { onPlayerClick() }) {
            Text("Players")
        }
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
            onClick = { onChallengesClick() }) {
            Text("Challenges")
        }
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
            onClick = { onTimerClick() }) {
            Text("Timer")
        }

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
            onClick = { onResetClick() }) {
            Text("Reset")
        }
    }
}

@Preview
@Composable
fun SettingsScreenPreview() {
    SettingsView(
        onPlayerClick = {},
        onChallengesClick = {},
        onTimerClick = {},
        onResetClick = {}
    )
}