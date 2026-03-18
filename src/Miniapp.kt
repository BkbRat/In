import java.util.Scanner

fun main(){
    val input = Scanner(System. `in`)

    val texnika1 = Technology()
    texnika1.name = "TV"
    texnika1.company = "Samsung"
    texnika1.price = 1000.0

    val texnika2 = Technology()
    texnika2.name = "TV"
    texnika2.company = "Apple"
    texnika2.price = 2000.0

    val texnika3 = Technology()
    texnika3.name = "Fridge"
    texnika3.company = "LG"
    texnika3.price = 800.0

    val texnika4 = Technology()
    texnika4.name = "Phone"
    texnika4.company = "LG"
    texnika4.price = 450.0

    val texnika5 = Technology()
    texnika5.name = "Air conditioner"
    texnika5.company = "Shivaki"
    texnika5.price = 500.0

    val products = mutableListOf(
        texnika1,
        texnika2,
        texnika3,
        texnika4,
        texnika5
    )





    println("Welcome to our store!")
    while(true) {
        println("Select option")
        println("1. Show products")
        println("2. Search")
        println("3. Stop")
        val option1 = input.nextInt()

        when (option1) {
            1 -> {
                for (product in products){
                    println("${product.name}, ${product.company}")
                }
            }
            2 -> {

            }
            else -> return
        }
    }
}