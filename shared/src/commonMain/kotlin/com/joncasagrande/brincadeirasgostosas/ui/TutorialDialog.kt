package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.tutorial_done
import brincadeirasgostosas.shared.generated.resources.tutorial_next
import brincadeirasgostosas.shared.generated.resources.tutorial_skip
import brincadeirasgostosas.shared.generated.resources.tutorial_step_four_description
import brincadeirasgostosas.shared.generated.resources.tutorial_step_four_title
import brincadeirasgostosas.shared.generated.resources.tutorial_step_one_description
import brincadeirasgostosas.shared.generated.resources.tutorial_step_one_title
import brincadeirasgostosas.shared.generated.resources.tutorial_step_three_description
import brincadeirasgostosas.shared.generated.resources.tutorial_step_three_title
import brincadeirasgostosas.shared.generated.resources.tutorial_step_two_description
import brincadeirasgostosas.shared.generated.resources.tutorial_step_two_title
import brincadeirasgostosas.shared.generated.resources.tutorial_swipe_hint
import brincadeirasgostosas.shared.generated.resources.tutorial_title
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource

private const val TUTORIAL_STEP_COUNT = 4

@Composable
fun TutorialDialog(onDismiss: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { TUTORIAL_STEP_COUNT })
    val coroutineScope = rememberCoroutineScope()
    val lastStep = pagerState.currentPage == TUTORIAL_STEP_COUNT - 1

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.tutorial_title)) },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp),
                    pageSpacing = 12.dp
                ) { page ->
                    val (title, description) = when (page) {
                        0 -> stringResource(Res.string.tutorial_step_one_title) to
                            stringResource(Res.string.tutorial_step_one_description)
                        1 -> stringResource(Res.string.tutorial_step_two_title) to
                            stringResource(Res.string.tutorial_step_two_description)
                        2 -> stringResource(Res.string.tutorial_step_three_title) to
                            stringResource(Res.string.tutorial_step_three_description)
                        else -> stringResource(Res.string.tutorial_step_four_title) to
                            stringResource(Res.string.tutorial_step_four_description)
                    }

                    Card(
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = description,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(TUTORIAL_STEP_COUNT) { index ->
                        Box(
                            modifier = Modifier
                                .size(if (index == pagerState.currentPage) 8.dp else 6.dp)
                                .background(
                                    color = if (index == pagerState.currentPage) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.outline
                                    },
                                    shape = CircleShape
                                )
                        )
                    }
                }

                Text(
                    text = stringResource(Res.string.tutorial_swipe_hint),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (lastStep) {
                        onDismiss()
                    } else {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                }
            ) {
                Text(
                    stringResource(
                        if (lastStep) Res.string.tutorial_done else Res.string.tutorial_next
                    )
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(Res.string.tutorial_skip))
            }
        }
    )
}
