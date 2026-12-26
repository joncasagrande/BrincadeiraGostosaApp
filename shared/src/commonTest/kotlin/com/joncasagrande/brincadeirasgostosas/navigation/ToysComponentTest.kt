package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.value.MutableValue
import com.joncasagrande.brincadeirasgostosas.model.Toy
import kotlin.test.Test
import kotlin.test.assertEquals

class ToysComponentTest {

    @Test
    fun addToyInvokesAddCallback() {
        val addedToys = mutableListOf<Toy>()
        val toy = Toy("Vibrator")
        val component = ToysComponent(
            componentContext = testComponentContext(),
            toyState = MutableValue<List<Toy>>(emptyList()),
            onBackClick = {},
            onAddClick = { addedToys += it }
        )

        component.addToy(toy)

        assertEquals(listOf(toy), addedToys)
    }

    @Test
    fun settingToyActiveUpdatesStateAndInvokesCallback() {
        val toy = Toy("Vibrator")
        val updates = mutableListOf<Pair<Toy, Toy>>()
        val component = ToysComponent(
            componentContext = testComponentContext(),
            toyState = MutableValue(listOf(toy)),
            onBackClick = {},
            onAddClick = {},
            onToyUpdated = { previous, updated -> updates += previous to updated }
        )

        component.setToyActive(toy, false)

        assertEquals(false, toy.isActive.value)
        assertEquals(listOf(toy to toy), updates)
    }
}
