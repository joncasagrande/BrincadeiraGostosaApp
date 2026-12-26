package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.ic_chevron_left
import brincadeirasgostosas.shared.generated.resources.back
import brincadeirasgostosas.shared.generated.resources.challenges
import brincadeirasgostosas.shared.generated.resources.cancel
import brincadeirasgostosas.shared.generated.resources.confirm_reset
import brincadeirasgostosas.shared.generated.resources.players
import brincadeirasgostosas.shared.generated.resources.reset
import brincadeirasgostosas.shared.generated.resources.reset_confirmation_message
import brincadeirasgostosas.shared.generated.resources.reset_confirmation_title
import brincadeirasgostosas.shared.generated.resources.settings
import brincadeirasgostosas.shared.generated.resources.timer_duration
import brincadeirasgostosas.shared.generated.resources.toys
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.events.ConfigEvents
import com.joncasagrande.brincadeirasgostosas.navigation.SettingsComponent
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun SettingsScreen(component: SettingsComponent) {
    SettingsView(
        onBackClick = { component.onEvent(ConfigEvents.onBackClick) },
        onPlayerClick = { component.onEvent(ConfigEvents.onPlayerClick) },
        onChallengesClick = { component.onEvent(ConfigEvents.onChallengesClick) },
        onToysClick = { component.onEvent(ConfigEvents.onToysClick) },
        onTimerClick = { component.onEvent(ConfigEvents.onTimerClick) },
        onResetClick = { component.onEvent(ConfigEvents.onResetClick) }
    )
}

@Composable
private fun SettingsView(
    onBackClick: () -> Unit,
    onPlayerClick: () -> Unit,
    onChallengesClick: () -> Unit,
    onToysClick: () -> Unit,
    onTimerClick: () -> Unit,
    onResetClick: () -> Unit
) {
    var showResetConfirmation by remember { mutableStateOf(false) }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    Scaffold(
        // snackbarHost = snackBarHost,
        modifier =
            Modifier
                .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MediumTopAppBar(
                title = { Text(stringResource(Res.string.settings)) },
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_chevron_left),
                            contentDescription = stringResource(Res.string.back)
                        )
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
                Text(stringResource(Res.string.players))
            }
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onChallengesClick() }) {
                Text(stringResource(Res.string.challenges))
            }
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = onToysClick
            ) {
                Text(stringResource(Res.string.toys))
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = onTimerClick
            ) {
                Text(stringResource(Res.string.timer_duration))
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { showResetConfirmation = true }) {
                Text(stringResource(Res.string.reset))
            }
        }
    }

    if (showResetConfirmation) {
        AlertDialog(
            onDismissRequest = { showResetConfirmation = false },
            title = { Text(stringResource(Res.string.reset_confirmation_title)) },
            text = { Text(stringResource(Res.string.reset_confirmation_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetConfirmation = false
                        onResetClick()
                    }
                ) {
                    Text(stringResource(Res.string.confirm_reset))
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirmation = false }) {
                    Text(stringResource(Res.string.cancel))
                }
            }
        )
    }
}

@Preview
@Composable
fun SettingsScreenPreview() {
    SettingsView(
        onBackClick = {},
        onPlayerClick = {},
        onChallengesClick = {},
        onToysClick = {},
        onTimerClick = {},
        onResetClick = {}
    )
}