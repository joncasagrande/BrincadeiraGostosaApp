package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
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
import brincadeirasgostosas.shared.generated.resources.time_up
import brincadeirasgostosas.shared.generated.resources.try_again
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.joncasagrande.brincadeirasgostosas.compose.ChallengePlayCard
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.rememberTimerAlert
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.navigation.PlayComponent
import com.joncasagrande.brincadeirasgostosas.navigation.PlayStatus
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun PlayScreen(component: PlayComponent) {
    val state by component.state.subscribeAsState()
    val isLastCategory = state.category == Categories.entries.last()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    val playTimerAlert = rememberTimerAlert()

    LaunchedEffect(state.isTimerRunning) {
        while (component.state.value.isTimerRunning) {
            delay(250)
            component.updateTimer()
        }
    }

    LaunchedEffect(state.timerRemainingSeconds) {
        if (state.timerRemainingSeconds == 0) {
            playTimerAlert()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = state.category?.description ?: stringResource(Res.string.play),
                        color = state.round?.challenge?.getChallengeColor()
                            ?: MaterialTheme.colorScheme.onSurface
                    )
                },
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
                        val challengeColor = round.challenge.getChallengeColor()
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                ChallengePlayCard(
                                    round = round,
                                    isLastCategory = isLastCategory,
                                    nextCategory = component::nextChallenge
                                )
                                state.timerRemainingSeconds?.let { remainingSeconds ->
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = DEFAULT_PADDING)
                                            .border(
                                                border = BorderStroke(2.dp, challengeColor),
                                                shape = MaterialTheme.shapes.medium
                                            )
                                            .padding(vertical = DEFAULT_PADDING),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = if (remainingSeconds == 0) {
                                                stringResource(Res.string.time_up)
                                            } else {
                                                "${(remainingSeconds / 60).toString().padStart(2, '0')}:" +
                                                    (remainingSeconds % 60).toString().padStart(2, '0')
                                            },
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = challengeColor,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }

                            OutlinedButton(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(all = DEFAULT_PADDING),
                                onClick = component::nextCategory,
                                border = BorderStroke(2.dp,
                                    state.round?.challenge?.getChallengeColor() ?: MaterialTheme.colorScheme.onSurface),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = Color.Transparent,
                                    contentColor = state.round?.challenge?.getChallengeColor()
                                        ?: MaterialTheme.colorScheme.onSurface
                                )
                            ) {
                                Text(
                                    stringResource(
                                        if (isLastCategory) Res.string.finish
                                        else Res.string.next_category
                                    )
                                )
                            }
                        }
                    }
                }

                PlayStatus.NEEDS_PLAYERS -> {
                    Text(
                        text = stringResource(Res.string.need_two_active_players),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }

                PlayStatus.NO_COMPATIBLE_CHALLENGE -> {
                    Text(
                        text = stringResource(Res.string.no_compatible_challenge),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = component::nextChallenge
                    ) {
                        Text(stringResource(Res.string.try_again))
                    }
                    OutlinedButton(
                        modifier = Modifier
                            .fillMaxWidth(),
                        onClick = component::nextCategory,
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.Transparent,
                            contentColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(stringResource(if (isLastCategory) Res.string.finish else Res.string.next_category))
                    }
                }

                PlayStatus.FINISHED -> {
                    Text(
                        text = stringResource(Res.string.game_completed),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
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
