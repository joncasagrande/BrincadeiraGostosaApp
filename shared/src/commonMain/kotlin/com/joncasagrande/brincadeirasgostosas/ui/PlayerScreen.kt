package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.joncasagrande.brincadeirasgostosas.compose.utils.SMALL_SPACE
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
    var playerBeingEdited by remember { mutableStateOf<Player?>(null) }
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
        if (playerList.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(Res.string.no_players_added),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(DEFAULT_PADDING),
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentPadding = PaddingValues(DEFAULT_PADDING),
                horizontalArrangement = Arrangement.spacedBy(SMALL_SPACE),
                verticalArrangement = Arrangement.spacedBy(SMALL_SPACE)
            ) {
                items(playerList) { player ->
                    PlayerItem(
                        player = player,
                        onClick = { playerBeingEdited = player },
                        onCheckedChange = { component.setPlayerActive(player, it) }
                    )
                }
            }
        }
        if (showAddDialog || playerBeingEdited != null) {
            val editedPlayer = playerBeingEdited
            AddItemDialog(
                onDismiss = {
                    showAddDialog = false
                    playerBeingEdited = null
                },
                onAdd = { name, orientation, gender ->
                    val updatedPlayer =
                        Player(
                            name = name,
                            orientation = Orientation.from(orientation),
                            gender = Gender.from(gender),
                            isActive = editedPlayer?.isActive ?: mutableStateOf(true)
                        )
                    if (editedPlayer == null) {
                        component.addPlayer(updatedPlayer)
                    } else {
                        component.updatePlayer(editedPlayer, updatedPlayer)
                    }
                },
                player = editedPlayer
            )
        }
    }
}