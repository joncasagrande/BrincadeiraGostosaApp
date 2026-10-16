package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.add_player
import brincadeirasgostosas.shared.generated.resources.back
import brincadeirasgostosas.shared.generated.resources.ic_chevron_left
import brincadeirasgostosas.shared.generated.resources.no_players_added
import brincadeirasgostosas.shared.generated.resources.players_list
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.joncasagrande.brincadeirasgostosas.compose.AddItemDialog
import com.joncasagrande.brincadeirasgostosas.compose.PlayerItem
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import com.joncasagrande.brincadeirasgostosas.navigation.PlayerComponent
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun PlayerScreen(component: PlayerComponent) {
    val playerList by component.players.subscribeAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    Scaffold(
        // snackbarHost = snackBarHost,
        modifier =
            Modifier
                .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MediumTopAppBar(
                title = { Text(stringResource(Res.string.players_list)) },
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    IconButton(onClick = { component.onBackClick() }) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_chevron_left),
                            contentDescription = stringResource(Res.string.back)
                        )
                    }
                }
            )
        },
        bottomBar = {
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(
                        start = DEFAULT_PADDING,
                        end = DEFAULT_PADDING,
                        bottom = DEFAULT_PADDING
                    ),
                onClick = {
                    showAddDialog = true
                }
            ) {
                Text(stringResource(Res.string.add_player))
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            if (playerList.isEmpty()) {
                item {
                    Text(
                        text = stringResource(Res.string.no_players_added),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(DEFAULT_PADDING),
                    )
                }
            }
            items(playerList) { player ->
                PlayerItem(
                    player = player,
                    onCheckedChange = { component.setPlayerActive(player, it) }
                )
            }
        }
        if (showAddDialog) {
            AddItemDialog(
                onDismiss = {
                    showAddDialog = false
                },
                onAdd = { name, orientation, gender ->
                    val newPlayer =
                        Player(name, Orientation.from(orientation), Gender.from(gender), mutableStateOf(true))
                    component.addPlayer(newPlayer)
                }
            )
        }
    }
}