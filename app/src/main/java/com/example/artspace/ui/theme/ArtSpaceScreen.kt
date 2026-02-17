package com.example.artspace.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.artspace.data.ArtworkRepository

@Composable
fun ArtSpaceScreen() {

    val artworks = ArtworkRepository.artworks

    var currentIndex by rememberSaveable { mutableStateOf(0) }

    val isFirst = currentIndex == 0
    val isLast = currentIndex == artworks.lastIndex

    val currentArtwork = artworks[currentIndex]

    val orientation = LocalConfiguration.current.orientation

    if (orientation == Configuration.ORIENTATION_LANDSCAPE) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            ArtworkImage(
                artwork = currentArtwork,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                ArtworkDescription(currentArtwork)

                NavigationButtons(
                    isFirst = isFirst,
                    isLast = isLast,
                    onPrevious = { currentIndex-- },
                    onNext = { currentIndex++ }
                )
            }
        }

    } else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {

            ArtworkImage(currentArtwork)

            ArtworkDescription(currentArtwork)

            NavigationButtons(
                isFirst = isFirst,
                isLast = isLast,
                onPrevious = { currentIndex-- },
                onNext = { currentIndex++ }
            )
        }
    }
}
