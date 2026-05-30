package com.example.mycity.ui.layouts

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.data.Screen
import com.example.mycity.ui.ViewModel
import com.example.mycity.ui.screens.Cities
import com.example.mycity.ui.screens.RecommendationDetails
import com.example.mycity.ui.screens.Recommendations

@Composable
fun Single(viewModel: ViewModel, modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when (uiState.currentScreen) {
        Screen.RECOMMENDATIONS -> Recommendations(
            viewModel = viewModel,
            modifier = modifier.fillMaxSize()
        )

        Screen.RECOMMENDATION_DETAIL -> RecommendationDetails(
            viewModel = viewModel,
            modifier = modifier.fillMaxSize()
        )

        else -> Cities(
            viewModel = viewModel,
            modifier = modifier.fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SinglePreview() {
    Single(viewModel = viewModel())
}
