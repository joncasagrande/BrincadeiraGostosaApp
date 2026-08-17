package com.joncasagrande.brincadeirasgostosas.route

sealed class AppRoute(val path: String) {
    data object Home : AppRoute(HOME)
    data object Player : AppRoute(PLAYERS)
    data object Timer : AppRoute(TIMER)
    data object Challenges : AppRoute(CHALLENGES)
    data class Details(val id: String) : AppRoute(CONFIGURATION) {
        companion object {
            fun create(id: String) = Details(id).path.replace("{id}", id)
        }
    }
    data class Actions(val id: String) : AppRoute("$ACTIONS/id") {
        companion object {
            fun create(id: String) = Details(id).path.replace("{id}", id)
        }
    }
}
