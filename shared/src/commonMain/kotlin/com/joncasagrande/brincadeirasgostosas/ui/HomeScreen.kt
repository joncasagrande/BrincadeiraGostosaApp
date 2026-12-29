package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.app_name
import brincadeirasgostosas.shared.generated.resources.how_to_play
import brincadeirasgostosas.shared.generated.resources.play_game
import brincadeirasgostosas.shared.generated.resources.settings
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.compose.utils.XXXL_PADDING
import com.joncasagrande.brincadeirasgostosas.events.HomeEvents
import com.joncasagrande.brincadeirasgostosas.navigation.HomeComponent
import org.jetbrains.compose.resources.stringResource

@Composable
fun HomeScreen(component: HomeComponent) {
    var showTutorial by remember(component) {
        mutableStateOf(component.shouldShowTutorial)
    }

    HomeView(
        onPlayClick = { component.onEvent(HomeEvents.onPlayClick) },
        onSettingsClick = { component.onEvent(HomeEvents.onSettingsClick) },
        onHowToPlayClick = { showTutorial = true },
        showTutorial = showTutorial,
        onTutorialDismiss = {
            showTutorial = false
            component.onTutorialCompleted()
        }
    )
}

@Composable
private fun HomeView(
    onPlayClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onHowToPlayClick: () -> Unit,
    showTutorial: Boolean,
    onTutorialDismiss: () -> Unit
){
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                style = MaterialTheme.typography.headlineLargeEmphasized,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                text = stringResource(Res.string.app_name),
                modifier = Modifier.padding(bottom = XXXL_PADDING)
            )


            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onPlayClick() }) {
                Text(stringResource(Res.string.play_game))
            }

            OutlinedButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = DEFAULT_PADDING),
                onClick = { onSettingsClick() },
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(stringResource(Res.string.settings), color = MaterialTheme.colorScheme.primary)
            }

            TextButton(onClick = onHowToPlayClick) {
                Text(stringResource(Res.string.how_to_play))
            }
        }
    }

    if (showTutorial) {
        TutorialDialog(onDismiss = onTutorialDismiss)
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeView(
        onPlayClick = {},
        onSettingsClick = {},
        onHowToPlayClick = {},
        showTutorial = false,
        onTutorialDismiss = {}
    )
}