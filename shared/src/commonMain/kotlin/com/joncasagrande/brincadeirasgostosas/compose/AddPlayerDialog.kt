package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.add
import brincadeirasgostosas.shared.generated.resources.add_player
import brincadeirasgostosas.shared.generated.resources.cancel
import brincadeirasgostosas.shared.generated.resources.edit_player
import brincadeirasgostosas.shared.generated.resources.gender
import brincadeirasgostosas.shared.generated.resources.gender_female
import brincadeirasgostosas.shared.generated.resources.gender_male
import brincadeirasgostosas.shared.generated.resources.name
import brincadeirasgostosas.shared.generated.resources.orientation
import brincadeirasgostosas.shared.generated.resources.orientation_bisexual
import brincadeirasgostosas.shared.generated.resources.orientation_heterosexual
import brincadeirasgostosas.shared.generated.resources.orientation_homosexual
import brincadeirasgostosas.shared.generated.resources.save
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import org.jetbrains.compose.resources.stringResource

@Composable
fun AddItemDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String, String) -> Unit,
    player: Player? = null,
) {
    var name by remember(player) { mutableStateOf(player?.name.orEmpty()) }
    var orientationOption by remember(player) { mutableStateOf(player?.orientation) }
    var genderOption by remember(player) { mutableStateOf(player?.gender) }

    val orientationOptions = listOf(
        stringResource(Res.string.orientation_heterosexual),
        stringResource(Res.string.orientation_homosexual),
        stringResource(Res.string.orientation_bisexual)
    )
    val genderOptions = listOf(
        stringResource(Res.string.gender_male),
        stringResource(Res.string.gender_female)
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(stringResource(if (player == null) Res.string.add_player else Res.string.edit_player))
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(stringResource(Res.string.name)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                DropdownField(
                    label = stringResource(Res.string.orientation),
                    value = orientationOption?.let { orientationOptions[Orientation.entries.indexOf(it)] }.orEmpty(),
                    options = orientationOptions,
                    onOptionSelected = { selected ->
                        orientationOption = Orientation.entries.getOrNull(orientationOptions.indexOf(selected))
                    }
                )

                DropdownField(
                    label = stringResource(Res.string.gender),
                    value = genderOption?.let { genderOptions[Gender.entries.indexOf(it)] }.orEmpty(),
                    options = genderOptions,
                    onOptionSelected = { selected ->
                        genderOption = Gender.entries.getOrNull(genderOptions.indexOf(selected))
                    }
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    orientationOption?.let { orientation ->
                        genderOption?.let { gender ->
                            onAdd(name, orientation.getOrientationString(), gender.description)
                        }
                    }
                    onDismiss()
                },
                enabled = name.isNotBlank() &&
                        orientationOption != null &&
                        genderOption != null
            ) {
                Text(stringResource(if (player == null) Res.string.add else Res.string.save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(Res.string.cancel))
            }
        }
    )
}