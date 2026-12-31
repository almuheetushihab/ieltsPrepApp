package com.ieltsprep.app.ui.screens.onboarding

import com.ieltsprep.app.domain.model.ExamType
import com.ieltsprep.app.domain.model.UserProfile
import java.time.DayOfWeek
import java.time.LocalDate

enum class OnboardingStep {
    WELCOME,
    PROFILE,
    EXAM_DATE,
    CLASS_SCHEDULE,
    STUDY_TIME,
    ;

    val next: OnboardingStep? get() = entries.getOrNull(ordinal + 1)
    val previous: OnboardingStep? get() = entries.getOrNull(ordinal - 1)
    val isLast: Boolean get() = next == null

    companion object {
        /** Steps with questions. The welcome step is not counted. */
        const val INPUT_STEP_COUNT = 4
    }
}

data class OnboardingUiState(
    val step: OnboardingStep = OnboardingStep.WELCOME,
    val name: String = "",
    val targetBand: Double = UserProfile.Default.targetBand,
    val examType: ExamType = UserProfile.Default.examType,
    val examDate: LocalDate? = null,
    val examDateNotBooked: Boolean = false,
    val hasClasses: Boolean = true,
    val classDays: Set<DayOfWeek> = UserProfile.Default.classDays,
    val classStartMinutes: Int = UserProfile.Default.classStartMinutes,
    val classEndMinutes: Int = UserProfile.Default.classEndMinutes,
    val dailyMinutes: Int = UserProfile.Default.dailyMinutes,
    /** The earliest date the exam can be on. */
    val minExamDate: LocalDate = LocalDate.now(),
    val isSaving: Boolean = false,
    val saveFailed: Boolean = false,
) {
    val isClassTimeValid: Boolean
        get() = !hasClasses || classEndMinutes > classStartMinutes

    /** Whether the Next button of the current step is enabled. */
    val canContinue: Boolean
        get() = !isSaving && when (step) {
            OnboardingStep.WELCOME -> true
            OnboardingStep.PROFILE -> name.isNotBlank()
            OnboardingStep.EXAM_DATE -> examDateNotBooked || examDate != null
            OnboardingStep.CLASS_SCHEDULE -> !hasClasses || (classDays.isNotEmpty() && isClassTimeValid)
            OnboardingStep.STUDY_TIME -> true
        }

    fun toProfile() = UserProfile(
        name = name.trim(),
        targetBand = targetBand,
        examDate = if (examDateNotBooked) null else examDate,
        examType = examType,
        classDays = if (hasClasses) classDays else emptySet(),
        classStartMinutes = classStartMinutes,
        classEndMinutes = classEndMinutes,
        dailyMinutes = dailyMinutes,
    )
}

sealed interface OnboardingEvent {
    data object OnNextClick : OnboardingEvent
    data object OnBackClick : OnboardingEvent
    data class OnNameChange(val name: String) : OnboardingEvent
    data class OnTargetBandChange(val band: Double) : OnboardingEvent
    data class OnExamTypeChange(val type: ExamType) : OnboardingEvent
    data class OnExamDateSelected(val date: LocalDate) : OnboardingEvent
    data class OnExamDateNotBookedChange(val notBooked: Boolean) : OnboardingEvent
    data class OnHasClassesChange(val hasClasses: Boolean) : OnboardingEvent
    data class OnClassDayToggle(val day: DayOfWeek) : OnboardingEvent
    data class OnClassStartChange(val minutes: Int) : OnboardingEvent
    data class OnClassEndChange(val minutes: Int) : OnboardingEvent
    data class OnDailyMinutesChange(val minutes: Int) : OnboardingEvent
}
