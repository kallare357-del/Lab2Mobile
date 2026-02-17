package com.example.artspace.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.artspace.model.Artwork
import com.example.artspace.R

@Composable
fun ArtworkImage(
    artwork: Artwork,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Image(
            painter = painterResource(artwork.imageRes),
            contentDescription = stringResource(R.string.image_description),
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )
    }
}
