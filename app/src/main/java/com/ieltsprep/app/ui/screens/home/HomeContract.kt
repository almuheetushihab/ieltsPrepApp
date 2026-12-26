package com.ieltsprep.app.ui.screens.home

import com.ieltsprep.app.domain.model.DailyTask
import com.ieltsprep.app.domain.model.Word

enum class GreetingPeriod { MORNING, AFTERNOON, EVENING }

data class HomeUiState(
    val isLoading: Boolean = true,
    val userName: String = "",
    val greetingPeriod: GreetingPeriod = GreetingPeriod.MORNING,
    val streakDays: Int = 0,
    val daysToExam: Int? = null,
    val tasks: List<DailyTask> = emptyList(),
    val wordOfTheDay: Word? = null,
) {
    val completedCount: Int get() = tasks.count { it.isDone }
    val progress: Float get() = if (tasks.isEmpty()) 0f else completedCount.toFloat() / tasks.size
}

sealed interface HomeEvent {
    data class OnTaskChecked(val taskId: Long, val checked: Boolean) : HomeEvent
    data class OnTaskClick(val taskId: Long) : HomeEvent
    data object OnWordOfTheDayClick : HomeEvent
    data object OnQuickPracticeClick : HomeEvent
    data object OnNotificationsClick : HomeEvent
}
