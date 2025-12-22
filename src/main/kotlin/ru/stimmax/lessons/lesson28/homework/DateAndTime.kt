package ru.stimmax.ru.stimmax.lessons.lesson28.homework
import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

fun main() {
// Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)

    val instant = Instant.now()
    println("Текущая метка времени: $instant")

// Создай дату своего дня рождения.
    val birthday = LocalDate.of(1990, 5, 15)
    println("День рождения: $birthday")

// Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода.
    val period = Period.between(birthday, LocalDate.now())
    println("Количество лет с дня рождения: ${period.years}")

    // Создай функцию, которая принимает тип Temporal и выводит форматированное значение в зависимости от того, содержит ли аргумент время и часовой пояс.
// Temporal - это общий тип для разных классов даты-времени. В форматированном значении нужно выводить часы, минуты, секунды и таймзону, если они представлены в переданном объекте.
// Обработай в методе все типы дат, которые знаешь. Реализуй два варианта функции - с собственный форматированием и с форматами из ISO коллекции.

    fun formatTemporalCustom(temporal: Temporal): String {
        return try {
            val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd[ HH:mm:ss[ VV]]")
            formatter.format(temporal)
        } catch (e: Exception) {
            "Невозможно отформатировать ${temporal::class.simpleName}: ${e.message}"
        }
    }

    fun formatTemporalISO(temporal: Temporal): String {
        return when (temporal) {
            is LocalDate -> DateTimeFormatter.ISO_DATE.format(temporal)
            is LocalTime -> DateTimeFormatter.ISO_TIME.format(temporal)
            is LocalDateTime -> DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(temporal)
            is ZonedDateTime -> DateTimeFormatter.ISO_ZONED_DATE_TIME.format(temporal)
            is OffsetDateTime -> DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(temporal)
            is Instant -> DateTimeFormatter.ISO_INSTANT.format(temporal)
            else -> "Неподдерживаемый тип: ${temporal::class.simpleName}"
        }
    }

// Создай объекты дат и / или времени которые мы изучили и по очереди передай их в метод созданный выше. Не используй в них метод now()
    val localDate = LocalDate.of(2023, 12, 31)
    val localTime = LocalTime.of(23, 59, 59)
    val localDateTime = LocalDateTime.of(2023, 12, 31, 23, 59, 59)
    val zonedDateTime = ZonedDateTime.of(2023, 12, 31, 23, 59, 59, 0, ZoneId.of("Europe/Moscow"))
    val offsetDateTime = OffsetDateTime.of(2023, 12, 31, 23, 59, 59, 0, ZoneOffset.of("+03:00"))
    val instantExample = Instant.parse("2023-12-31T20:59:59Z")

    val temporalObjects = listOf(localDate, localTime, localDateTime, zonedDateTime, offsetDateTime, instantExample)

    println("\nСобственное форматирование:")
    temporalObjects.forEach { println(formatTemporalCustom(it)) }

    println("\nISO форматирование:")
    temporalObjects.forEach { println(formatTemporalISO(it)) }

// Создайте функцию identifyGeneration, которая расширяет класс LocalDate и печатает строку, определяющую, к какому поколению принадлежит человек родившийся в эту дату:
// "Бумер" для тех, кто родился с 1946 по 1964 год включительно, и "Зумер" для тех, кто родился с 1997 по 2012 год включительно.
// Если дата рождения не попадает ни в один из этих диапазонов, функция должна печатать "Не определено".
// Для сравнения дат используй методы isAfter(otherDate) и isBefore(otherDate) или проверку вхождения в диапазон.
// Объекты с эталонными датами вынеси в приватные поля файла с методом identifyGeneration.
    val boomerStart = LocalDate.of(1946, 1, 1)
    val boomerEnd = LocalDate.of(1964, 12, 31)
    val zoomerStart = LocalDate.of(1997, 1, 1)
    val zoomerEnd = LocalDate.of(2012, 12, 31)

    fun LocalDate.identifyGeneration() {
        when {
            (this.isAfter(boomerStart) || this.isEqual(boomerStart)) &&
                    (this.isBefore(boomerEnd) || this.isEqual(boomerEnd)) -> println("Бумер")

            (this.isAfter(zoomerStart) || this.isEqual(zoomerStart)) &&
                    (this.isBefore(zoomerEnd) || this.isEqual(zoomerEnd)) -> println("Зумер")

            else -> println("Не определено")
        }
    }

// Тестирование функции identifyGeneration
    val testDate1 = LocalDate.of(1950, 6, 1)
    val testDate2 = LocalDate.of(2000, 6, 1)
    val testDate3 = LocalDate.of(1980, 6, 1)

    println("\nОпределение поколений:")
    testDate1.identifyGeneration() // Бумер
    testDate2.identifyGeneration() // Зумер
    testDate3.identifyGeneration() // Не определено

// Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года. Создай форматтер, который форматирует дату в месяц и день.
    val date1 = LocalDate.of(2023, 2, 25)
    val date2 = LocalDate.of(2024, 2, 25)
    val monthDayFormatter = DateTimeFormatter.ofPattern("MM-dd")

// Выведи первую отформатированную дату, прибавив к ней 10 дней.
    val date1Plus10Days = date1.plusDays(10)
    println("\n25 февраля 2023 + 10 дней: ${date1Plus10Days.format(monthDayFormatter)}")

// Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия)))
    val date2Plus10Days = date2.plusDays(10)
    println("25 февраля 2024 + 10 дней: ${date2Plus10Days.format(monthDayFormatter)}") // Високосный))

}