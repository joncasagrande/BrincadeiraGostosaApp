package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.joncasagrande.brincadeirasgostosas.compose.AddItemDialog
import com.joncasagrande.brincadeirasgostosas.compose.PlayerItem
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import com.joncasagrande.brincadeirasgostosas.navigation.PlayerComponent

@Composable
fun PlayerScreen(playerList: MutableList<Player>, component: PlayerComponent) {
    PlayerView(
        playerList,
        onBackClick = { component.onBackClick() },
        onAddPlayer = { component.onAddClick(it) },
        onDeletePlayer = { component.onRemoveClick(it) }
    )
}

@Composable
private fun PlayerView(
    playerList: MutableList<Player>,
    onBackClick: () -> Unit,
    onAddPlayer: (Player) -> Unit,
    onDeletePlayer: (Player) -> Unit,
) {

    var showAddDialog by remember { mutableStateOf(false) }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    Scaffold(
        // snackbarHost = snackBarHost,
        modifier =
            Modifier
                .padding(bottom = 48.dp)
                .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MediumTopAppBar(
                title = { Text("Players List") },
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    Button(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            )
        },
        bottomBar = {
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = DEFAULT_PADDING,
                        end = DEFAULT_PADDING,
                        bottom = DEFAULT_PADDING
                    ),
                onClick = {
                    showAddDialog = true
                }
            ) {
                Text("Add Player")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(top = paddingValues.calculateTopPadding())
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            if (playerList.isEmpty()) {
                item {
                    Text(
                        text = "No Players Added Yet",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(DEFAULT_PADDING),
                    )
                }
            }
            items(playerList) { player ->
                PlayerItem(
                    player = player,
                    onCheckedChange = { player.isActive = it }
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
                        Player(name, Orientation.from(orientation), Gender.from(gender), true)
                    playerList.add(newPlayer)
                    onAddPlayer(newPlayer)
                }
            )
        }
    }
}

@Preview
@Composable
fun PlayerScreenPreview() {
    PlayerView(
        playerList = mutableListOf(
            Player("Player 1", Orientation.HETEROSEXUAL, Gender.MALE, true)
        ),
        onBackClick = {},
        onAddPlayer = {},
        onDeletePlayer = {}
    )
}