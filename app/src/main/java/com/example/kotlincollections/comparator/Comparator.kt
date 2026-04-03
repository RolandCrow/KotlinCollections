package com.example.kotlincollections.comparator

fun main() {
    val lengthComparator = Comparator { str1: String, str2: String ->
        str1.length - str2.length
    }
    println(listOf("aaa","bb","c").sortedWith(lengthComparator))
    // [c, bb, aaa]
    println(listOf("aaa","bb","c").sortedWith(compareBy {
        it.length
    }))
    // [c, bb, aaa]

}