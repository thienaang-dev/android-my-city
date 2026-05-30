package com.example.mycity.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mycity.data.Recommendation

@Composable
fun Recommendation(recommendation: Recommendation, modifier: Modifier = Modifier) {

    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(horizontalArrangement = Arrangement.Center) {
            Text(
                stringResource(recommendation.nameRes),
                style = MaterialTheme.typography.displayMedium
            )
        }

        Text(
            stringResource(recommendation.categoryRes),
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            stringResource(recommendation.contentRes),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
