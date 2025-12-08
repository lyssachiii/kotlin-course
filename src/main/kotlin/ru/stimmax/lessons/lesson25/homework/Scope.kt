package ru.stimmax.ru.stimmax.lessons.lesson25.homework

// Задание 1. Функция высшего порядка.
//
// Создайте функцию timeTracker, которая принимает другую функцию в качестве аргумента и измеряет время её выполнения. Функция timeTracker должна возвращать затраченное время в миллисекундах. Для измерения времени используйте System.currentTimeMillis() до и после выполнения переданной функции.
//
// Для проверки результата можно выполнить в ней например такой ресурсоёмкий код:

val myFunction = {
    val list = List(10000000) { (0..10000).random() }
    list.sorted()
}

fun timeTracker(action: () -> List<Int>): Long {
    val start = System.currentTimeMillis()
    action()
    return System.currentTimeMillis() - start
}

//
// Задания для работы со scope функциями
//
// Давайте создадим два класса, которые будут использоваться в заданиях для демонстрации работы scope функций с преобразованием объектов и инициализацией или обновлением полей. Классы будут представлять собой Person и Employee, где Employee может быть создан на основе данных класса Person.
//
// Классы для выполнения заданий
//
class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}

// Задание 2: Использование apply для инициализации объекта Employee
//
// Создайте объект Employee и используйте apply для инициализации его полей email и department.

val employee = Employee("Lisa", 22, "Dev").apply {
    email = "lisa@gmail.com"
    department = "IT"
}

// Задание 3: Использование also для логирования
//
// Создайте функцию, принимающую объект Person и выводящую информацию об объекте в консоль в красивом, отформатированном виде. Используй with для создания контекста Person и возможности использовать поля объекта напрямую без обращения к переменной.

fun printPersonInfo(person: Person) {
    with(person) {
        println("---- Person Info ----")
        println("Name: $name")
        println("Age: $age")
        println("Email: $email")
        println("---------------------")
    }
}


// Создайте объект Person и используйте also для добавления почты и печати данных в консоль с помощью метода который только что создали.

val person = Person("Alex", 21).also {
    it.email = "alexa@gmail.com"
}


// Задание 4: Использование with для преобразование Person в Employee
//
// Создайте объект класса Person. Используйте функцию with, чтобы создать из этого объекта Employee, указав дополнительно должность. Возвращаемым значением должен быть новый объект Employee.

val person1 = Person("Zach", 27)
val employee1 = with(person1) {
    Employee(name, age, "Manager")
}

// Задание 5: Использование run для преобразования и инициализации Employee
//
// Перепиши предыдущую задачу на использование run вместо with.

val person2 = Person("Lana", 28)
val employee2 = person2.run {
    Employee(name, age, "Senior Manager")
}

// Задание 6: Использование let для безопасного преобразования Person в Employee
//
// Создайте функцию toEmployee, которая расширяет класс Person, который может быть null. В функции используйте функцию let для создания Employee, только если объект Person не null. В противном случае возвращается null

fun Person?.toEmployee(position: String): Employee? = this?.let { person ->
    Employee(person.name, person.age, position)
}

val nullablePerson: Person? = Person("Reina", 32)
val nullPerson: Person? = null

fun main() {

    val time = timeTracker(myFunction)
    println("Время выполнения: ${time}ms")

    println("Employee: ${employee.name}, ${employee.email}, ${employee.department}")

    printPersonInfo(person)

    println("Employee from Person: ${employee1.name}, ${employee1.age}, ${employee1.position}")

    println("Employee via run: ${employee2.name}, ${employee2.age}, ${employee2.position}")

    println("Employee from nullable: ${nullablePerson.toEmployee("Analyst")?.name}")
    println("Employee from null: ${nullPerson.toEmployee("Analyst")}")
}