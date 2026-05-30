package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import com.example.mycity.data.City
import com.example.mycity.data.Recommendation
import com.example.mycity.data.Screen
import com.example.mycity.data.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun selectCity(city: City) {
        _uiState.value =
            _uiState.value.copy(selectedCity = city, currentScreen = Screen.RECOMMENDATIONS)
    }

    fun selectRecommendation(recommendation: Recommendation) {
        _uiState.value =
            _uiState.value.copy(
                selectedRecommendation = recommendation,
                currentScreen = Screen.RECOMMENDATION_DETAIL
            )
    }

    fun navigateBack() {
        when (uiState.value.currentScreen) {
            Screen.RECOMMENDATION_DETAIL -> _uiState.value =
                _uiState.value.copy(currentScreen = Screen.RECOMMENDATIONS)

            Screen.RECOMMENDATIONS -> _uiState.value =
                _uiState.value.copy(currentScreen = Screen.CITIES)

            else -> {}
        }
    }
}