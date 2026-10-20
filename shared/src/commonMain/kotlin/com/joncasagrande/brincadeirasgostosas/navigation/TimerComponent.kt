package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext

class TimerComponent(
    componentContext: ComponentContext,
    val onBackClick: () -> Unit,
    val onStartTimer: (Int) -> Unit
) : ComponentContext by componentContext
