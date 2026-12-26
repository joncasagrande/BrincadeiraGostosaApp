package com.joncasagrande.brincadeirasgostosas

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.joncasagrande.brincadeirasgostosas.navigation.RootComponent
import com.joncasagrande.brincadeirasgostosas.ui.ChallengeScreen
import com.joncasagrande.brincadeirasgostosas.ui.HomeScreen
import com.joncasagrande.brincadeirasgostosas.ui.PlayScreen
import com.joncasagrande.brincadeirasgostosas.ui.PlayerScreen
import com.joncasagrande.brincadeirasgostosas.ui.SettingsScreen
import com.joncasagrande.brincadeirasgostosas.ui.TimerScreen
import com.joncasagrande.brincadeirasgostosas.ui.ToysScreen

@Composable
fun App(root: RootComponent) {
    LaunchedEffect(root) {
        root.preloadChallenges()
    }
    BrincadeirasGostosasTheme {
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
                    PlayerScreen(instance.component)
                }
                is RootComponent.Child.Challenges -> {
                    ChallengeScreen(instance.component)
                }
                is RootComponent.Child.Play -> {
                    PlayScreen(instance.component)
                }

                is RootComponent.Child.Timer -> {
                    TimerScreen(instance.component)
                }
                is RootComponent.Child.Toys -> {
                    ToysScreen(instance.component)
                }
            }
        }
    }
}