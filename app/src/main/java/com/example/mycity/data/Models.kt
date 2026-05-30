package com.example.mycity.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/** Available layout for various devices. */
enum class Layout {
    SINGLE, SPLIT
}

/**
 * Available screens on multiscreen devices.
 *
 * Expanded devices will see a combination of CITIES and RECOMMENDATIONS/RECOMMENDATION_DETAIL
 */
enum class Screen {
    CITIES, RECOMMENDATIONS, RECOMMENDATION_DETAIL
}

class Recommendation(
    @param:StringRes val nameRes: Int,
    @param:StringRes val categoryRes: Int,
    @param:StringRes val descriptionRes: Int,
    @param:StringRes val contentRes: Int,
)

class City(
    @param:StringRes val nameRes: Int,
    @param:DrawableRes val imageRes: Int,
    val recommendations: List<Recommendation>
)