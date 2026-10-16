package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry

internal fun testComponentContext() = DefaultComponentContext(LifecycleRegistry())
