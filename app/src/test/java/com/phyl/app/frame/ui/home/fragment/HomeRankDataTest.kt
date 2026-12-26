package com.phyl.app.frame.ui.home.fragment

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar
import java.util.Collections
import java.util.Locale
import java.util.TimeZone

class HomeRankDataTest {
    @Test
    fun emptyAndPodiumOnlyResponsesHaveNoListRows() {
        assertTrue(HomeRankChildBoardsFragment.getRanksAfterPodium<String>(null).isEmpty())
        for (size in 0..3) {
            val response = (1..size).toList()
            assertTrue(HomeRankChildBoardsFragment.getRanksAfterPodium(response).isEmpty())
            assertEquals(size, response.size)
        }
    }

    @Test
    fun listKeepsFourthAndLaterRowsWithoutChangingTheResponse() {
        val response = Collections.unmodifiableList(listOf(1, 2, 3, 4, 5))
        val rows = HomeRankChildBoardsFragment.getRanksAfterPodium(response)
        assertEquals(listOf(4, 5), rows)
        rows.clear()
        assertEquals(listOf(1, 2, 3, 4, 5), response)
    }

    @Test
    fun aLaterEqualEntryIsNotRemovedWithThePodium() {
        val response = listOf("first", "second", "third", "first", "fifth")
        assertEquals(listOf("first", "fifth"),
            HomeRankChildBoardsFragment.getRanksAfterPodium(response))
    }

    @Test
    fun sundayEndsTodayEvenWhenTheCalendarWeekStartsOnSunday() {
        val now = date(2026, Calendar.OCTOBER, 25, 12)
        now.firstDayOfWeek = Calendar.SUNDAY
        val original = now.timeInMillis
        assertEquals(date(2026, Calendar.OCTOBER, 25, 23, 59, 59).timeInMillis,
            HomeRankChildBoardsFragment.getWeekEndTime(now))
        assertEquals(original, now.timeInMillis)
    }

    @Test
    fun weekdaysResolveToTheComingSundayAcrossYearBoundaries() {
        assertEquals(date(2026, Calendar.OCTOBER, 25, 23, 59, 59).timeInMillis,
            HomeRankChildBoardsFragment.getWeekEndTime(date(2026, Calendar.OCTOBER, 19, 10)))
        assertEquals(date(2027, Calendar.JANUARY, 3, 23, 59, 59).timeInMillis,
            HomeRankChildBoardsFragment.getWeekEndTime(date(2026, Calendar.DECEMBER, 31, 10)))
    }

    private fun date(year: Int, month: Int, day: Int, hour: Int,
                     minute: Int = 0, second: Int = 0): Calendar =
        Calendar.getInstance(TimeZone.getTimeZone("Asia/Shanghai"), Locale.US).apply {
            clear()
            set(year, month, day, hour, minute, second)
        }
}
