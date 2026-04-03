package com.example.kotlincollections.scopes

fun main() {
    val hexNumberRegex = run {
        val digits = "0-9"
        val hexDigits = "A-Fa-f"
        val sign = "+-"
        Regex("[$sign]?[$digits$hexDigits]+")
    }
    for(match in hexNumberRegex.findAll("+1234 -FFFF not-a-number")) {
        println(match.value)
    }
    // +1234
    //-FFFF
    //-a
    //be

}