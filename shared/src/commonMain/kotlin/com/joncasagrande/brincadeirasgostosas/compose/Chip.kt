package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.joncasagrande.brincadeirasgostosas.compose.utils.BORDER_DEFAULT
import com.joncasagrande.brincadeirasgostosas.compose.utils.XL_CORNER_RADIUS

@Composable
fun Chip(text: String, enabled: Boolean = false, onClick: () -> Unit= {}) {
    SuggestionChip(
        modifier =
            Modifier
                .focusProperties {
                    canFocus = false
                },
        enabled = enabled,
        border =
            SuggestionChipDefaults.suggestionChipBorder(
                enabled = true,
                borderWidth = BORDER_DEFAULT,
                borderColor = Color.White,
            ),
        shape = RoundedCornerShape(XL_CORNER_RADIUS),
        onClick = onClick,
        colors =
            SuggestionChipDefaults.suggestionChipColors(
                containerColor = Color.Unspecified,
            ),
        label = { Text(text = text, color = Color.White) },
    )

}

@Preview
@Composable
fun ChipPreview() {
    Chip(text = "Sample Chip", onClick = {})
}