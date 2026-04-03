package com.example.kotlincollections.set

fun main() {
    val set1 = hashSetOf(11,22,33,33)
    set1.add(101)
    set1.add(202)
    val newSet = setOf(404,505,606)
    set1.addAll(newSet)
    println(set1)
    for(items in set1) {
        println(items)
    }

    val captain = hashSetOf("Hashirama","Sunita","Pikachu","Maya","Rita","Ritu")

    println("element of index 3:" + captain.elementAt(3))
    println("index of element:" + captain.indexOf("Maya"))
    println("last index of element " + captain.lastIndexOf("Ritu"))

    val hashCap = hashSetOf(1,2,3,4,"Raman","Smiri","Maya","Dymon","Ritu")
    val name = "Ritu"
    val num = 5
    println(hashCap.contains(name))
    println("the set contains the element $num or not" + hashCap.contains(num))
    println(hashCap.containsAll(setOf(11,33,"Dymon","Waner")))

    set1.remove(202)

    val set2 = hashSetOf("Piks","of","peaks")
    println(set2)

}