package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.model.Player


@Composable
fun PlayerItem(player: Player, onCheckedChange: (checked: Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(player.isActive.value) }
            .padding(horizontal = DEFAULT_PADDING, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = player.name,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = player.getSubtitleString(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.width(DEFAULT_PADDING))

        Switch(
            checked = player.isActive.value,
            onCheckedChange = { player.isActive.value = it }
        )
    }
}

@Preview
@Composable
fun PlayerItemPreview() {
    PlayerItem(
        player = Player(
            name = "John Doe",
            orientation = com.joncasagrande.brincadeirasgostosas.model.Orientation.HETEROSEXUAL,
            gender = com.joncasagrande.brincadeirasgostosas.model.Gender.MALE
        ),
        onCheckedChange = {}
    )
}