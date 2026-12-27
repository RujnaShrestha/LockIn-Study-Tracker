package com.example.lockinsoniya.model

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

data class Streak(
    val checkedDates: List<String> = emptyList()
) {
    val current: Int
        get() {
            if (checkedDates.isEmpty()) return 0
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            sdf.timeZone = TimeZone.getDefault()
            val cal = Calendar.getInstance()
            cal.timeZone = TimeZone.getDefault()

            var count = 0
            while (true) {
                val dateStr = sdf.format(cal.time)
                if (dateStr in checkedDates) {
                    count++
                    cal.add(Calendar.DAY_OF_MONTH, -1)
                } else {
                    if (count == 0) {
                        cal.add(Calendar.DAY_OF_MONTH, -1)
                        val yesterdayStr = sdf.format(cal.time)
                        if (yesterdayStr in checkedDates) {
                            count++
                            cal.add(Calendar.DAY_OF_MONTH, -1)
                            continue
                        }
                    }
                    break
                }
            }
            return count
        }

    val longest: Int
        get() {
            if (checkedDates.isEmpty()) return 0
            val sorted = checkedDates.sorted()
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            sdf.timeZone = TimeZone.getDefault()

            var maxStreak = 0
            var currentStreak = 0
            var prevCal: Calendar? = null

            for (dateStr in sorted) {
                val date = sdf.parse(dateStr) ?: continue
                val cal = Calendar.getInstance().apply {
                    time = date
                    timeZone = TimeZone.getDefault()
                }

                if (prevCal == null) {
                    currentStreak = 1
                } else {
                    val diffDays = ((cal.timeInMillis - prevCal.timeInMillis) / 86_400_000L).toInt()
                    if (diffDays == 1) {
                        currentStreak++
                    } else if (diffDays > 1) {
                        currentStreak = 1
                    }
                }
                maxStreak = maxOf(maxStreak, currentStreak)
                prevCal = cal
            }
            return maxOf(maxStreak, current)
        }
}
