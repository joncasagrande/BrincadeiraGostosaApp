package com.joncasagrande.brincadeirasgostosas.ui


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.joncasagrande.brincadeirasgostosas.navigation.PlayComponent

@Composable
fun PlayScreen(component: PlayComponent) {
    PlayScreen()
}

@Composable
@Preview
private fun PlayScreen(){
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Play Time")
    }
}
