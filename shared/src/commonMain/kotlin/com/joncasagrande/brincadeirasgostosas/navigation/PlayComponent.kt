package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext

class PlayComponent(
    componentContext: ComponentContext,
    private val onGoBack: () -> Unit
) : ComponentContext by componentContext {

}