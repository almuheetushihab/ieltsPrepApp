//package com.ieltsprep.app.domain.usecase.reminder
//
//import com.ieltsprep.app.domain.model.DayType
//import com.ieltsprep.app.domain.model.RoutineTask
//import com.ieltsprep.app.domain.model.TaskType
//import java.time.DayOfWeek
//import java.time.LocalDateTime
//import kotlin.test.assertEquals
//import kotlin.test.assertNull
//
//class CalculateNextReminderUseCaseTest {
//
//    private val calculate = CalculateNextReminderUseCase()
//    private val classDays = setOf(DayOfWeek.SUNDAY, DayOfWeek.TUESDAY, DayOfWeek.THURSDAY)
//
//    private fun task(id: Long, hour: Int, dayType: DayType) =
//        RoutineTask(id, "Task $id", TaskType.SHADOWING, 20, hour * 60, dayType)
//
//    private val routine = listOf(
//        task(1, 8, DayType.FREE_DAY),
//        task(2, 18, DayType.FREE_DAY),
//        task(3, 8, DayType.CLASS_DAY),
//    )
//
//    // 26 December 2026 is a Saturday, a free day. 27 December is Sunday, a class day.
//    private fun saturday(hour: Int, minute: Int = 0) = LocalDateTime.of(2026, 12, 26, hour, minute)
//
//    @Test
//    fun `picks the next task later today`() {
//        val trigger = calculate(saturday(7), routine, classDays)
//        assertEquals(saturday(8), trigger?.at)
//        assertEquals(listOf(1L), trigger?.taskIds)
//    }
//
//    @Test
//    fun `a task at exactly now is not picked again`() {
//        val trigger = calculate(saturday(8), routine, classDays)
//        assertEquals(saturday(18), trigger?.at)
//        assertEquals(listOf(2L), trigger?.taskIds)
//    }
//
//    @Test
//    fun `after the last task it moves to the next day with that day type`() {
//        val trigger = calculate(saturday(19), routine, classDays)
//        assertEquals(LocalDateTime.of(2026, 12, 27, 8, 0), trigger?.at)
//        assertEquals(listOf(3L), trigger?.taskIds)
//    }
//
//    @Test
//    fun `tasks at the same time are grouped`() {
//        val withTwin = routine + task(4, 8, DayType.FREE_DAY)
//        val trigger = calculate(saturday(7), withTwin, classDays)
//        assertEquals(listOf(1L, 4L), trigger?.taskIds)
//    }
//
//    @Test
//    fun `no tasks gives no reminder`() {
//        assertNull(calculate(saturday(7), emptyList(), classDays))
//    }
//
//    @Test
//    fun `a day type with no tasks is skipped`() {
//        val freeDayOnly = routine.filter { it.dayType == DayType.FREE_DAY }
//        // Sunday has no class day tasks, so the next trigger is Monday (free day).
//        val trigger = calculate(saturday(19), freeDayOnly, classDays)
//        assertEquals(LocalDateTime.of(2026, 12, 28, 8, 0), trigger?.at)
//    }
//}