package com.example.kotlincollections.sequence

// Последовательности позволяют избежать создания
//промежуточных результатов для каждого шага, тем самым повышая
//производительность всей цепочки вызовов. Однако “ленивый” характер
//последовательностей добавляет некоторые накладные расходы, которые
//могут быть значительными при обработке небольших коллекций или при
//выполнении более простых вычислений.

fun main() {

    val numberSequence = sequenceOf("four","three","two","one")
    val numbers = listOf("one","two","three","four")
    val numbersSequence = numbers.asSequence()
    val oddNumbers = generateSequence(1) {it + 2}
    println(oddNumbers.take(5).toList())

    val oddNumbers2 = sequence {
        yield(1)
        yieldAll(listOf(3,5))
        yieldAll(generateSequence(7) {it + 2})
    }

    println(oddNumbers2.take(5).toList())

    val words = "The quick brown fox jumps over the lazy dog".split(" ")
    val lengthList = words.filter { it.length > 3 }
        .map { println("${it.length} $it"); it}
        .take(4)
    println(lengthList)

    val wordsSequence = words.asSequence().filter { it.length > 3 }
        .map { println("$it ${it.length}"); it}
        .take(4)

    println(wordsSequence.toList())


// quick 5
//brown 5
//jumps 5
//over 4
//[quick, brown, jumps, over]



}