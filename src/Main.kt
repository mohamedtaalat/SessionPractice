import java.util.Locale.getDefault

fun main() {
    val menu:List<List<String>>  = listOf(
        listOf("Shaorma","100"),
        listOf("Koshary","50"),
        listOf("Fried chicken","150"),
        listOf("Fata","70")
    )
    val additions: List<List<String>> = listOf(
        listOf("Nuts","50"),
        listOf("Chips","20"),
        listOf("cola","25")
    )
    showItems(menu)
    println("==============================")
    println("Please enter the name of item you want")
    var mainDish: List<String>?
    while(true) {
        val item: String = readln()
        mainDish = checkItem(item = item, items = menu)
        if(mainDish!=null){
            break
        }
        println("You enter a name for invalid item please enter it again")
    }
    println("==============================")
    println("If you want any addition please enter 1 if not please enter 0")
    var choice: Int?
    var addition: List<String>?
    while(true){
        choice=readln().toIntOrNull() //entered as String
        if(choice!=null){
            break
        }
        println("You entered invalid number")
    }
    if (choice==1){
        println("==============================")
        showItems(items = additions)
        println("==============================")
        println("Please enter the name of item you want")
        while(true) {
            val item: String = readln()
            addition = checkItem(item = item, items = additions)
            if(addition!=null){
                break
            }
            println("You enter a name for invalid item please enter it again")
        }
    }
    else addition =null
    println("==============================")
    val price=calculatePrice(mainDish,  addition)
    println("The price of order is $price")
    println("==============================")
    println("If you want to pay with visa please enter 1 if not please enter 0")
    while(true){
        choice=readln().toIntOrNull() //entered as String
        if(choice!=null){
            break
        }
        println("You entered invalid number")
    }
    if (choice==1)println("Pay with visa")
    else println("Pay cash")

}
fun showItems(items: List<List<String>>){
    for (i in items){
        println("The name of item ${i[0]} The price of item is ${i[1]}")
    }
}
fun checkItem(items: List<List<String>>, item:String): List<String>? {
    for (i in items){
        if(item.lowercase(getDefault()) == i[0].lowercase(getDefault()))return i
    }
    return null
}
fun calculatePrice(mainDish:List<String>,addition: List<String>?): Int {
    if(addition!=null){
        return mainDish[1].toInt()+addition[1].toInt()
    }
    return mainDish[1].toInt()
}

