package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.back
import brincadeirasgostosas.shared.generated.resources.finish
import brincadeirasgostosas.shared.generated.resources.ic_chevron_left
import brincadeirasgostosas.shared.generated.resources.game_completed
import brincadeirasgostosas.shared.generated.resources.need_two_active_players
import brincadeirasgostosas.shared.generated.resources.next_category
import brincadeirasgostosas.shared.generated.resources.next_challenge
import brincadeirasgostosas.shared.generated.resources.no_compatible_challenge
import brincadeirasgostosas.shared.generated.resources.play
import brincadeirasgostosas.shared.generated.resources.try_again
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.navigation.PlayComponent
import com.joncasagrande.brincadeirasgostosas.navigation.PlayStatus
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun PlayScreen(component: PlayComponent) {
    val state by component.state.subscribeAsState()
    val isLastCategory = state.category == Categories.entries.last()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    Scaffold(
        topBar = {
            MediumTopAppBar(
                title = { Text(state.category?.description ?: stringResource(Res.string.play)) },
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    IconButton(onClick = component::onBackClick) {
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
                .fillMaxSize()
                .padding(paddingValues)
                .padding(DEFAULT_PADDING),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            when (state.status) {
                PlayStatus.READY -> {
                    val round = state.round
                    if (round != null) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth().padding(bottom = DEFAULT_PADDING)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(round.challenge.getChallengeColor())
                                    .padding(DEFAULT_PADDING),
                            ) {
                                Text(
                                    text = round.actor.name,
                                    style = MaterialTheme.typography.headlineSmall
                                )
                                Text(
                                    text = round.challenge.text.replace(
                                        "{player}",
                                        round.target.name,
                                        ignoreCase = true
                                    ),
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.padding(vertical = DEFAULT_PADDING)
                                )
                            }
                        }
                    }
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = component::nextChallenge
                    ) {
                        Text(stringResource(Res.string.next_challenge))
                    }
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = component::nextCategory
                    ) {
                        Text(stringResource(if (isLastCategory) Res.string.finish else Res.string.next_category))
                    }
                }

                PlayStatus.NEEDS_PLAYERS -> {
                    Text(stringResource(Res.string.need_two_active_players))
                }

                PlayStatus.NO_COMPATIBLE_CHALLENGE -> {
                    Text(stringResource(Res.string.no_compatible_challenge))
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = component::nextChallenge
                    ) {
                        Text(stringResource(Res.string.try_again))
                    }
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = component::nextCategory
                    ) {
                        Text(stringResource(if (isLastCategory) Res.string.finish else Res.string.next_category))
                    }
                }

                PlayStatus.FINISHED -> {
                    Text(stringResource(Res.string.game_completed))
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = component::onBackClick
                    ) {
                        Text(stringResource(Res.string.back))
                    }
                }
            }
        }
    }
}
