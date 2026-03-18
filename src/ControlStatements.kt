fun main() {


    // Program to check for room condition
    var temperature = 56

    if (temperature > 25 ) {
        println("It is too hot")
    }
    else if (temperature < 25){
        println("It is too cold")
    }

    else {
        println("Normal temperature")
    }

    println()

    // Program to check for even or odd no.s

    var number = 20

    if (number % 2 == 0){
        println("My number is $number")
        println("$number is an even number")
    }

    else {
        println("$number is an odd number")
    }
}