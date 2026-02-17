package com.example.artspace.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.artspace.R

@Composable
fun NavigationButtons(
    isFirst: Boolean,
    isLast: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        Button(
            onClick = onPrevious,
            enabled = !isFirst
        ) {
            Text(stringResource(R.string.previous))
        }

        Button(
            onClick = onNext,
            enabled = !isLast
        ) {
            Text(stringResource(R.string.next))
        }
    }
}
