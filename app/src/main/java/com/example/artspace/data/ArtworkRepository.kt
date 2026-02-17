package com.example.artspace.data

import com.example.artspace.R
import com.example.artspace.model.Artwork

object ArtworkRepository {

    val artworks = listOf(
        Artwork(
            imageRes = R.drawable.art1,
            titleRes = R.string.art1_title,
            authorRes = R.string.art1_author,
            yearRes = R.string.art1_year
        ),
        Artwork(
            imageRes = R.drawable.art2,
            titleRes = R.string.art2_title,
            authorRes = R.string.art2_author,
            yearRes = R.string.art2_year
        ),
        Artwork(
            imageRes = R.drawable.art3,
            titleRes = R.string.art3_title,
            authorRes = R.string.art3_author,
            yearRes = R.string.art3_year
        )
    )
}
