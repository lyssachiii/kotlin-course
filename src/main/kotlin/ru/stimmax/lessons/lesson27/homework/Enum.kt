package ru.stimmax.ru.stimmax.lessons.lesson27.homework

// Задание 1
//
// Создай Enum со статусами прохождения теста (passed, broken, failed).
//
// Создай Enum с типами жилой недвижимости для сайта аренды, включая человекопонятные названия этих типов.
//
// Создай Enum с планетами солнечной системы, включая расстояние до солнца в астрономических единицах и вес планеты.

enum class TestStatus {
    PASSED, BROKEN, FAILED
}

enum class RealEstateType(val displayName: String) {
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    COTTAGE("Коттедж"),
    TOWNHOUSE("Таунхаус"),
    STUDIO("Студия")
}

enum class Planet(val distance: Double, val mass: Double) {
    MERCURY(0.39, 0.055),
    VENUS(0.72, 0.815),
    EARTH(1.0, 1.0),
    MARS(1.52, 0.107),
    JUPITER(5.2, 317.8),
    SATURN(9.58, 95.2),
    URANUS(19.22, 14.5),
    NEPTUNE(30.05, 17.1)
}

// Задание 2
//
// Создай функцию, которая выводит на печать человекочитаемые названия типов недвижимости в порядке возрастания длины названия enum.

fun printRealEstateTypesSorted() {
    RealEstateType.entries
        .sortedBy { it.displayName.length }
        .forEach { println(it.displayName) }
}

// Задание 3
//
// Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения и возвращает Enum со статусом прохождения теста в зависимости от того как выполнится принятая лямбда:
//
//     если без исключений - PASSED
//     если будет AssertionError - FAILED
//     прочие исключения  - BROKEN

fun testRunner(action: () -> Unit): TestStatus {
    return try {
        action()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Exception) {
        TestStatus.BROKEN
    }
}

//
// Задание 4
//
// Создай функцию, которая принимает лямбду и возвращает enum планеты. Лямбда должна принимать планету и возвращать булево значение. Лямбда здесь выступает в качестве фильтра, который должен отфильтровать список всех планет по какому-либо признаку (расстояние или вес). Вернуть нужно первый элемент из отфильтрованного списка или выкинуть исключение если список пустой.

fun findPlanet(filter: (Planet) -> Boolean): Planet {
    return Planet.entries.firstOrNull(filter)
        ?: throw NoSuchElementException("Планета не найдена")
}



fun main() {
    printRealEstateTypesSorted()

    println(testRunner { println("Тест проходит") })
    println(testRunner { throw AssertionError() })
    println(testRunner { throw Exception("Ошибка") })

    val heaviest = findPlanet { it.mass > 300 }
    val closest = findPlanet { it.distance < 1.0 }
    println("Самая тяжелая: ${heaviest.name}")
    println("Ближайшая: ${closest.name}")
}