package com.kaloo.frontend.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Rama "Racha" — acepta schema del frontend y aliases usados por backends Kaloo. */
@Serializable
data class UserStreak(
    val username: String = "",
    @SerialName("currentStreak") val currentStreakField: Int? = null,
    @SerialName("current") val current: Int? = null,
    @SerialName("longestStreak") val longestStreakField: Int? = null,
    @SerialName("best") val best: Int? = null,
    @SerialName("totalCheckIns") val totalCheckInsField: Int? = null,
    @SerialName("totalDays") val totalDays: Int? = null,
    val lastCheckIn: String? = null,
    val message: String? = null
) {
    val currentStreak: Int
        get() = currentStreakField ?: current ?: 0

    val longestStreak: Int
        get() = longestStreakField ?: best ?: 0

    val totalCheckIns: Int
        get() = totalCheckInsField ?: totalDays ?: 0
}

@Serializable
data class CheckInRequest(
    val username: String,
    val latitude: Double? = null,
    val longitude: Double? = null
)
