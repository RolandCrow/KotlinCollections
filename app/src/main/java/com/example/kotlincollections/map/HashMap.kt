package com.example.kotlincollections.map

fun main() {

    val hashMap1 = HashMap<String,Int>()
    println(hashMap1)
    hashMap1["Iron Man"] = 0
    hashMap1["Spider Man"] = 1
    hashMap1["Thor"] = 100
    hashMap1["Nick Fury"] = 1000
    hashMap1["Hawkeye"] = 1800
    hashMap1["Cap"] = 2000

    for(key in hashMap1.keys) {
        println("Element at key $key is: ${hashMap1[key]}")
    }

    val secondHashmap = HashMap<String,Int>(hashMap1)

    for(key in secondHashmap.keys) {
        println("Element at key $key is: ${secondHashmap.keys}")
    }
    hashMap1.replace("Cap", 2100)
    hashMap1.containsKey("Thor")



}