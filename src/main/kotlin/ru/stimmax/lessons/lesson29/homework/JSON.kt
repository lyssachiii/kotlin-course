package ru.stimmax.ru.stimmax.lessons.lesson29.homework

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

fun main() {

// Задание 1
// Создай дата класс сотрудника компании Employee, содержащий:
// имя
// статус трудоустройства (булево)
// дата рождения (строка)
// должность CharacterTypes
// список подчинённых с типом Employee

    data class Employee(
        val name: String,
        val isEmployed: Boolean,
        val birthDate: String,
        val position: CharacterTypes,
        val subordinates: List<Employee> = emptyList()
    )

// Задание 2
// Создай объекты рабочей группы так, чтобы у CTO был PM и CRM, у PM было два тим-лида (на фронт и бэк) и у каждого было по группе сотрудников подходящего для его стека профиля.

    val frontendDev1 = Employee(
        name = "Алексей",
        isEmployed = true,
        birthDate = "1990-05-15",
        position = CharacterTypes.FRONTEND_DEV
    )

    val frontendDev2 = Employee(
        name = "Мария",
        isEmployed = true,
        birthDate = "1992-08-22",
        position = CharacterTypes.FRONTEND_DEV
    )

    val backendDev1 = Employee(
        name = "Иван",
        isEmployed = true,
        birthDate = "1988-03-10",
        position = CharacterTypes.BACKEND_DEV
    )

    val backendDev2 = Employee(
        name = "Ольга",
        isEmployed = true,
        birthDate = "1991-11-30",
        position = CharacterTypes.BACKEND_DEV
    )

    val qaEngineer = Employee(
        name = "Дмитрий",
        isEmployed = true,
        birthDate = "1993-07-18",
        position = CharacterTypes.QA
    )

    val uxUiDesigner = Employee(
        name = "Анна",
        isEmployed = true,
        birthDate = "1994-02-25",
        position = CharacterTypes.UX_UI
    )

    val sysAdmin = Employee(
        name = "Сергей",
        isEmployed = true,
        birthDate = "1985-12-05",
        position = CharacterTypes.SYSADMIN
    )

    val frontendTeamLead = Employee(
        name = "Артем",
        isEmployed = true,
        birthDate = "1987-06-14",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(frontendDev1, frontendDev2, uxUiDesigner)
    )

    val backendTeamLead = Employee(
        name = "Павел",
        isEmployed = true,
        birthDate = "1986-09-20",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(backendDev1, backendDev2, qaEngineer, sysAdmin)
    )

    val projectManager = Employee(
        name = "Екатерина",
        isEmployed = true,
        birthDate = "1989-04-12",
        position = CharacterTypes.PM,
        subordinates = listOf(frontendTeamLead, backendTeamLead)
    )

    val customerManager = Employee(
        name = "Наталья",
        isEmployed = true,
        birthDate = "1990-01-08",
        position = CharacterTypes.CRM
    )

    val chiefTechnologyOfficer = Employee(
        name = "Виктор",
        isEmployed = true,
        birthDate = "1980-11-03",
        position = CharacterTypes.CTO,
        subordinates = listOf(projectManager, customerManager)
    )

// Задание 3
// Создай функцию в которой:
// сериализуй CTO в текст с настройкой prettyPrinting
// текст запиши в файл в корне проекта.

    fun serializeCTOToFile() {
        val gson: Gson = GsonBuilder()
            .setPrettyPrinting()
            .create()

        val json = gson.toJson(chiefTechnologyOfficer)

        val file = File("cto_data.json")
        file.writeText(json)

        println("Данные CTO записаны в файл: ${file.absolutePath}")
    }

// Задание 4
// Создай функцию в которой:
// прочитай текст из файла
// десериализуй его в объект класса Employee
// распечатай в консоль

    fun deserializeCTOFromFile() {
        val file = File("cto_data.json")

        if (!file.exists()) {
            println("Файл не найден: ${file.absolutePath}")
            return
        }

        val json = file.readText()
        val gson = Gson()
        val cto = gson.fromJson(json, Employee::class.java)

        println("\nДесериализованный объект CTO:")
        println("Имя: ${cto.name}")
        println("Должность: ${cto.position}")
        println("Количество подчиненных: ${cto.subordinates.size}")
        println("Сотрудники первого уровня:")
        cto.subordinates.forEach { println("  - ${it.name} (${it.position})") }
    }
}

