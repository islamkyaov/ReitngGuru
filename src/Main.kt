data class Dish(
    val id: Int,
    val name: String,
    val category: String,
    val ingredients: List<String>
) {
    fun printInfo() {
        println("ID: $id")
        println("Название: $name")
        println("Категория: $category")
        println("Ингредиенты: ${ingredients.joinToString(", ")}")
    }
}

fun readDishName(): String {
    println("Введите название блюда:")
    return readLine() ?: ""
}

fun readDishPrice(): Double {
    println("Введите цену блюда:")
    return readLine()?.toDoubleOrNull() ?: 0.0
}

fun main() {
    val dish = Dish(
        id = 1,
        name = readDishName(),
        category = "Основное блюдо",
        ingredients = listOf("макароны", "соус", "сыр")
    )

    val price = readDishPrice()

    dish.printInfo()
    println("Цена: $price")
}