package com.example.mycity.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mycity.data.Recommendation
import com.example.mycity.ui.ViewModel

@Composable
fun RecommendationsList(
    recommendations: List<Recommendation>,
    viewModel: ViewModel,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(recommendations) { recommendation ->
            RecommendationItem(
                recommendation = recommendation,
                onClick = { viewModel.selectRecommendation(it) })
        }
    }
}

@Composable
fun RecommendationItem(
    recommendation: Recommendation,
    onClick: (Recommendation) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        onClick = { onClick(recommendation) }) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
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
                stringResource(recommendation.descriptionRes),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
