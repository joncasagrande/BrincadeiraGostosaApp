package com.joncasagrande.brincadeirasgostosas.events

sealed interface HomeEvents {
    data object onSettingsClick: HomeEvents
    data object onPlayClick: HomeEvents
}