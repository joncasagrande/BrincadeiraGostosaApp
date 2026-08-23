package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation

@Composable
fun AddItemDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String, String) -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var orientationOption by remember { mutableStateOf("") }
    var genderOption by remember { mutableStateOf("") }

    val orientation = Orientation.entries
    val gender = Gender.entries

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Add Player")
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                DropdownField(
                    label = "Orientation",
                    value = orientationOption,
                    options = orientation.map { it.getOrientationString() },
                    onOptionSelected = { orientationOption = it }
                )

                DropdownField(
                    label = "Gender",
                    value = genderOption,
                    options = gender.map { it.getGenderString() },
                    onOptionSelected = { genderOption = it }
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onAdd(name, orientationOption, genderOption)
                    onDismiss()
                },
                enabled = name.isNotBlank() &&
                        orientationOption.isNotBlank() &&
                        genderOption.isNotBlank()
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}