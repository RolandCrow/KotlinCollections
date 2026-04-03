package com.example.kotlincollections.set

fun main() {
    val set1 = setOf("Piiks","of","Piiks")
    val set2 = setOf("P", "o", "p")
    val set3 = setOf(1,2,3,4)

    for(item in set1) {
        println(item)
    }
    for(item in set2) {
        println(item)
    }

    for(item in set2) {
        println(item)
    }

    val captain = setOf(1,2,3,4,"Kama","Sidni","Ritual","PayPal","Oman","Kamila")
    println("The element of index 2 is:" + captain.elementAt(2))

    println("The index of element is" + captain.indexOf("Sidni"))
    println("The last index of element is" + captain.lastIndexOf("Kamila"))

    println(captain.first())
    println(captain.last())

    val num1 = setOf(101,202,303,404,505,606,708,808)
    println("Number of element in the set" + num1.count())
    println("Maximum of element in the set" + num1.max())
    println("Minimum element in the set" + num1.min())

    println("Sum of the elements in the set is " + num1.sum())
    println("Average of elements in the set is" + num1.average())

    val names = "Sidni"
    println(captain.contains(names))
    println(captain.containsAll(setOf("Sidni","Ritual","PayPal")))

    val number = setOf(1,2,3,45)
    println(number.mapNotNull {
        if(it == 2) null else it * 3
    })
    println(number.mapIndexedNotNull { index,value ->
        if(index == 0) null else index * value
    })
    // [3, 9, 135]
    //[2, 6, 135]
    val numbers2 = linkedSetOf("one","two","three","four","five")
    println(numbers2.elementAt(3))
    println(numbers2.first())
    println(numbers2.last())
    // four
    //one
    //five
    println(numbers2.elementAtOrNull(5))
    println(numbers2.elementAtOrElse(5) { index ->
        "Element for index $index is undefined"
    })
    // null
    //Element for index 5 is undefined
    val numbers3 = setOf("one","two","three")
    println(numbers3 union setOf("four","five"))
    println(setOf("four","five") union numbers3)
    println(numbers3 intersect setOf("two","one"))
    println(numbers3 subtract setOf("three","four"))
    println(numbers3 subtract setOf("four","three"))
    //[one, two, three, four, five]
    //[four, five, one, two, three]
    //[one, two]
    //[one, two]
    //[one, two]
    val days = listOf("saturday","sunday","saturday")
    val fastHolidays = days.toHashSet()
    val orderedHolidays = days.toSet()
    println(fastHolidays)
    println(orderedHolidays)
    // [sunday, saturday]
    //[saturday, sunday]
    val isHoliday = "sunday" in days
    println(isHoliday)
    // true
    val numbers4 = setOf(-2,-1,3,4,5)
    val hasPositive = numbers4.any { it > 0 }
    val allPositive = numbers4.all { it > 0 }
    val withoutZero = numbers4.none {it == 0}
    println(hasPositive)
    println(allPositive)
    println(withoutZero)
    // true
    //false
    //true
}