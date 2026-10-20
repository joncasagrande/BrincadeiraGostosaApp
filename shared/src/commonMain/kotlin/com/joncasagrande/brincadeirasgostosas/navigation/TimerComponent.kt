package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext

class TimerComponent(
    componentContext: ComponentContext,
    val initialDurationSeconds: Int,
    val onBackClick: () -> Unit,
    val onSaveDuration: (Int) -> Unit
) : ComponentContext by componentContext
