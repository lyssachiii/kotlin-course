package ru.stimmax.lessons.lesson30.homework

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class InventoryManagerTest {

    private lateinit var inventoryManager: InventoryManager

    @BeforeEach
    fun setUp() {
        // capacity = 5, как в примере
        inventoryManager = InventoryManager(5)
    }


    @Test
    fun `getItemCount возвращает количество существующего предмета`() {
        inventoryManager.addItem("Яблоко", 2)
        assertEquals(2, inventoryManager.getItemCount("Яблоко"))
    }

    @Test
    fun `getItemCount возвращает 0 для несуществующего предмета`() {
        assertEquals(0, inventoryManager.getItemCount("Несуществующий"))
    }

    @Test
    fun `getItemCount работает с несколькими предметами`() {
        inventoryManager.addItem("Яблоко", 2)
        inventoryManager.addItem("Банан", 1)
        assertEquals(2, inventoryManager.getItemCount("Яблоко"))
        assertEquals(1, inventoryManager.getItemCount("Банан"))
    }


    @Test
    fun `addItem добавляет новый предмет`() {
        inventoryManager.addItem("Яблоко", 3)
        assertEquals(3, inventoryManager.getItemCount("Яблоко"))
    }

    @Test
    fun `addItem суммирует количество при повторном добавлении`() {
        inventoryManager.addItem("Яблоко", 2)
        inventoryManager.addItem("Яблоко", 1)
        assertEquals(3, inventoryManager.getItemCount("Яблоко"))
    }

    @Test
    fun `addItem бросает исключение при превышении capacity`() {
        inventoryManager.addItem("Яблоко", 3)

        val exception = assertThrows<IllegalStateException> {
            inventoryManager.addItem("Банан", 3) // 3 + 3 = 6 > 5
        }
        assertTrue(exception.message!!.contains("не должно превышать 5"))
    }

    @Test
    fun `addItem бросает IllegalArgumentException для отрицательного количества`() {
        assertThrows<IllegalArgumentException> {
            inventoryManager.addItem("Яблоко", -1)
        }
    }


    @Test
    fun `removeItem возвращает true при успешном удалении`() {
        inventoryManager.addItem("Яблоко", 3)
        assertTrue(inventoryManager.removeItem("Яблоко", 2))
        assertEquals(1, inventoryManager.getItemCount("Яблоко"))
    }

    @Test
    fun `removeItem возвращает false если предмета не существует`() {
        assertFalse(inventoryManager.removeItem("Несуществующий", 1))
    }

    @Test
    fun `removeItem возвращает false при недостаточном количестве`() {
        inventoryManager.addItem("Яблоко", 2)
        assertFalse(inventoryManager.removeItem("Яблоко", 3))
        assertEquals(2, inventoryManager.getItemCount("Яблоко"))
    }

    @Test
    fun `removeItem полностью удаляет предмет при вычитании всего количества`() {
        inventoryManager.addItem("Яблоко", 3)
        assertTrue(inventoryManager.removeItem("Яблоко", 3))
        assertEquals(0, inventoryManager.getItemCount("Яблоко"))
    }

    @Test
    fun `removeItem возвращает true при удалении 0 предметов`() {
        inventoryManager.addItem("Яблоко", 3)
        assertTrue(inventoryManager.removeItem("Яблоко", 0))
        assertEquals(3, inventoryManager.getItemCount("Яблоко"))
    }

    @Test
    fun `removeItem бросает IllegalArgumentException для отрицательного количества`() {
        inventoryManager.addItem("Яблоко", 3)
        assertThrows<IllegalArgumentException> {
            inventoryManager.removeItem("Яблоко", -1)
        }
    }


    @Test
    fun `комплексный тест с заполнением до capacity`() {
        inventoryManager.addItem("A", 2)
        inventoryManager.addItem("B", 2) // 2 + 2 = 4
        inventoryManager.addItem("A", 1) // Теперь A = 3, B = 2, всего 5

        assertEquals(3, inventoryManager.getItemCount("A"))
        assertEquals(2, inventoryManager.getItemCount("B"))


        assertThrows<IllegalStateException> {
            inventoryManager.addItem("C", 1)
        }


        assertTrue(inventoryManager.removeItem("B", 1))
        inventoryManager.addItem("C", 1) // Теперь можно
    }

    @Test
    fun `тест на правильность логики capacity`() {

        inventoryManager.addItem("Предмет", 5)


        inventoryManager.removeItem("Предмет", 2)


        inventoryManager.addItem("Другой", 2)
        assertEquals(3, inventoryManager.getItemCount("Предмет"))
        assertEquals(2, inventoryManager.getItemCount("Другой"))
    }
}