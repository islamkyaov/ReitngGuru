fun readDishName(): String {
    println("Введите название блюда:")
    return readLine() ?: ""
    }

fun readDishPrice(): Double {
    println("Введите цену блюда:")
    return readLine()?.toDoubleOrNull() ?: 0.0
    }

fun main() {
    val name = readDishName()
    val price = readDishPrice()
    println("Блюдо: $name, Цена: $price")
    }
