fun main() {

    var number = Math.sqrt(169.0)
    println(number)

    var num = Math.max(30, 56)
    println(num)

    day()

    println()

    student("Giovanni", 22)
    student("Ginna", 19
    )

}


// User-defined functions - are always created outside the main function but are called upon between the main function
fun day(){
    println("Today is Wednesday")
}

// Use of Parameters
fun student(name:String, age:Int){
    println("$name is $age years old")

}