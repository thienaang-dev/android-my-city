package com.example.mycity.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.ui.ViewModel
import com.example.mycity.ui.components.Recommendation

@Composable
fun RecommendationDetails(viewModel: ViewModel, modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val recommendation = uiState.selectedRecommendation

    Recommendation(recommendation = recommendation, modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun RecommendationDetailsPreview() {
    RecommendationDetails(viewModel = viewModel())
}
