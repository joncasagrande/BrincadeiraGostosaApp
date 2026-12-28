package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.add
import brincadeirasgostosas.shared.generated.resources.add_toys
import brincadeirasgostosas.shared.generated.resources.back
import brincadeirasgostosas.shared.generated.resources.cancel
import brincadeirasgostosas.shared.generated.resources.ic_add
import brincadeirasgostosas.shared.generated.resources.ic_chevron_left
import brincadeirasgostosas.shared.generated.resources.name
import brincadeirasgostosas.shared.generated.resources.no_toys_added
import brincadeirasgostosas.shared.generated.resources.toys
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.joncasagrande.brincadeirasgostosas.compose.ToyCard
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.compose.utils.SMALL_SPACE
import com.joncasagrande.brincadeirasgostosas.model.Toy
import com.joncasagrande.brincadeirasgostosas.navigation.ToysComponent
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun ToysScreen(component: ToysComponent) {
    val toys by component.toyState.subscribeAsState()
    var toyBeingEdited by remember { mutableStateOf<Toy?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            MediumTopAppBar(
                title = { Text(stringResource(Res.string.toys)) },
                navigationIcon = {
                    IconButton(onClick = component.onBackClick) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_chevron_left),
                            contentDescription = stringResource(Res.string.back)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showAddDialog = true }) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_add),
                            contentDescription = stringResource(Res.string.add_toys)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        if (toys.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(Res.string.no_toys_added),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(DEFAULT_PADDING),
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(DEFAULT_PADDING),
                horizontalArrangement = Arrangement.spacedBy(SMALL_SPACE),
                verticalArrangement = Arrangement.spacedBy(SMALL_SPACE)
            ) {
                items(toys) { toy ->
                    ToyCard(
                        toy,
                        onClick = { toyBeingEdited = toy },
                        onCheckedChange = { component.setToyActive(toy, it) }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AddToyDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { name ->
                component.addToy(Toy(name = name.trim()))
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun AddToyDialog(
    onDismiss: () -> Unit,
    onAdd: (String) -> Unit
) {
    var name by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.add_toys)) },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(stringResource(Res.string.name)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            Button(
                onClick = { onAdd(name) },
                enabled = name.isNotBlank()
            ) {
                Text(stringResource(Res.string.add))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(Res.string.cancel))
            }
        }
    )
}
