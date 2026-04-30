package org.dermalyzer.feature.home.domain.model

enum class SafetyLevel(val rating: Int) {
    SAFE(1),
    GENERALLY_SAFE(2),
    MODERATE(3),
    CAUTION(4),
    AVOID(5);

    companion object {
        fun fromRating(rating: Int): SafetyLevel =
            entries.first { it.rating == rating }
    }
}
