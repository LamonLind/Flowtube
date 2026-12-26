package io.github.aedev.flow.ui.components.musicplayer.lyrics

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import io.github.aedev.flow.R

@Composable
internal fun LyricsPanelStatus(
    isLoading: Boolean,
    accentColor: Color,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (isLoading) {
        CircularProgressIndicator(color = accentColor, modifier = modifier)
    } else {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier) {
            Text(
                text = stringResource(R.string.lyrics_load_failed),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyLarge,
            )
            TextButton(onClick = onRetry) {
                Text(stringResource(R.string.retry))
            }
        }
    }
}
