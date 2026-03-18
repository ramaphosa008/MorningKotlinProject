fun main() {

    //While loop
    var num = 20
    while (num <= 25){
        println("Number is $num")
        num ++
    }

    println()

    // FOR loop
    for(x in 30..40){
        println("Number is $x")
    }

    println()

    for(letter in 'a'..'d'){
        println("My letter is $letter")
    }

    println()

    var i = 0
    while (i < 10) {
        println(i)
        i++
        if (i == 4) {
            break
        }
    }

    println()

    //Arrays
    var cars = arrayOf("Volvo", "Porsche", "Toyota")

    for ( car in cars){
        println(car)
    }

}