package com.example.mycity.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.ui.ViewModel
import com.example.mycity.ui.components.CitiesList

@Composable
fun Cities(viewModel: ViewModel, modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CitiesList(cities = uiState.cities, viewModel = viewModel, modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun CitiesPreview() {
    Cities(viewModel = viewModel())
}
