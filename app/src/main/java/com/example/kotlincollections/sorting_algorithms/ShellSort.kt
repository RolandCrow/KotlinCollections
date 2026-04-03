package com.example.kotlincollections.sorting_algorithms

// Сортировка по оболочке является улучшением сортировки по вставке
// Сортировка по оболочке уменьшает количество сдвигов, разделяя массив на подмассивы интервалов/пробелов. Затем
//выполняется сортировка по вставке в подмассив. Процесс повторяется, уменьшая размер пробела наполовину, пока
//размер пробела не станет равным нулю. При выполнении этого изменения количество сравнений увеличивается, но количество
//переходов уменьшается.

fun main() {
    fun greater(value1: Int, value2: Int): Boolean {
        return value1 > value2
    }

    fun shellSort(ints: IntArray) {
        val n = ints.size
        var gap = n / 2

        while (gap > 0) {
            var i = gap
            while (i < n) {
                val current = ints[i]
                var j = i
                while (j >= gap && greater(ints[j - gap], current)) {
                    ints[j] = ints[j - gap]
                    j -= gap
                }
                ints[j] = current
                i += 1
            }
            gap /= 2
        }
    }

    val intArray = intArrayOf(36,32,11,6,19,31,17,3)
    shellSort(intArray)
    for(i in intArray.indices) {
        println(intArray[i].toString())
    }
}