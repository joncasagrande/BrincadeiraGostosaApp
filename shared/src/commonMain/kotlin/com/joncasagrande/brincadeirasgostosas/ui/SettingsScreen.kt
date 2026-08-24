package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.events.ConfigEvents
import com.joncasagrande.brincadeirasgostosas.navigation.SettingsComponent

@Composable
fun SettingsScreen(component: SettingsComponent) {
    SettingsView(
        onBackClick = { component.onEvent(ConfigEvents.onBackClick) },
        onPlayerClick = { component.onEvent(ConfigEvents.onPlayerClick) },
        onChallengesClick = { component.onEvent(ConfigEvents.onChallengesClick) },
        onTimerClick = { component.onEvent(ConfigEvents.onTimerClick) },
        onResetClick = { component.onEvent(ConfigEvents.onResetClick) }
    )
}

@Composable
private fun SettingsView(
    onBackClick: () -> Unit,
    onPlayerClick: () -> Unit,
    onChallengesClick: () -> Unit,
    onTimerClick: () -> Unit,
    onResetClick: () -> Unit
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    Scaffold(
        // snackbarHost = snackBarHost,
        modifier =
            Modifier
                .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MediumTopAppBar(
                title = { Text("Configurações") },
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    Button(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(top = paddingValues.calculateTopPadding())
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onPlayerClick() }) {
                Text("Players")
            }
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onChallengesClick() }) {
                Text("Challenges")
            }
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onTimerClick() }) {
                Text("Timer")
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onResetClick() }) {
                Text("Reset")
            }
        }
    }
}

@Preview
@Composable
fun SettingsScreenPreview() {
    SettingsView(
        onBackClick = {},
        onPlayerClick = {},
        onChallengesClick = {},
        onTimerClick = {},
        onResetClick = {}
    )
}