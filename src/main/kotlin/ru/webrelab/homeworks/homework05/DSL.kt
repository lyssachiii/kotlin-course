package ru.stimmax.ru.webrelab.homeworks.homework05

import java.time.LocalTime
import java.time.format.DateTimeFormatter

data class ScheduleEntity(val lesson: String, val startTime: LocalTime, val endTime: LocalTime)

enum class Days {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}

class Schedule {

    private val scheduleOfWeek = mutableMapOf<Days, MutableList<ScheduleEntity>>()
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    fun addSchedule(day: Days, scheduleEntity: ScheduleEntity) {
        scheduleOfWeek.getOrPut(day) { mutableListOf() }.add(scheduleEntity)
    }

    override fun toString(): String {
        return scheduleOfWeek.toSortedMap()
            .map { (day, list) ->
                list.sortedBy { it.startTime }
                    .joinToString("\n") {
                        "%-15s${it.startTime.format(timeFormatter)} - ${
                            it.endTime.format(
                                timeFormatter
                            )
                        }".format("\t${it.lesson}:")
                    }.let {
                        "${day.name.lowercase().replaceFirstChar { day.name[0].uppercase() }}:\n$it"
                    }
            }.joinToString("\n\n")
    }

    // DSL entry
    operator fun invoke(block: Schedule.() -> Unit) {
        this.block()
    }

    // current day
    private var currentDay: Days? = null

    operator fun String.rangeTo(other: String): TimeRange {
        return TimeRange(this, other)
    }

    inner class TimeRange(val start: String, val end: String) {
        infix fun schedule(lesson: String) {
            val day = currentDay ?: throw IllegalStateException("No day specified")
            val startTime = LocalTime.parse(start, timeFormatter)
            val endTime = LocalTime.parse(end, timeFormatter)
            addSchedule(day, ScheduleEntity(lesson, startTime, endTime))
        }
    }

    private fun day(day: Days, block: Schedule.() -> Unit) {
        currentDay = day
        try {
            this.block()
        } finally {
            currentDay = null
        }
    }

    fun monday(block: Schedule.() -> Unit) = day(Days.MONDAY, block)
    fun tuesday(block: Schedule.() -> Unit) = day(Days.TUESDAY, block)
    fun wednesday(block: Schedule.() -> Unit) = day(Days.WEDNESDAY, block)
    fun thursday(block: Schedule.() -> Unit) = day(Days.THURSDAY, block)
    fun friday(block: Schedule.() -> Unit) = day(Days.FRIDAY, block)
    fun saturday(block: Schedule.() -> Unit) = day(Days.SATURDAY, block)
    fun sunday(block: Schedule.() -> Unit) = day(Days.SUNDAY, block)
}

fun main() {

    val schedule = Schedule()

    // No DSL >:(
    schedule.addSchedule(Days.MONDAY, ScheduleEntity("Biology", LocalTime.of(10, 30), LocalTime.of(11, 10)))
    schedule.addSchedule(Days.MONDAY, ScheduleEntity("Chemistry", LocalTime.of(11, 15), LocalTime.of(11, 55)))
    schedule.addSchedule(Days.MONDAY, ScheduleEntity("Mathematics", LocalTime.of(9, 0), LocalTime.of(9, 40)))
    schedule.addSchedule(Days.MONDAY, ScheduleEntity("History", LocalTime.of(9, 45), LocalTime.of(10, 25)))

    // Yes DSL >:)
    schedule {

        /*
        monday {
            "10:30".."11:10" schedule "Biology"
            "11:15".."11:55" schedule "Chemistry"
            "09:00".."09:40" schedule "Mathematics"
            "09:45".."10:25" schedule "History"
        }
         */

        tuesday {
            "09:00".."09:40" schedule "English"
            "09:45".."10:25" schedule "Geography"
            "11:15".."11:55" schedule "Art"
            "10:30".."11:10" schedule "Physics"
        }

        wednesday {
            "11:15".."11:55" schedule "Biology"
            "09:00".."09:40" schedule "Literature"
            "10:30".."11:10" schedule "History"
            "09:45".."10:25" schedule "Mathematics"
        }

        thursday {
            "11:15".."11:55" schedule "Physics"
            "10:30".."11:10" schedule "Geography"
            "09:00".."09:40" schedule "Chemistry"
            "09:45".."10:25" schedule "English"
        }

        friday {
            "09:45".."10:25" schedule "Literature"
            "11:15".."11:55" schedule "History"
            "09:00".."09:40" schedule "Art"
            "10:30".."11:10" schedule "Mathematics"
        }
    }

    println(schedule.toString())
}