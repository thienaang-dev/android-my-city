package com.example.mycity.data

data class UiState(
    val cities: List<City> = DataProvider.cities,
    val selectedCity: City = DataProvider.cities.first(),
    val selectedRecommendation: Recommendation = DataProvider.cities.first().recommendations.first(),
    val currentScreen: Screen = Screen.CITIES
)