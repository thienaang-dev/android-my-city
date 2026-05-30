package com.example.mycity.ui.layouts

import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mycity.data.Screen
import com.example.mycity.ui.ViewModel
import com.example.mycity.ui.screens.Cities
import com.example.mycity.ui.screens.RecommendationDetails
import com.example.mycity.ui.screens.Recommendations

@Composable
fun Split(viewModel: ViewModel, modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Row(modifier = modifier) {
        Cities(viewModel = viewModel, modifier = Modifier.weight(1f))

        when (uiState.currentScreen) {
            Screen.RECOMMENDATION_DETAIL -> RecommendationDetails(
                viewModel = viewModel,
                modifier = Modifier.weight(1f)
            )

            else -> Recommendations(viewModel = viewModel, modifier = Modifier.weight(1f))
        }
    }
}
