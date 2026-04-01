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
        println()
    }
}
fun showMenu(menu: List<Dish>) {
    println("=== МЕНЮ ===")
    menu.forEach { it.printInfo() }
}
fun main() {
    val menu = listOf(
        Dish(1, "Паста", "Основное", listOf("макароны", "соус", "сыр")),
        Dish(2, "Салат Цезарь", "Салаты", listOf("курица", "салат", "соус")),
        Dish(3, "Суп", "Первые блюда", listOf("вода", "овощи", "мясо"))
    )
    showMenu(menu)
}