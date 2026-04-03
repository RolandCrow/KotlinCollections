package com.example.kotlincollections.sorting_algorithms


// Сортировка слиянием - один из наиболее эффективных алгоритмов сортировки. При временной сложности
//O(n log n) это один из самых быстрых алгоритмов сортировки общего назначения. Идея
//сортировки объединением заключается в разделении и властвовании — разбить большую проблему на несколько
//более мелких, более простых в решении задач, а затем объединить эти решения в конечный
//результат. Мантра сортировки объединением заключается в том, чтобы сначала разделить, а затем объединить.
// Сортировка слиянием использует метод "Разделяй и властвуй" для сортировки входного массива. Сортировка слиянием рекурсивно делит
//входные данные на две половины. Затем две половины сортируются отдельно и, наконец, объединяются в
//конечный отсортированный результат. Рекурсивный шаг продолжает разделять входные данные на более мелкие фрагменты до тех пор, пока длина
//каждого фрагмента не станет равной единице.

fun main() {
    fun <T: Comparable<T>> merge(left: List<T>, right: List<T>): List<T> {
        var leftIndex = 0
        var rightIndex = 0
        val result = mutableListOf<T>()

        while (leftIndex < left.size && rightIndex < right.size) {
            val leftElement = left[leftIndex]
            val rightElement = right[rightIndex]

            if(leftElement < rightElement) {
                result.add(leftElement)
                leftIndex += 1
            } else if(leftElement > rightElement) {
                result.add(rightElement)
                rightIndex += 1
            } else {
                result.add(leftElement)
                leftIndex += 1
                result.add(rightElement)
                rightIndex += 1
            }
        }
        if(leftIndex < left.size) {
            result.addAll(left.subList(leftIndex,left.size))
        }
        if(rightIndex < right.size) {
            result.addAll(right.subList(rightIndex,right.size))
        }
        return result
    }

    // • В процессе рекурсии вы разбиваете один список на два списка меньшего размера. Это означает, что для списка размером
    //2 потребуется один уровень рекурсии, для списка размером 4 потребуется два уровня, для списка размером 8
    //потребуется три уровня и так далее. Если бы у вас был список из 1024 элементов, потребовалось бы
    //10 уровней рекурсивного разбиения на две части, чтобы получить список из 1024 отдельных элементов.

    fun <T: Comparable<T>> List<T>.mergeSort(): List<T> {
        if(this.size < 2) return this
        val middle = this.size / 2
        val left = this.subList(0, middle).mergeSort()
        val right = this.subList(middle, this.size).mergeSort()
        return merge(left,right)
    }

    val list = listOf(7,2,6,3,9)
    println("Original: $list")
    val result = list.mergeSort()
    println("Merge sorted: $result")

    fun merge(ints: IntArray, tempInts: IntArray,lowerIndex: Int,middleIndex: Int, upperIndex: Int) {
        var lowerStart = lowerIndex
        var upperStart = middleIndex + 1
        var count = lowerIndex
        while (lowerStart <= middleIndex && upperStart <= upperIndex) {
            if(ints[lowerStart] < ints[upperStart]) {
                tempInts[count++] = ints[lowerStart++]
            } else {
                tempInts[count++] = ints[upperStart++]
            }
        }
        while (lowerStart <= middleIndex) {
            tempInts[count++] = ints[lowerStart++]
        }
        while (upperStart <= upperIndex) {
            tempInts[count++] = ints[upperStart++]
        }
        for(i in lowerIndex..upperIndex) {
            ints[i] = tempInts[i]
        }
    }

    fun mergeSortUtil(ints: IntArray, tempInts: IntArray, lowerIndex: Int,upperIndex: Int) {
        if(lowerIndex >= upperIndex) {
            return
        }
        val middleIndex = (lowerIndex + upperIndex) / 2
        mergeSortUtil(ints,tempInts,lowerIndex,middleIndex)
        mergeSortUtil(ints,tempInts,middleIndex + 1,upperIndex)
        merge(ints,tempInts,lowerIndex,middleIndex, upperIndex)
    }

    fun mergeSort(ints: IntArray) {
        val size = ints.size
        val tempInts = IntArray(size)
        mergeSortUtil(ints,tempInts,0,size-1)
    }

    val arrayInt = intArrayOf(3,4,2,1,6,5,7,8)
    mergeSort(arrayInt)
    for(i in arrayInt.indices) {
        println(arrayInt[i].toString())
    }
}