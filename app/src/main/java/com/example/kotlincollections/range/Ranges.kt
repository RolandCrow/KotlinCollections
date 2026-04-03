package com.example.kotlincollections.range

class Versions(val major: Int,val minor: Int): Comparable<Versions> {
    override fun compareTo(other: Versions): Int {
        if(this.major != other.major) {
            return this.major - other.major
        }
        return this.minor - other.minor
    }
}

fun main() {
    for(i in 1..4) {
        println(i)
    }
    //1
    //2
    //3
    //4
    for(i in 4 downTo 1) {
        print(i)
    }
    //  4321
    for(i in 1..8 step 2) {
        print(i)
    }
    println()
    for(i in 8 downTo 1 step 2) {
        print(i)
    }
    // 1357
    //8642
    for(i in 1 until 10) {
        print(i)
    }
    // 123456789
    val versionRange = Versions(1,11)..Versions(1,30)
    println(Versions(0,9) in versionRange)
    println(Versions(1,20) in versionRange)
    // false
    //true
    println((1..10).filter { it % 2 == 0 })
    // [2, 4, 6, 8, 10]

}