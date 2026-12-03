fun main() {

    println("Enter a Number")
    var num: Int = Integer.valueOf(readln())

    if (num % 2 == 0) {
        println("Number is EVEN")
    } else {
        println("Number is ODD")
    }

    if (num > 0) {
        println("Number is POSITIVE")
    }
    else if (num < 0) {
        println("Number is NEGATIVE")
    }
    else {
        println("Number is ZERO")
    }

}