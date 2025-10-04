package id.ac.polbeng.febykurniawati.test_kelas

class Greeter {
    var text: String = ""
    fun greet() {
        println("Hello object world!")
    }
    fun greet(name: String) {
        println("$text $name")
    }
    fun with_ret_val(name: String): String {
        return "$text $name"
    }
}
fun main() {
    val greeter = Greeter()
    greeter.greet()
}