package com.example.mycity.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.ui.ViewModel
import com.example.mycity.ui.components.RecommendationsList

@Composable
fun Recommendations(viewModel: ViewModel, modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RecommendationsList(
        recommendations = uiState.selectedCity.recommendations,
        viewModel = viewModel,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun RecommendationsPreview() {
    Recommendations(viewModel = viewModel())
}