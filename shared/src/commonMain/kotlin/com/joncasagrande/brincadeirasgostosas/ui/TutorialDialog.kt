package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.tutorial_back
import brincadeirasgostosas.shared.generated.resources.tutorial_done
import brincadeirasgostosas.shared.generated.resources.tutorial_next
import brincadeirasgostosas.shared.generated.resources.tutorial_skip
import brincadeirasgostosas.shared.generated.resources.tutorial_step_one
import brincadeirasgostosas.shared.generated.resources.tutorial_step_three
import brincadeirasgostosas.shared.generated.resources.tutorial_step_two
import brincadeirasgostosas.shared.generated.resources.tutorial_title
import org.jetbrains.compose.resources.stringResource

@Composable
fun TutorialDialog(onDismiss: () -> Unit) {
    var step by remember { mutableStateOf(0) }
    val stepText = when (step) {
        0 -> stringResource(Res.string.tutorial_step_one)
        1 -> stringResource(Res.string.tutorial_step_two)
        else -> stringResource(Res.string.tutorial_step_three)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.tutorial_title)) },
        text = {
            Column {
                Text("${step + 1} / 3")
                Text(stepText, modifier = Modifier.padding(top = 12.dp))
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (step == 2) onDismiss() else step++
                }
            ) {
                Text(
                    stringResource(
                        if (step == 2) Res.string.tutorial_done else Res.string.tutorial_next
                    )
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    if (step == 0) onDismiss() else step--
                }
            ) {
                Text(
                    stringResource(
                        if (step == 0) Res.string.tutorial_skip else Res.string.tutorial_back
                    )
                )
            }
        }
    )
}
