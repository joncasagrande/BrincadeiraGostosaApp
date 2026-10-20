package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.back
import brincadeirasgostosas.shared.generated.resources.ic_chevron_left
import brincadeirasgostosas.shared.generated.resources.minutes
import brincadeirasgostosas.shared.generated.resources.seconds
import brincadeirasgostosas.shared.generated.resources.save_timer_duration
import brincadeirasgostosas.shared.generated.resources.timer_duration
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.navigation.TimerComponent
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun TimerScreen(component: TimerComponent) {
    var minutes by remember { mutableIntStateOf(component.initialDurationSeconds / 60) }
    var seconds by remember { mutableIntStateOf(component.initialDurationSeconds % 60) }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    Scaffold(
        topBar = {
            MediumTopAppBar(
                title = { Text(stringResource(Res.string.timer_duration)) },
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    IconButton(onClick = component.onBackClick) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_chevron_left),
                            contentDescription = stringResource(Res.string.back)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(DEFAULT_PADDING),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            DurationPickerRow(
                label = stringResource(Res.string.minutes),
                value = minutes,
                onDecrease = { minutes = (minutes - 1).coerceAtLeast(0) },
                onIncrease = { minutes = (minutes + 1).coerceAtMost(99) }
            )
            DurationPickerRow(
                label = stringResource(Res.string.seconds),
                value = seconds,
                onDecrease = { seconds = (seconds - 1).coerceAtLeast(0) },
                onIncrease = { seconds = (seconds + 1).coerceAtMost(59) }
            )
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = DEFAULT_PADDING),
                enabled = minutes > 0 || seconds > 0,
                onClick = { component.onSaveDuration(minutes * 60 + seconds) }
            ) {
                Text(stringResource(Res.string.save_timer_duration))
            }
        }
    }
}

@Composable
private fun DurationPickerRow(
    label: String,
    value: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = DEFAULT_PADDING),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("$value $label", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(DEFAULT_PADDING)) {
            OutlinedButton(onClick = onDecrease) {
                Text("-")
            }
            OutlinedButton(onClick = onIncrease) {
                Text("+")
            }
        }
    }
}
