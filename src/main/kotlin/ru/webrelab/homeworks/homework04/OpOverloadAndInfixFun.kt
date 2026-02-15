package ru.webrelab.homeworks.homework04

fun main() {

    // 1.

    val inventory = Inventory(listOf("меч", "щит", "зелье"))
    val newInventory = inventory + "шлем"

    println(newInventory[1] == "щит")
    println("зелье" in newInventory)
    println("лук" in newInventory)
    println()

    // 2.

    val toggle1 = Toggle(true)
    val toggle2 = !toggle1

    println(toggle1.enabled)
    println(toggle2.enabled)
    println()

    // 3.

    val price = Price(100)
    val total = price * 7

    println(total.amount)
    println()

    // 4.

    val step1 = Step(1)
    val step5 = Step(5)
    val range = step1..step5

    val step3 = Step(3)
    val step10 = Step(10)

    println(step3 in range)
    println(step10 in range)
    println()

    // 5.

    val log1 = Log(listOf("Старт", "Инициализация"))
    val log2 = Log(listOf("Обработка", "Завершение"))

    val combined = log1 + log2

    println(combined.entries)
    println(log1.entries)
    println(log2.entries)
    println()


    // 6.

    // Base chain
    val andrew = Person("Andrew")
    andrew says "Hello" and "brothers." or "sisters." and "I believe" and "you" and "can do it" or "can't"
    andrew.print()

    // No 'or'
    val john = Person("John")
    john says "This" and "is" and "test"
    john.print()

    // And/or cannot be first
    try {
        val p = Person("Error")
        p and "test"
    } catch (e: IllegalStateException) {
        println("And не может быть первым")
    }

    try {
        val p = Person("Error")
        p or "test"
    } catch (e: IllegalStateException) {
        println("Or не может быть первым")
    }

    // Or random
    val test = Person("Test")
    test says "one" or "two"
    test.print()
}



// 1.

class Inventory(private val items: List<String> = emptyList()) {

    // +
    operator fun plus(newItem: String): Inventory {
        return Inventory(items + newItem)
    }

    // []
    operator fun get(index: Int): String {
        return items[index]
    }

    // in
    operator fun contains(item: String): Boolean {
        return item in items
    }
}


// 2.

class Toggle(val enabled: Boolean) {

    operator fun not(): Toggle {
        return Toggle(!enabled)
    }
}


// 3.

class Price(val amount: Int) {

    operator fun times(count: Int): Price {
        return Price(amount * count)
    }
}


// 4.

class Step(val number: Int)

// 1. ..
operator fun Step.rangeTo(other: Step): IntRange {
    return this.number..other.number
}

// 2. in
operator fun IntRange.contains(step: Step): Boolean {
    return step.number in this
}


// 5.

class Log(val entries: List<String>) {

    operator fun plus(other: Log): Log {
        return Log(entries + other.entries)
    }
}

// 6.

class Person(private val name: String) {

    private val phrases = mutableListOf<String>()
    private var hasFirstCall = false

    fun print() {
        println(phrases.joinToString(" "))
    }

    private fun selectPhrase(first: String, second: String): String {
        val random = java.util.Random().nextInt(2)
        return if (random == 0) first else second
    }

    infix fun says(word: String): Person {
        phrases.add(word)
        hasFirstCall = true
        return this
    }

    infix fun and(word: String): Person {
        if (!hasFirstCall) throw IllegalStateException("and cannot be first")
        phrases.add(word)
        return this
    }

    infix fun or(word: String): Person {
        if (!hasFirstCall) throw IllegalStateException("or cannot be first")
        if (phrases.isNotEmpty()) {
            val last = phrases.removeAt(phrases.size - 1)
            val chosen = selectPhrase(last, word)
            phrases.add(chosen)
        }
        return this
    }
}