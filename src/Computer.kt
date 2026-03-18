import java.util.Scanner

fun main () {
    val input = Scanner(System. `in`)

    val computer1 = Technology()
    computer1.name = "MacBookAir"
    computer1.company = "Apple"
    computer1.price = 1000.0

    val computer2 = Technology()
    computer2.name = "MacBookPro"
    computer2.company = "Apple"
    computer2.price = 1250.0

    val computer3 = Technology()
    computer3.name = "iMac"
    computer3.company = "Apple"
    computer3.price = 950.0

    val computer4 = Technology()
    computer4.name = "Mac Mini"
    computer4.company = "Apple"
    computer4.price = 1500.0

    val computer5 = Technology()
    computer5.name = "Mac Studio"
    computer5.company = "Apple"
    computer5.price = 2000.0

    val products = mutableListOf(
        computer1,
        computer2,
        computer3,
        computer4,
        computer5
    )

    println("Welcome to our company")

    while(true) {
        println("Select option")
        println("1. Show products")
        println("2. Search")
        println("3. Stop")
        val option1 = input.nextInt()
        when (option1) {
            1 -> {
                showList(products)
            }
            2 -> {
                println("1. Search by name")
                println("2. Search by brand")
                val option2 = input.nextInt()
                when(option2) {
                    1 -> {
                        val search1 = input.next()
                        val searchList = products.filter {
                            it.name.lowercase().contains(search1.lowercase())
                        }

                        showList(searchList)
                    }
                    2 -> {
                        val search2 = input.next()
                        val searchList = products.filter {
                            it.company.lowercase().contains(search2.lowercase())
                        }

                        showList(searchList)
                    }
                }
            }
            else -> return
        }
    }


}

fun showList(products: List<Technology>) {
    for(product in products) {
        println("${product.name}, ${product.company}")
    }
}
//fun showsearchresults(products: List<Technology> , search: String) {
//    val searchList = products.filter {
//        it.company.lowercase().contains(search.lowercase())
//    }
//    showList(searchList)
//}