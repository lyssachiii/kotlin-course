package ru.stimmax.lessons.lesson30.homework

class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    fun getItemCount(itemName: String): Int {
        return items[itemName] ?: 0  // ← Исправлено: возвращаем 0 если ключа нет
    }

    /**
     * Добавляет инвентарь в хранилище к существующему.
     * @param itemName название инвентаря
     * @param quantity количество инвентаря
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    fun addItem(itemName: String, quantity: Int) {
        require(quantity >= 0) { "Количество не может быть отрицательным" }

        val currentQuantity = items[itemName] ?: 0
        val newQuantity = currentQuantity + quantity

        checkCapacity(quantity) // Исправлено: проверяем capacity перед добавлением

        items[itemName] = newQuantity // Исправлено: суммируем, а не заменяем
    }

    /**
     * Удаляет инвентарь из хранилища
     * @param itemName название инвентаря
     * @param quantity количество инвентаря для удаления
     * @return true если удаление произошло и false если удаление невозможно, например нет наименования или нужного количества
     */
    fun removeItem(itemName: String, quantity: Int): Boolean {
        require(quantity >= 0) { "Количество не может быть отрицательным" }

        val currentQuantity = items[itemName] ?: 0

        if (currentQuantity == 0) return false // Предмета нет
        if (quantity > currentQuantity) return false // Недостаточно предметов

        items[itemName] = currentQuantity - quantity

        // Если количество стало 0, удаляем запись из map
        if (items[itemName] == 0) {
            items.remove(itemName)
        }

        return true // Исправлено: возвращаем true при успешном удалении
    }

    /**
     * Проверяет, что количество объектов в инвентаре с учётом добавляющихся не превысит допустимого количества
     * @param itemsForAdding количество объектов для добавления
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    private fun checkCapacity(itemsForAdding: Int) {
        val totalAfterAdding = items.values.sum() + itemsForAdding
        check(totalAfterAdding <= capacity) {
            "Количество инвентаря не должно превышать $capacity единиц. " +
                    "Текущее: ${items.values.sum()}, пытаемся добавить: $itemsForAdding"
        }
    }
}