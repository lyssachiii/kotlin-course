package ru.stimmax.ru.stimmax.lessons.lesson24.homework

// Задачи на синтаксис функций высшего порядка.
//
//     Создай функцию, которая:
//         принимает булево значение
//         принимает функцию, принимающую строку и ничего не возвращающую
//         возвращает целое число

fun task1(flag: Boolean, action: (String) -> Unit): Int = 0

//     Создай функцию расширения целого числа, которая:
//         принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
//         возвращает список строк

fun Int.task2(action: Int.(String) -> List<String>): List<String> = emptyList()

//     Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
//         принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
//         возвращает второй дженерик

fun <T, R> T.task3(action: T.() -> R): R = action()

//     Создай функцию, которая:
//         принимает строку
//         возвращает функцию, которая ничего не принимает и возвращает строку

fun task4(text: String): () -> String = { text }

//     Создай функцию расширяющую дженерик, которая:
//         ничего не принимает
//         возвращает функцию, принимающую строку и возвращающую дженерик

fun <T> T.makeMapper(): (String) -> T {
    return { this }
}

// Задание 6.
//
// Скопируй набор кодов цвета и функцию окрашивания строки в переданный в неё цвет из набора.
//
object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
 }

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
 }
// Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом. Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает это же слово но уже "в цвете" через функцию colorize.
//
// Функция colorizeWords должна расширять строку и эту же строку и обрабатывать.
//
// Напиши несколько функций обработки слов:
//
//     цвет слова зависит от его характеристик (для каждой характеристики отдельный цвет):
//         начинается с большой буквы
//         длина меньше трёх символов
//         длина больше 6 символов
//         длина кратна двум
//         для всех прочих отдельный цвет.
//     цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Когда счётчик доходит до края списка слов - он обнуляется и начинается заново.
//     цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Счётчиком управляет функция, находящаяся в изменяемой переменной. Сначала это функция с инкрементом счётчика. Когда счётчик доходит до края списка цветов, нужно заменить функцию счётчика на функцию с декрементом. Когда счётчик доходит до нуля - заменить функцию счётчика на функцию с инкрементом и так далее.
//
// Создай переменную с длинным текстом (например из этого урока) и вызови у этой переменной функцию colorizeWords и передай в неё по очереди каждую из функций, проверь результат в консоли.

fun String.colorizeWords(colorizer: (String) -> String) {
    this.split(" ").forEach { word ->
        print(colorizer(word) + " ")
    }
    println()
}


fun colorizeByFeatures(word: String): String {
    return when {
        word.first().isUpperCase() -> word.colorize(Colors.RED)
        word.length < 3 -> word.colorize(Colors.GREEN)
        word.length > 6 -> word.colorize(Colors.YELLOW)
        word.length % 2 == 0 -> word.colorize(Colors.BLUE)
        else -> word.colorize(Colors.PURPLE)
    }
}


fun colorizeByCounter(word: String): String {
    val colors = listOf(Colors.RED, Colors.GREEN, Colors.YELLOW, Colors.BLUE, Colors.PURPLE)
    var counter = 0
    return fun(w: String): String {
        val color = colors[counter % colors.size]
        counter++
        return w.colorize(color)
    }(word)
}


fun colorizeWithSwitch(word: String): String {
    val colors = listOf(Colors.RED, Colors.GREEN, Colors.YELLOW, Colors.BLUE, Colors.PURPLE)
    var counter = 0
    var increment = true

    val counterFunc = fun(): Int {
        return if (increment) {
            if (counter >= colors.size - 1) {
                increment = false
                counter--
            } else {
                counter++
            }
            counter
        } else {
            if (counter <= 0) {
                increment = true
                counter++
            } else {
                counter--
            }
            counter
        }
    }

    return word.colorize(colors[counterFunc()])
}

fun main() {
    val text = "Функции высшего порядка это функции которые работают с другими функциями"

    println("По характеристикам")
    text.colorizeWords(::colorizeByFeatures)

    println("По очереди из списка")
    text.colorizeWords(::colorizeByCounter)

    println("С изменяемым счетчиком")
    text.colorizeWords(::colorizeWithSwitch)
}