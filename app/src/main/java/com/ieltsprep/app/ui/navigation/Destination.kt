package com.ieltsprep.app.ui.navigation

import kotlinx.serialization.Serializable

/** Every screen has one type safe destination. Arguments are plain constructor fields. */
sealed interface Destination {

    // Entry
    @Serializable data object Splash : Destination
    @Serializable data object Onboarding : Destination
    @Serializable data object Login : Destination

    // Bottom bar tabs
    @Serializable data object Home : Destination
    @Serializable data object Learn : Destination
    @Serializable data object Practice : Destination
    @Serializable data object Library : Destination
    @Serializable data object Profile : Destination

    // Deeper screens
    @Serializable data class TaskDetail(val taskId: Long) : Destination
    @Serializable data object Notifications : Destination
    @Serializable data object DailyWords : Destination
    @Serializable data object WordList : Destination
    @Serializable data class WordDetail(val wordId: Long) : Destination
    @Serializable data object Revision : Destination
    @Serializable data object Grammar : Destination
    @Serializable data object Writing : Destination
    @Serializable data object SpeakingTopics : Destination
    @Serializable data class SpeakingSession(val topicId: Long = -1L) : Destination
    @Serializable data object Recordings : Destination
    @Serializable data object Shadowing : Destination
    @Serializable data object Listening : Destination
    @Serializable data object Reading : Destination
    @Serializable data object Watching : Destination
    @Serializable data object MockTest : Destination
    @Serializable data class ResourceDetail(val resourceId: Long) : Destination
    @Serializable data object Achievements : Destination
    @Serializable data object Settings : Destination
    @Serializable data object Feedback : Destination

    /** True for the five bottom bar tabs. */
    val isTopLevel: Boolean
        get() = this is Home || this is Learn || this is Practice || this is Library || this is Profile
}
