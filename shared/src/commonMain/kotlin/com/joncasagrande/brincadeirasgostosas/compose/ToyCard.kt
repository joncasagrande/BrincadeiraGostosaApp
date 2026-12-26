package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.model.Toy

@Composable
fun ToyCard(
    toy: Toy,
    onClick: () -> Unit,
    onCheckedChange: (checked: Boolean) -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(DEFAULT_PADDING),
            contentAlignment = Alignment.Center
        ) {
            Column {
                Text(
                    text = toy.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Switch(
                    checked = toy.isActive.value,
                    onCheckedChange = onCheckedChange
                )
            }
        }
    }
}