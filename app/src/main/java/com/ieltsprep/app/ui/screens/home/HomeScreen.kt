package com.ieltsprep.app.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ieltsprep.app.R
import com.ieltsprep.app.domain.model.DailyTask
import com.ieltsprep.app.domain.model.TaskType
import com.ieltsprep.app.ui.base.CollectEffects
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.components.EmptyView
import com.ieltsprep.app.ui.components.LoadingView
import com.ieltsprep.app.ui.components.SectionHeader
import com.ieltsprep.app.ui.navigation.Destination
import com.ieltsprep.app.ui.screens.home.components.HomeHeader
import com.ieltsprep.app.ui.screens.home.components.TaskItem
import com.ieltsprep.app.ui.screens.home.components.TodayProgressCard
import com.ieltsprep.app.ui.screens.home.components.WordOfDayCard
import com.ieltsprep.app.ui.theme.IeltsPrepTheme
import com.ieltsprep.app.ui.theme.Spacing

/** Stateful entry point: connects the ViewModel to the stateless [HomeContent]. */
@Composable
fun HomeScreen(
    onNavigate: (Destination) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    CollectEffects(viewModel) { effect ->
        when (effect) {
            is UiEffect.Navigate -> onNavigate(effect.destination)
            UiEffect.NavigateBack -> Unit
            is UiEffect.ShowMessage -> Unit
        }
    }

    HomeContent(state = state, onEvent = viewModel::onEvent, modifier = modifier)
}

/** Stateless UI. Easy to preview and to test. */
@Composable
internal fun HomeContent(
    state: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { onEvent(HomeEvent.OnQuickPracticeClick) },
                icon = { Icon(Icons.Filled.Mic, contentDescription = null) },
                text = { Text(stringResource(R.string.quick_practice)) },
            )
        },
    ) { padding ->
        if (state.isLoading) {
            LoadingView(Modifier.padding(padding))
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(
                    start = Spacing.md,
                    end = Spacing.md,
                    top = Spacing.md,
                    bottom = 96.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(Spacing.md),
            ) {
                item(key = "header") {
                    HomeHeader(
                        userName = state.userName,
                        greetingPeriod = state.greetingPeriod,
                        streakDays = state.streakDays,
                        daysToExam = state.daysToExam,
                        actions = {
                            IconButton(onClick = { onEvent(HomeEvent.OnNotificationsClick) }) {
                                Icon(
                                    imageVector = Icons.Outlined.Notifications,
                                    contentDescription = stringResource(R.string.notifications),
                                )
                            }
                        },
                    )
                }
                item(key = "progress") {
                    TodayProgressCard(
                        completed = state.completedCount,
                        total = state.tasks.size,
                        progress = state.progress,
                    )
                }
                item(key = "tasks_header") {
                    SectionHeader(title = stringResource(R.string.section_today_tasks))
                }
                if (state.tasks.isEmpty()) {
                    item(key = "tasks_empty") {
                        EmptyView(
                            title = stringResource(R.string.empty_tasks_title),
                            message = stringResource(R.string.empty_tasks_message),
                        )
                    }
                } else {
                    items(items = state.tasks, key = { it.id }) { task ->
                        TaskItem(
                            task = task,
                            onCheckedChange = { onEvent(HomeEvent.OnTaskChecked(task.id, it)) },
                            onClick = { onEvent(HomeEvent.OnTaskClick(task.id)) },
                        )
                    }
                }
                state.wordOfTheDay?.let { word ->
                    item(key = "word_of_the_day") {
                        WordOfDayCard(word = word, onClick = { onEvent(HomeEvent.OnWordOfTheDayClick) })
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeContentPreview() {
    IeltsPrepTheme {
        HomeContent(
            state = HomeUiState(
                isLoading = false,
                userName = "Shihab",
                streakDays = 4,
                daysToExam = 38,
                tasks = listOf(
                    DailyTask(1, "Shadowing", TaskType.SHADOWING, 20, 8 * 60, true),
                    DailyTask(2, "Grammar and writing", TaskType.GRAMMAR, 60, 14 * 60, false),
                ),
            ),
            onEvent = {},
        )
    }
}
