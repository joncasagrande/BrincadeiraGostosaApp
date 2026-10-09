package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.pushNew
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.loadBundledChallenges
import com.joncasagrande.brincadeirasgostosas.model.Player
import kotlinx.serialization.Serializable

class RootComponent(
    val componentContext: ComponentContext
) : ComponentContext by componentContext {

    private val navigation = StackNavigation<Configuration>()

    private val listPlayer = mutableSetOf<Player>()
    private var nextActorIndex = 0
    private val _challenges = MutableValue<List<Challenge>>(emptyList())
    val challenges: Value<List<Challenge>> = _challenges
    private var challengesPreloaded = false

    suspend fun preloadChallenges() {
        if (!challengesPreloaded) {
            _challenges.value = loadBundledChallenges()
            challengesPreloaded = true
        }
    }

    val childStack = childStack(
        source = navigation,
        serializer = Configuration.serializer(),
        initialConfiguration = Configuration.Home,
        handleBackButton = true,
        childFactory = { configuration, context -> createChild(context, configuration) }
    )


    private fun createChild(
        context: ComponentContext,
        configuration: Configuration
    ): Child {
        return when (configuration) {
            is Configuration.Home -> Child.Home(
                HomeComponent(
                    componentContext = context,
                    onNavigateSettings = { navigation.pushNew(Configuration.Settings) },
                    onNavigatePlay = { navigation.pushNew(Configuration.Play) }
                )
            )

            is Configuration.Settings -> Child.Settings(
                SettingsComponent(
                    componentContext = context,
                    onBackClick = { navigation.pop() },
                    onPlayerClick = { navigation.pushNew(Configuration.Players) },
                    onChallengesClick = { navigation.pushNew(Configuration.Challenges) },
                    onResetClick = { navigation.pop() },
                )
            )

            is Configuration.Players -> Child.Players(
                PlayerComponent(
                    componentContext = context,
                    initialPlayers = listPlayer.toList(),
                    onBackClick = { navigation.pop() },
                    onAddClick = { player ->
                        listPlayer.add(player)
                    },
                    onRemoveClick = { player ->
                        listPlayer.remove(player)
                    }
                )
            )

            is Configuration.Challenges -> Child.Challenges(
                ChallengesComponent(
                    componentContext = context,
                    challengeState = challenges,
                    onBackClick = { navigation.pop() },
                    onAddClick = { player ->
                        listPlayer.add(player)
                    },
                    onRemoveClick = { player ->
                        listPlayer.remove(player)
                    }
                ),
                mutableListOf()
            )

            is Configuration.Play -> Child.Play(
                PlayComponent(
                    componentContext = context,
                    players = listPlayer.toList(),
                    challenges = challenges.value,
                    startingActorIndex = nextActorIndex,
                    onActorIndexChanged = { nextActorIndex = it },
                    onGoBack = { navigation.pop() }
                )
            )
        }
    }

    sealed class Child {
        class Home(val component: HomeComponent) : Child()
        class Settings(val component: SettingsComponent) : Child()
        class Players(val component: PlayerComponent) : Child()

        class Challenges(val component: ChallengesComponent, val listChallenges: MutableList<Challenge>) : Child()
        class Play(val component: PlayComponent) : Child()

        //class Play(val component: PlayComponent) : Child()
    }


    @Serializable
    sealed class Configuration {
        @Serializable
        data object Home : Configuration()

        @Serializable
        data object Settings : Configuration()
        @Serializable
        data object Players : Configuration()


        @Serializable
        data object Challenges : Configuration()

        @Serializable
        data object Play : Configuration()
    }
}