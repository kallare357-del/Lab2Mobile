package com.example.artspace.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.artspace.model.Artwork

@Composable
fun ArtworkDescription(artwork: Artwork) {

    Column(
        modifier = Modifier.padding(8.dp)
    ) {

        Text(
            text = stringResource(artwork.titleRes),
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "${stringResource(artwork.authorRes)} (${stringResource(id = artwork.yearRes)})",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
