package com.ieltsprep.app.ui.screens.home

import androidx.lifecycle.viewModelScope
import com.ieltsprep.app.domain.model.DailyTask
import com.ieltsprep.app.domain.model.UserProfile
import com.ieltsprep.app.domain.model.Word
import com.ieltsprep.app.domain.usecase.task.GetTodayTasksUseCase
import com.ieltsprep.app.domain.usecase.task.ObserveStreakUseCase
import com.ieltsprep.app.domain.usecase.task.ToggleTaskUseCase
import com.ieltsprep.app.domain.usecase.user.ObserveUserProfileUseCase
import com.ieltsprep.app.domain.usecase.word.GenerateDailyWordsUseCase
import com.ieltsprep.app.domain.usecase.word.ObserveWordOfTheDayUseCase
import com.ieltsprep.app.ui.base.BaseViewModel
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.navigation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import java.time.Clock
import java.time.LocalDate
import java.time.LocalTime
import java.time.temporal.ChronoUnit
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    getTodayTasks: GetTodayTasksUseCase,
    observeStreak: ObserveStreakUseCase,
    observeWordOfTheDay: ObserveWordOfTheDayUseCase,
    observeUserProfile: ObserveUserProfileUseCase,
    private val toggleTask: ToggleTaskUseCase,
    private val generateDailyWords: GenerateDailyWordsUseCase,
    private val clock: Clock,
) : BaseViewModel<HomeUiState, HomeEvent>(HomeUiState()) {

    private data class Snapshot(
        val tasks: List<DailyTask>,
        val streak: Int,
        val word: Word?,
        val profile: UserProfile,
    )

    init {
        viewModelScope.launch { generateDailyWords() }

        combine(
            getTodayTasks(),
            observeStreak(),
            observeWordOfTheDay(),
            observeUserProfile(),
        ) { tasks, streak, word, profile ->
            Snapshot(tasks, streak, word, profile)
        }.onEach { snapshot ->
            updateState {
                copy(
                    isLoading = false,
                    userName = snapshot.profile.name,
                    greetingPeriod = currentGreetingPeriod(),
                    streakDays = snapshot.streak,
                    daysToExam = snapshot.profile.examDate?.let(::daysUntil),
                    tasks = snapshot.tasks,
                    wordOfTheDay = snapshot.word,
                )
            }
        }.launchIn(viewModelScope)
    }

    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnTaskChecked ->
                viewModelScope.launch { toggleTask(event.taskId, event.checked) }

            is HomeEvent.OnTaskClick ->
                sendEffect(UiEffect.Navigate(Destination.TaskDetail(event.taskId)))

            HomeEvent.OnWordOfTheDayClick ->
                uiState.value.wordOfTheDay?.let { sendEffect(UiEffect.Navigate(Destination.WordDetail(it.id))) }

            HomeEvent.OnQuickPracticeClick ->
                sendEffect(UiEffect.Navigate(Destination.SpeakingSession()))

            HomeEvent.OnNotificationsClick ->
                sendEffect(UiEffect.Navigate(Destination.Notifications))
        }
    }

    private fun currentGreetingPeriod(): GreetingPeriod = when (LocalTime.now(clock).hour) {
        in 5..11 -> GreetingPeriod.MORNING
        in 12..16 -> GreetingPeriod.AFTERNOON
        else -> GreetingPeriod.EVENING
    }

    private fun daysUntil(examDate: LocalDate): Int =
        ChronoUnit.DAYS.between(LocalDate.now(clock), examDate).toInt().coerceAtLeast(0)
}
