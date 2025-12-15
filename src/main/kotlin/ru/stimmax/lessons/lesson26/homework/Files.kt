package ru.stimmax.ru.stimmax.lessons.lesson26.homework

import java.io.File

fun main() {

// Задача 1
//
// Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!", а затем проверьте, существует ли файл. Реши задачу с использованием scope функции без создания переменной.


    File("workspace/task1/example.txt").apply {
        parentFile.mkdirs()
        writeText("Hello, Kotlin!")
    }.also {
        println("Файл существует: ${it.exists()}")
    }


// Задача 2
//
// Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её абсолютный путь.

    File("workspace/task2/testDir").apply {
        mkdirs()
    }.also {
        println("Это директория: ${it.isDirectory}")
        println("Абсолютный путь: ${it.absolutePath}")
    }


// Задача 3
//
// Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir с двумя вложенными поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти поддиректории. Используй scope функции для минимизации создания переменных а так же метод file.resolve("myDir") для создания нового объекта File путём добавления к существующему пути ещё одной секции. И так же для других директорий.

    File("workspace/task3/structure").apply {
        mkdirs()
    }.resolve("myDir").apply {
        mkdirs()
    }.also { myDir ->
        listOf("subDir1", "subDir2").forEach { subDir ->
            myDir.resolve(subDir).mkdirs()
        }

        println("Содержимое myDir: ${myDir.list()?.joinToString()}")
    }

// Задача 4
//
// Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и директорий. Удалите директорию workspace/task4 со всем содержимым

    File("workspace/task4/temp").apply {
        mkdirs()
        resolve("file1.txt").writeText("text1")
        resolve("file2.txt").writeText("text2")
        resolve("subdir").mkdirs()
        resolve("subdir/file3.txt").writeText("text3")
    }

    File("workspace/task4").deleteRecursively().also {
        println("Директория удалена: $it")
    }

// Задача 5
//
// Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение), а затем прочитайте файл и выведите только значения.

    val configFile = File("workspace/task5/config/config.txt").apply {
        parentFile.mkdirs()
        writeText("host=localhost\nport=8080\ndb=kotlin_db\nuser=admin\npass=12345")
    }

    configFile.readLines().forEach { line ->
        println(line.split("=")[1])
    }

// Задача 6
//
// Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов

    File("workspace").walk().forEach { file ->
        if (file.isDirectory) {
            println("Директория: ${file.absolutePath}")
        } else if (file.isFile) {
            println("Файл: ${file.absolutePath}")
        }
    }

// Задача 7
//
// Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md. Если файла нет, создайте его и запишите текст "This is a README file.". Проверьте текст в файле.

    val readmeFile = File("workspace/task7/docs/readme.md").apply {
        parentFile.mkdirs()
        if (!exists()) {
            writeText("This is a README file.")
        }
    }

    println("Текст файла: ${readmeFile.readText()}")

// Задача 8
//
// Создайте файлы
//
//     workspace/task8/data/1/4/prod/data14.mysql
//     workspace/task8/data/2/3/prod/data23.mysql
//     workspace/task8/data/5/2/prod/data52.mysql
//
// Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя структуру директорий. Для копирования используй метод copyTo. Для получения относительного пути начиная от data используй relativeTo от пути до файла, передавая в него путь до базовой директории (то-есть data). Полученный relative фрагмент можно присоединить к пути бэкапа через resolve и таким образом получить путь назначения копирования, например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.

    val dataDir = File("workspace/task8/data")
    val backupDir = File("workspace/task8/backup")

    listOf("1/4/prod", "2/3/prod", "5/2/prod").forEach { path ->
        dataDir.resolve("$path/data${path[0]}${path[2]}.mysql").apply {
            parentFile.mkdirs()
            writeText("Data for $path")
        }
    }

    backupDir.mkdirs()

    dataDir.walk().filter { it.isFile }.forEach { file ->
        val relativePath = file.relativeTo(dataDir)
        val backupFile = backupDir.resolve(relativePath)
        backupFile.parentFile.mkdirs()
        file.copyTo(backupFile, overwrite = true)
    }

    println("Файлы в backup:")
    backupDir.walk().filter { it.isFile }.forEach { println(it.path) }

}