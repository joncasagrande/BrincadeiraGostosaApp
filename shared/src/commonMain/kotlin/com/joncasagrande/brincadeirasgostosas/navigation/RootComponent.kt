package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.pushNew
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.GameDataStore
import com.joncasagrande.brincadeirasgostosas.model.Toy
import com.joncasagrande.brincadeirasgostosas.model.loadBundledChallenges
import kotlinx.serialization.Serializable

class RootComponent(
    val componentContext: ComponentContext
) : ComponentContext by componentContext {

    private val navigation = StackNavigation<Configuration>()

    private val dataStore = GameDataStore()
    private val listPlayer = dataStore.loadPlayers().toMutableList()
    private val _toys = MutableValue(dataStore.loadToys())
    private val toys: Value<List<Toy>> = _toys
    private var nextActorIndex = 0
    private var timerDurationSeconds = dataStore.loadTimerDurationSeconds()
    private var bundledChallenges: List<Challenge>? = null
    private val _challenges = MutableValue<List<Challenge>>(emptyList())
    val challenges: Value<List<Challenge>> = _challenges
    private var challengesPreloaded = false

    suspend fun preloadChallenges() {
        if (!challengesPreloaded) {
            val defaultChallenges = loadBundledChallenges()
            bundledChallenges = defaultChallenges
            val storedChallenges = dataStore.loadChallenges()
            val challenges = storedChallenges ?: defaultChallenges
            _challenges.value = challenges
            if (storedChallenges == null) {
                dataStore.saveChallenges(challenges)
            }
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
                    onNavigatePlay = { navigation.pushNew(Configuration.Play) },
                    shouldShowTutorial = !dataStore.hasCompletedTutorial(),
                    saveTutorialCompletion = dataStore::saveTutorialCompleted
                )
            )

            is Configuration.Settings -> Child.Settings(
                SettingsComponent(
                    componentContext = context,
                    onBackClick = { navigation.pop() },
                    onPlayerClick = { navigation.pushNew(Configuration.Players) },
                    onChallengesClick = { navigation.pushNew(Configuration.Challenges) },
                    onToysClick = { navigation.pushNew(Configuration.Toys) },
                    onTimerClick = { navigation.pushNew(Configuration.Timer) },
                    onResetClick = {
                        resetUserData()
                        navigation.pop()
                    },
                )
            )

            is Configuration.Players -> Child.Players(
                PlayerComponent(
                    componentContext = context,
                    initialPlayers = listPlayer.toList(),
                    onBackClick = { navigation.pop() },
                    onAddClick = { player ->
                        if (player !in listPlayer) listPlayer.add(player)
                        dataStore.savePlayers(listPlayer)
                    },
                    onRemoveClick = { player ->
                        listPlayer.remove(player)
                        dataStore.savePlayers(listPlayer)
                    },
                    onPlayerUpdated = { previousPlayer, updatedPlayer ->
                        val playerIndex = listPlayer.indexOf(previousPlayer)
                        if (playerIndex >= 0) {
                            listPlayer[playerIndex] = updatedPlayer
                        }
                        dataStore.savePlayers(listPlayer)
                    }
                )
            )

            is Configuration.Challenges -> Child.Challenges(
                ChallengesComponent(
                    componentContext = context,
                    challengeState = challenges,
                    toyState = toys,
                    onBackClick = { navigation.pop() },
                    onAddClick = { challenge ->
                        _challenges.value += challenge
                        dataStore.saveChallenges(_challenges.value)
                    },
                    onUpdateClick = { challenge ->
                        val index = _challenges.value.indexOfFirst { it.id == challenge.id }
                        check(index >= 0) { "Cannot update missing challenge: ${challenge.id}" }
                        _challenges.value = _challenges.value.toMutableList().apply {
                            set(index, challenge)
                        }
                        dataStore.saveChallenges(_challenges.value)
                    },
                    onRemoveClick = { challenge ->
                        _challenges.value -= challenge
                        dataStore.saveChallenges(_challenges.value)
                    }
                ),
                mutableListOf()
            )

            is Configuration.Play -> {
                val playComponent = PlayComponent(
                    componentContext = context,
                    players = listPlayer.toList(),
                    challenges = challenges.value,
                    availableToys = toys.value,
                    timerDurationSeconds = timerDurationSeconds,
                    startingActorIndex = nextActorIndex,
                    onActorIndexChanged = { nextActorIndex = it },
                    onGoBack = { navigation.pop() }
                )
                Child.Play(playComponent)
            }

            is Configuration.Timer -> Child.Timer(
                TimerComponent(
                    componentContext = context,
                    initialDurationSeconds = timerDurationSeconds,
                    onBackClick = { navigation.pop() },
                    onSaveDuration = { durationSeconds ->
                        dataStore.saveTimerDurationSeconds(durationSeconds)
                        timerDurationSeconds = durationSeconds
                        navigation.pop()
                    }
                )
            )

            is Configuration.Toys -> Child.Toys(
                ToysComponent(
                    componentContext = context,
                    toyState = toys,
                    onBackClick = { navigation.pop() },
                    onAddClick = { toy ->
                        _toys.value += toy
                        dataStore.saveToys(_toys.value)
                    },
                    onToyUpdated = { previousToy, updatedToy ->
                        val toyIndex = _toys.value.indexOf(previousToy)
                        if (toyIndex >= 0) {
                            _toys.value[toyIndex].isActive = updatedToy.isActive
                        }
                        dataStore.saveToys(_toys.value)
                    }
                )
            )
        }
    }

    private fun resetUserData() {
        listPlayer.clear()
        dataStore.savePlayers(listPlayer)
        val defaultToys = Toy.defaultToys()
        _toys.value = defaultToys
        dataStore.saveToys(defaultToys)

        timerDurationSeconds = GameDataStore.DEFAULT_TIMER_DURATION_SECONDS
        dataStore.saveTimerDurationSeconds(timerDurationSeconds)

        val defaultChallenges = bundledChallenges
        if (defaultChallenges == null) {
            _challenges.value = emptyList()
            dataStore.clearChallenges()
        } else {
            _challenges.value = defaultChallenges
            dataStore.saveChallenges(defaultChallenges)
        }
    }

    sealed class Child {
        class Home(val component: HomeComponent) : Child()
        class Settings(val component: SettingsComponent) : Child()
        class Players(val component: PlayerComponent) : Child()

        class Challenges(val component: ChallengesComponent, val listChallenges: MutableList<Challenge>) : Child()
        class Play(val component: PlayComponent) : Child()
        class Timer(val component: TimerComponent) : Child()
        class Toys(val component: ToysComponent) : Child()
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

        @Serializable
        data object Timer : Configuration()

        @Serializable
        data object Toys : Configuration()
    }
}