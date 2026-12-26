package com.ieltsprep.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ieltsprep.app.ui.screens.achievements.AchievementsScreen
import com.ieltsprep.app.ui.screens.dailywords.DailyWordsScreen
import com.ieltsprep.app.ui.screens.feedback.FeedbackScreen
import com.ieltsprep.app.ui.screens.grammar.GrammarScreen
import com.ieltsprep.app.ui.screens.home.HomeScreen
import com.ieltsprep.app.ui.screens.learn.LearnScreen
import com.ieltsprep.app.ui.screens.library.LibraryScreen
import com.ieltsprep.app.ui.screens.listening.ListeningScreen
import com.ieltsprep.app.ui.screens.login.LoginScreen
import com.ieltsprep.app.ui.screens.mocktest.MockTestScreen
import com.ieltsprep.app.ui.screens.notifications.NotificationsScreen
import com.ieltsprep.app.ui.screens.onboarding.OnboardingScreen
import com.ieltsprep.app.ui.screens.practice.PracticeScreen
import com.ieltsprep.app.ui.screens.profile.ProfileScreen
import com.ieltsprep.app.ui.screens.reading.ReadingScreen
import com.ieltsprep.app.ui.screens.recordings.RecordingsScreen
import com.ieltsprep.app.ui.screens.resourcedetail.ResourceDetailScreen
import com.ieltsprep.app.ui.screens.revision.RevisionScreen
import com.ieltsprep.app.ui.screens.settings.SettingsScreen
import com.ieltsprep.app.ui.screens.shadowing.ShadowingScreen
import com.ieltsprep.app.ui.screens.speakingsession.SpeakingSessionScreen
import com.ieltsprep.app.ui.screens.speakingtopics.SpeakingTopicsScreen
import com.ieltsprep.app.ui.screens.splash.SplashScreen
import com.ieltsprep.app.ui.screens.taskdetail.TaskDetailScreen
import com.ieltsprep.app.ui.screens.watching.WatchingScreen
import com.ieltsprep.app.ui.screens.worddetail.WordDetailScreen
import com.ieltsprep.app.ui.screens.wordlist.WordListScreen
import com.ieltsprep.app.ui.screens.writing.WritingScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val onNavigate: (Destination) -> Unit = { navController.navigateTo(it) }
    val onNavigateBack: () -> Unit = { navController.navigateUp() }

    NavHost(
        navController = navController,
        startDestination = Destination.Splash,
        modifier = modifier,
    ) {
        // Entry screens remove themselves from the back stack.
        composable<Destination.Splash> {
            SplashScreen(
                onNavigate = { destination ->
                    navController.navigate(destination) {
                        popUpTo<Destination.Splash> { inclusive = true }
                    }
                },
            )
        }
        composable<Destination.Onboarding> {
            OnboardingScreen(
                onNavigate = { destination ->
                    navController.navigate(destination) {
                        popUpTo<Destination.Onboarding> { inclusive = true }
                    }
                },
            )
        }

        // Tabs
        composable<Destination.Home> { HomeScreen(onNavigate = onNavigate) }

        // Other screens (generated from the screen list, one folder each)
        composable<Destination.Login> {
            LoginScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.TaskDetail> {
            TaskDetailScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Notifications> {
            NotificationsScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Learn> { LearnScreen(onNavigate = onNavigate) }
        composable<Destination.DailyWords> {
            DailyWordsScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.WordList> {
            WordListScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.WordDetail> {
            WordDetailScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Revision> {
            RevisionScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Grammar> {
            GrammarScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Writing> {
            WritingScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Practice> { PracticeScreen(onNavigate = onNavigate) }
        composable<Destination.SpeakingTopics> {
            SpeakingTopicsScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.SpeakingSession> {
            SpeakingSessionScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Recordings> {
            RecordingsScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Shadowing> {
            ShadowingScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Listening> {
            ListeningScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Reading> {
            ReadingScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Watching> {
            WatchingScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.MockTest> {
            MockTestScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Library> { LibraryScreen(onNavigate = onNavigate) }
        composable<Destination.ResourceDetail> {
            ResourceDetailScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Profile> { ProfileScreen(onNavigate = onNavigate) }
        composable<Destination.Achievements> {
            AchievementsScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Settings> {
            SettingsScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
        composable<Destination.Feedback> {
            FeedbackScreen(onNavigate = onNavigate, onNavigateBack = onNavigateBack)
        }
    }
}
