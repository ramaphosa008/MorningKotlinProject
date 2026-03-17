fun main() {

    var firstname = "Cyril"
    var lastname  = "Mutua"
    var school = "eMobilis"

    println(firstname[0])        // Displaying a letter in a name in regards to its index position in the word
    println(lastname.uppercase())
    println(firstname.uppercase())

    println(lastname.lowercase())

    println(firstname + lastname)       //String Concatenation

    println(firstname +" "+  lastname)


    // String Interpolation
    println("My firstname is $firstname. I study at $school")

}