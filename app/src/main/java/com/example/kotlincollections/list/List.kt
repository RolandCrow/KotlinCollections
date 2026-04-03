package com.example.kotlincollections.list

import java.util.Locale
import kotlin.math.sign
import kotlin.random.Random

fun main() {

    val r = listOf('1', '2', '3')
    println(r.size)
    println(r.indexOf('3'))
    println(r[2])

    val r1 = listOf("Veena", "Shivam", "Pihu", "Rajat")
    println("Size of list ${r1.size}")
    println("The index of the element Rajat is" + r1.indexOf("Rajat"))

    for (i in r1.indices) {
        println(r1[i])
    }

    val numbs = listOf(13, 43, 29, 22, 0, 9, 23, 54, 11)
    val numb1 = numbs[0]
    println(numb1)
    val numb2 = numbs[7]
    println(numb2)

    val index1 = numbs.indexOf(1)
    val index2 = numbs.lastIndexOf(1)
    val index3 = numbs.lastIndex
    println("$index1, $index2, $index3")

    val numbs1 = listOf(14, 65, 33, 31, 0, 22, 9, 64, 19)
    println(numbs1.first())
    println(numbs1.last())

    val names1 = listOf("Guava", "Cheese", "Rashmor", "Shive", "PayPal", "Dunhill", "Asia", "Elis")
    for (name in names1) {
        println("$name,")
    }

    for (r in 0 until names1.size) {
        println(names1[r])
    }

    names1.forEachIndexed { r, s -> names1[r] }

    val it: ListIterator<String> = names1
        .listIterator()
    while (it.hasNext()) {
        val r = it.next()
        println(r)
    }

    val list = listOf(33, 54, 87, 32, 92, 12, 0, 15, 69)
    val asc1 = list.sorted()
    println(asc1)
    val desc1 = list.sortedDescending()
    println(desc1)

    val list1 = listOf(81, 24, 37, 11, 27, 43, 0, 55, 76)
    val rest1 = list1.contains(0)
    if (rest1) {
        println("list contains 0")
    } else {
        println("list doesn't contain 0")
    }
    val result2 = list1.containsAll(listOf(3, -1))
    if (result2) {
        println("list contains 3 and - 1")
    } else {
        println("list doesn't contain 3 and - 1")
    }

    val numbers = listOf("one", "two", "three", "four", "five")
    val longerThen3 = numbers.filter { it.length > 3 }
    val lessThen3 = numbers.filter { it.length <= 3 }
    println(longerThen3)
    println(lessThen3)
    // [three, four, five]
    // [one, two]

    val numbers2 = listOf("one", "two", "three", "four", "five")
    println(numbers2.associateWith { it.length })
    // {one=3, two=3, three=5, four=4, five=4}

    val numbers3 = listOf("one", "two", "three", "four", "five")
    val filterResults = mutableListOf<String>()
    numbers3.filterTo(filterResults) { it.length > 3 }
    numbers3.filterIndexedTo(filterResults) { index, _ ->
        index == 0
    }
    println(filterResults)
    // [three, four, five, one]
    val numbers4 = listOf("one", "two", "three", "four", "five")
    val result = numbers4.mapTo(HashSet()) { it.length }
    println(result)

    val numbers5 = mutableListOf("one", "two", "three", "four", "five")
    val sortedNumbers = numbers5.sorted()
    println(numbers5 == sortedNumbers)
    numbers5.sort()
    println(numbers5 == sortedNumbers)
    //false
    //true
    val colors = listOf("red", "brown", "gray")
    val animals = listOf("fox", "bear", "wolf")
    println(colors zip animals)
    val twoAnimals = listOf("fox", "bear")
    println(colors zip twoAnimals)
    // [(red, fox), (brown, bear), (grey, wolf)]
    //[(red, fox), (brown, bear)]
    println(colors.zip(animals) { color, animal ->
        "The ${animal.replaceFirstChar { it.uppercase() }} is $color color"
    })
    val numbersPair = listOf("one" to 1, "two" to 2, "three" to 3, "four" to 4)
    println(numbersPair.unzip())
    val numbers6 = mutableListOf("one", "two", "three", "four", "five", "six")
    println(
        numbers6.associateBy(
        keySelector = { it.first().uppercaseChar() },
        valueTransform = { it.length }
    ))
    // {O=3, T=5, F=4, S=3}
    data class FullName(val firstName: String, val lastName: String)

    fun parseFullName(fullName: String): FullName {
        val nameParts = fullName.split(" ")
        if (nameParts.size == 2) {
            return FullName(nameParts[0], nameParts[1])
        } else throw Exception("Wrong name format")
    }

    val names = listOf("Alice Adams", "Brian Brown", "Clara Campbell")
    println(names.associate { name ->
        parseFullName(name).let { it.lastName to it.firstName }
    })
    // {Adams=Alice, Brown=Brian, Campbell=Clara}

    val numbersSet = listOf(setOf(1, 2, 3), setOf(4, 5, 6), setOf(1, 2))
    println(numbersSet.flatten().toSet().sorted())

    data class StringContainer(val values: List<String>)

    val containers = listOf(
        StringContainer(listOf("one", "two", "three")),
        StringContainer(listOf("four", "five", "six")),
        StringContainer(listOf("seven", "eight"))
    )
    println(containers.flatMap { it.values })
    // [one, two, three, four, five, six, seven, eight]
    val numbers7 = listOf("one", "two", "three", "four", "five")
    val listString = StringBuffer("The list of numbers: ")
    numbers7.joinTo(listString)
    println(listString)
    println(
        numbers7.joinToString(
            separator = " | ",
            prefix = "start: ",
            postfix = ": end"
        )
    )
    // start: one | two | three | four | five : end
    val numbers8 = (1..100).toList()
    println(
        numbers8.joinToString(
            limit = 10,
            truncated = "<...>"
        )
    )
    val numbers9 = listOf("one", "two", "three", "four", "five")
    val filteredNumber = numbers9.filterIndexed { index, string ->
        (index != 0) && (string.length < 5)
    }
    val filteredNumberNot = numbers9.filterNot { it.length <= 3 }
    println(filteredNumber)
    println(filteredNumberNot)
    // [two, four, five]
    //[three, four, five]
    val numbers10 = listOf(null, 1, "two", 3.0, "four")
    numbers10.filterIsInstance<String>().forEach {
        println(it.uppercase())
    }
    val numbers11 = listOf("one", "two", "three", "four")
    val (match, rest) = numbers11.partition { it.length > 3 }
    println(match)
    println(rest)
    // [three, four]
    //[one, two]
    println(numbers11.any { it.endsWith("e") })
    println(numbers11.none { it.endsWith("a") })
    println(numbers11.all { it.endsWith("e") })
    // true
    //true
    //false
    val numbers12 = listOf("one", "two", "three", "four")
    val minusList = numbers12 - listOf("three", "four")
    val plusList = numbers12 + "five"
    println(minusList)
    println(plusList)
    // [one, two]
    //[one, two, three, four, five]
    val numbers13 = listOf("one", "two", "three", "four", "five")
    println(numbers13.groupBy {
        it.first().uppercase()
    })
    println(
        numbers13.groupBy(
        keySelector = { it.first() },
        valueTransform = { it.uppercase() }
    ))
    // {O=[one], T=[two, three], F=[four, five]}
    //{o=[ONE], t=[TWO, THREE], f=[FOUR, FIVE]}
    val numbers14 = listOf("one", "two", "three", "four", "five", "six")
    println(numbers14.groupingBy {
        it.first()
    }.eachCount())
    // {o=1, t=2, f=2, s=1}
    val numbers15 = listOf("one", "two", "three", "four", "five", "six")
    println(numbers15.slice(1..3))
    println(numbers15.slice(0..5 step 2))
    println(numbers15.slice(setOf(3, 5, 0)))
    // [two, three, four]
    //[one, three, five]
    //[four, six, one]
    val numbers16 = listOf("one", "two", "three", "four", "five", "six")
    println(numbers16.take(3))
    println(numbers16.takeLast(3))
    println(numbers16.drop(1))
    println(numbers16.dropLast(5))
    // [one, two, three]
    //[four, five, six]
    //[two, three, four, five, six]
    //[one]
    val numbers17 = listOf("one", "two", "three", "four", "five", "six")
    println(numbers17.takeWhile { !it.startsWith("f") })
    println(numbers17.takeLastWhile { it != "three" })
    println(numbers17.dropWhile { it.length == 3 })
    println(numbers17.dropLastWhile { it.contains("i") })
    // [one, two, three]
    //[four, five, six]
    //[three, four, five, six]
    //[one, two, three, four]
    val numbers18 = (0..13).toList()
    println(numbers18.chunked(3))
    //[[0, 1, 2], [3, 4, 5], [6, 7, 8], [9, 10, 11], [12, 13]]
    val numbers19 = (0..13).toList()
    println(numbers19.chunked(3) { it.sum() })
    // [3, 12, 21, 30, 25]
    val numbers20 = listOf("one", "two", "three", "four", "five")
    println(numbers20.windowed(3))
    // [[one, two, three], [two, three, four], [three, four, five]]
    val numbers21 = (1..10).toList()
    println(numbers21.windowed(3, step = 2, partialWindows = true))
    println(numbers21.windowed(3) { it.sum() })
    // [[1, 2, 3], [3, 4, 5], [5, 6, 7], [7, 8, 9], [9, 10]]
    //[6, 9, 12, 15, 18, 21, 24, 27]
    val numbers22 = listOf("one", "two", "three", "four", "five", "six")
    println(numbers22.zipWithNext())
    println(numbers22.zipWithNext { s1, s2 ->
        s1.length > s2.length
    })
    // [(one, two), (two, three), (three, four), (four, five), (five, six)]
    //[false, false, true, false, true]
    val numbers23 = listOf("one", "two", "three", "four", "five", "six")
    println(numbers23.first { it.length > 3 })
    println(numbers23.last { it.startsWith("f") })
    println(numbers23.firstOrNull { it.length > 6 })
    // three
    //five
    //null
    val numbers24 = listOf(1, 2, 3, 4, 5)
    println(numbers24.find { it % 2 == 0 })
    println(numbers24.findLast { it % 2 == 0 })
    // 2
    // 4
    val list2 = listOf<Any>(0, "true", false)
    val longEnough = list2.firstNotNullOf { item ->
        item.toString().takeIf { it.length >= 4 }
    }
    println(longEnough)
    // true
    val numbers25 = listOf("one", "two", "three", "four", "five", "six")
    println(numbers25.contains("four"))
    println("zero" in numbers25)
    println(numbers25.containsAll(listOf("four", "two")))
    println(numbers25.containsAll(listOf("zero", "one")))
    // true
    //false
    //true
    //false
    val numbers26 = listOf("one", "two", "three", "four", "five", "six")
    println("Sorting ascending: ${numbers26.sorted()} ")
    println("Sorting descending: ${numbers26.sortedDescending()}")
    println("Sorting by length: ${numbers26.sortedWith(compareBy { it.length })}")
    // Sorting ascending: [five, four, one, six, three, two]
    //Sorting descending: [two, three, six, one, four, five]
    // Sorting by length: [one, two, six, four, five, three]
    println(numbers26.reversed())
    println(numbers26.asReversed())
    // [six, five, four, three, two, one]
    // [six, five, four, three, two, one]
    val numbers27 = listOf("one", "two", "three", "four", "five", "six")
    println(numbers27.shuffled())
    // [three, six, one, five, two, four]
    val numbers28 = listOf(1,2,3,4,5,6,73,38,82)
    println(numbers28.count())
    println(numbers28.maxOrNull())
    println(numbers28.minOrNull())
    println(numbers28.average())
    println(numbers28.sum())
    // 9
    //82
    //1
    //23.77777777777778
    //214
    val numbers29 = listOf(1,2,3,4,5,6,73,38,82)
    val min3Remainder = numbers29.minByOrNull{ it % 3 }
    val longestString = numbers27.maxWithOrNull(compareBy {
        it.length
    })
    println(min3Remainder)
    println(longestString)
    // 3
    //three
    val numbers30 = listOf(1,2,3,4,5,6,73,38,82)
    println(numbers30.sumOf { it * 2 })
    println(numbers30.sumOf { it.toDouble() / 2 })
    // 428
    //107.0
    val numbers31 = listOf(1,2,3,4,5,6,73,38,82)
    val simpleSum = numbers31.reduce { sum,element ->
        sum + element
    }
    val sumDoubled = numbers31.fold(0) { sum, element ->
        sum + element * 2
    }
    val sumDoubledRight = numbers31.foldRight(0) { element, sum ->
        sum + element * 2
    }
    println(simpleSum)
    println(sumDoubled)
    println(sumDoubledRight)
    // 214
    //428
    // 428
    val numbers32 = listOf(1,2,3,4,5,6,73,38,82)
    val sumEven = numbers32.foldIndexed(0) { idx, sum,element ->
        if(idx % 2 == 0) sum + element else sum
    }
    val sumEvenRight = numbers32.foldRightIndexed(0){ idx, element, sum ->
        if(idx % 2 == 0 ) sum + element else sum
    }
    println(sumEven)
    println(sumEvenRight)
    // 164
    //164
    val numbers33 = mutableListOf("one", "two", "three", "four", "five", "six")
    numbers33 -= "three"
    println(numbers33)
    numbers33 -= listOf("four","five")
    println(numbers33)
    // [one, two, four, five, six]
    //[one, two, six]
    val numbers34 = listOf(1,2,3,4)
    println(numbers34[0])
    println(numbers34.getOrNull(5))
    println(numbers34.getOrElse(5) { it })
    // 1
    //null
    //5
    val numbers35 = (0..13).toList()
    println(numbers35.subList(3,6))
    // [3, 4, 5]
    val numbers36 = listOf(1,2,3,4,2,5)
    println(numbers36.indexOf(2))
    println(numbers36.lastIndexOf(2))
    println(numbers36.indexOfFirst { it > 3 })
    println(numbers36.indexOfLast { it % 2 == 1 })
    // 1
    //4
    //3
    //5
    val numbers37 = mutableListOf("one", "two", "three", "four", "five", "six")
    numbers37.sort()
    println(numbers37)
    println(numbers37.binarySearch("three"))
    println(numbers37.binarySearch("z"))
    // [five, four, one, six, three, two]
    //4
    //-7
    data class Product(val name:String,val price: Double)
    val productList = listOf(
        Product("WebStorm", 49.0),
        Product("AppCode", 99.0),
        Product("DotTrace", 129.0),
        Product("ReSharper", 149.0)
    )
    println(
        productList.binarySearch(
            Product("AppCode",99.0),
            compareBy<Product> { it.price}.thenBy { it.name }
        )
    )
    // 1
    val colors2 = listOf("Blue", "green", "ORANGE", "Red", "yellow")
    println(colors2.binarySearch("RED", String.CASE_INSENSITIVE_ORDER))
    // 3
    fun priceComparison(product: Product, price: Double): Int {
        return sign(product.price - price).toInt()
    }
     println(productList.binarySearch { priceComparison(it,99.0) })
    // 1
    val numbers38 = mutableListOf("one","five","six")
    numbers38.add(1,"two")
    numbers38.addAll(2,listOf("three","four"))
    numbers38[0] = "two"
    println(numbers38)
    // [two, two, three, four, five, six]
    val numbers39 = mutableListOf("one","five","six")
    numbers39.fill("3")
    println(numbers39)
    // [3, 3, 3]
    val numbers40 = mutableListOf(1,2,3,4,5,6,7)
    numbers40.removeAt(1)
    println(numbers40)
    // [1, 3, 4, 5, 6, 7]
    val numbers41 = mutableListOf("one", "two", "three", "four", "five", "six")
    numbers41.sort()
    println(numbers41)
    numbers41.sortDescending()
    println(numbers41)
    numbers41.sortBy { it.length }
    println(numbers41)
    numbers41.sortByDescending { it.length }
    println(numbers41)
    numbers41.sortWith (compareBy<String> { it.length  }.thenBy { it })
    println(numbers41)
    numbers41.shuffle()
    println(numbers41)
    numbers41.reverse()
    println(numbers41)
    // [five, four, one, six, three, two]
    //[two, three, six, one, four, five]
    //[two, six, one, four, five, three]
    //[three, four, five, two, six, one]
    //[one, six, two, five, four, three]
    //[three, two, one, five, four, six]
    //[six, four, five, one, two, three]
    val numberList = mutableListOf<Double>()
    numberList.also {println(it)}
        .apply {
            add(2.71)
            add(3.14)
            add(1.0)
        }
        .also { println("Сортировка списка") }
        .sort()
    println(numberList)
    // []
    //Сортировка списка
    //[1.0, 2.71, 3.14]
    val numbers42 = mutableListOf("one","two","three","four","five")
    numbers42.map { it.length }.filter { it > 3 }.let(::println)
    // [5, 4, 4]
    val numbers43 = listOf("one","two","three","four","five")
    val modifiedFirstItem = numbers43.first().let { firstItem ->
        if (firstItem.length >= 5) firstItem else "!$firstItem!"
    }.uppercase(Locale.ROOT)
    println(modifiedFirstItem)
    // !ONE!
    val numbers44 = mutableListOf("one","two","three","four","five")
    val firstAndLast = with(numbers44) {
        "first: ${first()}".plus(" last: ${last()}")
    }
    println(firstAndLast)
    // first: one last: five

    class MultiportService(var url:String, var port: Int) {
        fun prepareRequest() = "Default Request"
        fun query(request: String) =  "Result of request: $request"
    }

    val service = MultiportService("https://ru.ruwiki.ru/wiki/Kotlin",80)
    val resultService = service.run {
        port = 8080
        query(prepareRequest() + " port: $port")
    }
    val letResult = service.let {
        it.port = 8080
        it.query(it.prepareRequest() + " port: ${it.port}")
    }
    println(resultService)
    println(letResult)
    // Result of request: Default Request port: 8080
    //Result of request: Default Request port: 8080
    val numbers45 = Random.nextInt(100)
    val evenOrNull = numbers45.takeIf { it % 2 == 0 }
    val oddOrNull = numbers45.takeUnless { it % 2 == 0 }
    println("Even $evenOrNull, Odd $oddOrNull")
    // Even 68, Odd null
    fun displaySubstringPosition(
        input: String,
        sub: String
    ) {
        input.indexOf(sub).takeIf { it >= 0 }?.let {
            println("Substring is $sub is place in $input")
            println("Index is $it")
        }
    }
    displaySubstringPosition("010000011", "11")
    displaySubstringPosition("010000011", "12")
    // Substring is 11 is place in 010000011
    //Index is 7
    // second is null

    data class City(val name: String, val population: Int)
    val cities = listOf(
        City("Париж", 2_148_327),
        City("Москва", 12_678_079),
        City("Берлин", 3_644_826),
        City("Мадрид", 3_266_126)
    )
    cities.forEach { println(it) }
    cities.forEachIndexed { index, city ->
        println("Index is $index, city is $city")
    }
    // City(name=Париж, population=2148327)
    //City(name=Москва, population=12678079)
    //City(name=Берлин, population=3644826)
    //City(name=Мадрид, population=3266126)
    //Index is 0, city is City(name=Париж, population=2148327)
    //Index is 1, city is City(name=Москва, population=12678079)
    //Index is 2, city is City(name=Берлин, population=3644826)
    //Index is 3, city is City(name=Мадрид, population=3266126)
    val cityName = cities.map { city -> city.name }
    println(cityName)
    // [Париж, Москва, Берлин, Мадрид]
    println(cities.filter { it.population > 3_000_000 })
    // [City(name=Москва, population=12678079), City(name=Берлин, population=3644826), City(name=Мадрид, population=3266126)]
    println(cities.firstOrNull{ it.name.startsWith("Б")})
    // City(name=Берлин, population=3644826)
    val sortedCities = cities.sortedByDescending { it.name }
    println(sortedCities)
    // [City(name=Париж, population=2148327), City(name=Москва, population=12678079), City(name=Мадрид, population=3266126), City(name=Берлин, population=3644826)]
    val maxPopulatedCity = cities.maxByOrNull { it.population }
    println(maxPopulatedCity)
    // City(name=Москва, population=12678079)
    val totalPopulation = cities.sumOf { it.population }
    val totalAveragePopulation = cities.map { it.population }.average()
    println(totalPopulation)
    println(totalAveragePopulation)
    // 21737358
    //5434339.5
    val citiesByName = cities.associateBy { it.name }
    println(citiesByName)
    val nameToPopulation = cities.associate { it.population to it.name }
    println(nameToPopulation)
    // {Париж=City(name=Париж, population=2148327), Москва=City(name=Москва, population=12678079), Берлин=City(name=Берлин, population=3644826), Мадрид=City(name=Мадрид, population=3266126)}
    //{2148327=Париж, 12678079=Москва, 3644826=Берлин, 3266126=Мадрид}
    val letterList = listOf(
        listOf("a","b","c"),
        listOf("d"),
        listOf("e","f")
    )
    println(letterList.flatten())
    // [a, b, c, d, e, f]
}