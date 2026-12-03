fun main() {

    println("Enter First Number")
    var num1: Int = Integer.valueOf(readln())

    println("Enter Second Number")
    var num2: Int = Integer.valueOf(readln())

    println("Enter Operator (+, -, *, /)")
    var op: String? = readln()

    if (op == "+") {
        println("Addition : ${num1 + num2}")
    }
    else if (op == "-") {
        println("Subtraction : ${num1 - num2}")
    }
    else if (op == "*") {
        println("Multiplication : ${num1 * num2}")
    }
    else if (op == "/") {
        if (num2 != 0) {
            println("Division : ${num1 / num2}")
        }
        else {
            println("Cannot divide by zero")
        }
    }
    else {
        println("Invalid Operator")
    }
}