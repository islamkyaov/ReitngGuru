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
fun main() {
    val dish = Dish(
        id = 1,
        name = "Паста",
        category = "Основное блюдо",
        ingredients = listOf("макароны", "соус", "сыр")
    )
    dish.printInfo()
}