package com.example.kotlincollections.list

fun main() {

    val arrayLists = ArrayList<String>()
    arrayLists.add("Apple")
    arrayLists.add("Orange")

    for (x in arrayLists) {
        println(x)
    }
    arrayLists.add(1,"Banan")
    for(x in arrayLists) {
        println(x)
    }

    val arrayList1 = ArrayList<String>()
    arrayList1.addAll(arrayLists)
    for(c in arrayList1) {
        println(c)
    }

    val arrayList2 = ArrayList<Int>()
    arrayList2.add(22)
    arrayList2.add(14)
    arrayList2.add(99)
    arrayList2.add(17)
    arrayList2.add(56)

    for(r in arrayList2) {
       println("$r")
    }
    println("${arrayList2[3]}")

    val arrayList4 = ArrayList<String>()

    arrayList4.add("Piiks")
    arrayList4.add("of")
    arrayList4.add("Piiks:")
    arrayList4.add("Portal")

    for(r in arrayList4) {
        println(r)
    }
    arrayList4[3] = "Compute Science tutorials for students"

    for(r in arrayList4) {
        println(r)
    }

    println("Index of element is " + arrayList4.indexOf("Piiks"))
    arrayList4.remove("of")
    arrayList2.clear()

}