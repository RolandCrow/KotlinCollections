package com.example.kotlincollections.map

fun main() {
    val map1 = mapOf(1 to "Peaks",2 to "of",3 to "peak")
    println(map1)

    val map2 = mapOf(1 to "One", 2 to "Two", 3 to "Three", 4 to "Four")
    println(map2.entries)
    println("Map keys ${map2.keys}")
    println("Map values ${map2.values}")

    val rank1 = mapOf(1 to "Canada", 2 to "WestAfrica",3 to "Russia", 4 to "London")
    println("size of the map ${rank1.size}")
    println("size of the map ${rank1.count()}")

    val rank2 = mapOf(1 to "Kashmir", 2 to "London", 3 to "Russia", 4 to "Canada")
    println("The Team having rank #1 ${rank2[1]}")
    println("The Team having rank #3: ${rank2.getValue(3)}")
    println("The Team having rank #4: ${rank2.getOrDefault(4,0)}")
    val teams = rank2.getOrElse(2) { 0 }
    println(teams)

    val colorTopToBottom = mapOf("pink" to 1, "orange" to 2, "green" to 3, "purple" to 4,
         "grey" to 5,"brown" to 6, "blue" to 7)
    val color = "orange"
    if(colorTopToBottom.containsKey(color)) {
        println("Yes, it's contains color $color")
    } else {
        println("No, it does not contain color: $color")
    }
    val value = 9
    if(colorTopToBottom.containsValue(value)) {
        println("Yes, it's contains value: $value ")
    } else {
        println("No,it does not contain $value")
    }

    val numbers = setOf(1,2,3)
    println(numbers.map { it * 2 })
    println(numbers.mapIndexed { index, i -> index * i  })
    // [2, 4, 6]
    //[0, 2, 6]
    val numbersMap = mapOf("key1" to 1,"key2" to 2, "key3" to 3, "key45" to 45)
    println(numbersMap.mapKeys { it.key.uppercase() })
    println(numbersMap.mapValues { it.value.plus(it.key.length)})
    // {KEY1=1, KEY2=2, KEY3=3, KEY45=45}
    //{key1=5, key2=6, key3=7, key45=50}
    val numbersMap2 = mapOf("key1" to 1, "key2" to 2, "key3" to 3, "key11" to 11)
    val filteredMap = numbersMap2.filter { (key,value) ->
        key.endsWith("1") && value > 10
    }
    val filteredKeys = numbersMap2.filterKeys { it.endsWith("1") }
    val filteredValues = numbersMap2.filterValues { it > 10 }
    println(filteredMap)
    println(filteredKeys)
    println(filteredValues)
    // {key11=11}
    val numbers2 = mutableListOf(1,2,3,4,5)
    numbers2.remove(3)
    println(numbers2)
    // [1, 2, 4, 5]
    val numbers3 = mutableListOf(1,2,3,4,5)
    numbers3.retainAll { it >= 3 }
    println(numbers3)
    // [3, 4, 5]
    val numbersMap3 = mapOf("one" to 1,"two" to 2,"three" to 3)
    println(numbersMap3["one"])
    println(numbersMap3.getOrDefault("four",10))
    println(numbersMap3["five"])
    println(numbersMap3.keys)
    println(numbersMap3.values)
    // 1
    //10
    //null
    // [one, two, three]
    //[1, 2, 3]
    val numbersMap4 = mapOf("one" to 1,"two" to 2,"three" to 3)
    println(numbersMap4 + Pair("four",4))
    println(numbersMap4 + Pair("one",10))
    println(numbersMap4 + mapOf("five" to 5, "one" to 11))
    println(numbersMap4 - "one")
    println(numbersMap4 - listOf("two","four"))
    // {one=1, two=2, three=3, four=4}
    // {one=10, two=2, three=3}
    // {one=11, two=2, three=3, five=5}
    // {two=2, three=3}
    //{one=1, three=3}
    val numbersMap5 = mutableMapOf("one" to 1,"two" to 2)
    numbersMap5["three"] = 3
    println(numbersMap5)
    numbersMap5.putAll(setOf("four" to 4, "five" to 5))
    println(numbersMap5)
    numbersMap5.remove("four")
    println(numbersMap5)
    // {one=1, two=2, three=3}
    //{one=1, two=2, three=3, four=4, five=5}
    //{one=1, two=2, three=3, five=5}
    val numbersMap6 = mutableMapOf("one" to 1,"two" to 2,"three" to 3, "threeAgain" to 3)
    numbersMap6.keys.remove("one")
    println(numbersMap6)
    numbersMap6.values.remove(3)
    println(numbersMap6)
    // {two=2, three=3, threeAgain=3}
    //{two=2, threeAgain=3}
    
}