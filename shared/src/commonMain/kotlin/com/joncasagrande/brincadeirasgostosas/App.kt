package com.joncasagrande.brincadeirasgostosas

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.joncasagrande.brincadeirasgostosas.navigation.RootComponent
import com.joncasagrande.brincadeirasgostosas.ui.HomeScreen
import com.joncasagrande.brincadeirasgostosas.ui.PlayerScreen
import com.joncasagrande.brincadeirasgostosas.ui.SettingsScreen

@Composable
fun App(root: RootComponent) {
    MaterialTheme {
        val childStack by root.childStack.subscribeAsState()
        Children(
            stack = childStack,
        ) { child ->
            when (val instance = child.instance) {
                is RootComponent.Child.Home -> {
                    HomeScreen(instance.component)
                }

                is RootComponent.Child.Settings -> {
                    SettingsScreen(instance.component)
                }

                is RootComponent.Child.Players -> {
                    PlayerScreen(playerList = instance.listPlayers, instance.component)
                }
                /*is RootComponent.Child.Challenges -> {
                    ChallengeScreen(instance.component)
                    // PlayerScreen(playerList = instance.listPlayers, instance.component)
                }*/

                else -> {
                    // Handle other child components if needed
                }
                /*is RootComponent.Child.Play -> {
                    PlayScreen(instance.component)
                }*/
            }
        }
    }
}