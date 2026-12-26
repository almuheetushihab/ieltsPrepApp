package com.ieltsprep.app.ui.screens.onboarding

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.DayOfWeek
import java.time.LocalDate

class OnboardingUiStateTest {

    @Test
    fun `welcome step can always continue`() {
        assertTrue(OnboardingUiState(step = OnboardingStep.WELCOME).canContinue)
    }

    @Test
    fun `profile step needs a name`() {
        val empty = OnboardingUiState(step = OnboardingStep.PROFILE, name = "  ")
        val filled = empty.copy(name = "Shihab")
        assertFalse(empty.canContinue)
        assertTrue(filled.canContinue)
    }

    @Test
    fun `exam date step needs a date or the not booked option`() {
        val state = OnboardingUiState(step = OnboardingStep.EXAM_DATE)
        assertFalse(state.canContinue)
        assertTrue(state.copy(examDate = LocalDate.of(2027, 2, 10)).canContinue)
        assertTrue(state.copy(examDateNotBooked = true).canContinue)
    }

    @Test
    fun `class schedule needs days and an end time after the start time`() {
        val state = OnboardingUiState(step = OnboardingStep.CLASS_SCHEDULE)
        assertTrue(state.canContinue)
        assertFalse(state.copy(classDays = emptySet()).canContinue)
        assertFalse(state.copy(classStartMinutes = 18 * 60, classEndMinutes = 17 * 60).canContinue)
    }

    @Test
    fun `no classes skips the schedule checks`() {
        val state = OnboardingUiState(
            step = OnboardingStep.CLASS_SCHEDULE,
            hasClasses = false,
            classDays = emptySet(),
            classStartMinutes = 18 * 60,
            classEndMinutes = 17 * 60,
        )
        assertTrue(state.canContinue)
    }

    @Test
    fun `saving blocks the next button`() {
        assertFalse(OnboardingUiState(step = OnboardingStep.STUDY_TIME, isSaving = true).canContinue)
    }

    @Test
    fun `profile uses the answers and drops class days when there are no classes`() {
        val state = OnboardingUiState(
            name = "  Shihab ",
            targetBand = 7.5,
            examDate = LocalDate.of(2027, 2, 10),
            examDateNotBooked = true,
            hasClasses = false,
            classDays = setOf(DayOfWeek.SUNDAY),
            dailyMinutes = 120,
        )
        val profile = state.toProfile()
        assertEquals("Shihab", profile.name)
        assertEquals(7.5, profile.targetBand, 0.0)
        assertNull(profile.examDate)
        assertTrue(profile.classDays.isEmpty())
        assertEquals(120, profile.dailyMinutes)
    }

    @Test
    fun `steps move forward and backward`() {
        assertEquals(OnboardingStep.PROFILE, OnboardingStep.WELCOME.next)
        assertNull(OnboardingStep.WELCOME.previous)
        assertTrue(OnboardingStep.STUDY_TIME.isLast)
    }
}
