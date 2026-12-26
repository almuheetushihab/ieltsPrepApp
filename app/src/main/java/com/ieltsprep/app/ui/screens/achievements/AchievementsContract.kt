package com.ieltsprep.app.ui.screens.achievements

/** What the screen shows. Add fields as the screen grows. */
data class AchievementsUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface AchievementsEvent {
    data object Refresh : AchievementsEvent
}
