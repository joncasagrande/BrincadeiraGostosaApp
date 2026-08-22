package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.pushNew
import kotlinx.serialization.Serializable

class RootComponent(
    val componentContext: ComponentContext
) : ComponentContext by componentContext {

    private val navigation = StackNavigation<Configuration>()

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
                    // onNavigatePlay = { navigation.pushNew(Configuration.Play) }
                )
            )

            is Configuration.Settings -> Child.Settings(
                SettingsComponent(
                    componentContext = context,
                    onBackClick = { navigation.pop() },
                    onNavigateSettings = { navigation.pop() },
                    onChallengesClick = { navigation.pop() },
                    onTimerClick = { navigation.pop() },
                    onResetClick = { navigation.pop() },
                )
            )

            /*is Configuration.Play -> Child.Play(
                PlayComponent(
                    componentContext = context,
                    onGoBack = { navigation.pop() }

                )
            )*/
        }
    }

    sealed class Child {
        class Home(val component: HomeComponent) : Child()
        class Settings(val component: SettingsComponent) : Child()
        //class Play(val component: PlayComponent) : Child()
    }


    @Serializable
    sealed class Configuration {
        @Serializable
        data object Home : Configuration()

        @Serializable
        data object Settings : Configuration()

       /* @Serializable
        data object Play : Configuration()*/
    }
}