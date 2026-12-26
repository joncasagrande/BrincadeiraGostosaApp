package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.model.Player
import com.joncasagrande.brincadeirasgostosas.model.Toy

class ToysComponent(
    componentContext: ComponentContext,
    val toyState: Value<List<Toy>>,
    val onBackClick: () -> Unit,
    val onAddClick: (Toy) -> Unit,
    val onToyUpdated: (Toy, Toy) -> Unit = { _, _ -> },
) : ComponentContext by componentContext {
    fun addToy(toy: Toy) {
        onAddClick(toy)
    }
    fun setToyActive(toy: Toy, isActive: Boolean) {
        toy.isActive.value = isActive
        onToyUpdated(toy, toy)
    }
}
