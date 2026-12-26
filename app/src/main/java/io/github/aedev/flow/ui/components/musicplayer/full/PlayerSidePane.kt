package io.github.aedev.flow.ui.components.musicplayer.full

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** The permanent lyrics pane beside the player on wide windows. */
@Composable
internal fun PlayerSidePane(
    lyricsBackdrop: Color,
    modifier: Modifier = Modifier,
    lyrics: @Composable () -> Unit,
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(12.dp)
                    .clip(MaterialTheme.shapes.large)
                    .background(lyricsBackdrop),
        ) {
            lyrics()
        }
    }
}
