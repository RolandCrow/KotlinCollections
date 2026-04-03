package com.example.kotlincollections.sorting_algorithms

// Алгоритм быстрого выбора используется для поиска элемента в массиве, который будет находиться в k-й позиции, если
//массив был бы отсортирован. Быстрый выбор очень похож на быструю сортировку вместо сортировки всего
//массива, на каждом шаге алгоритма мы концентрируемся на той части, где находится k-й элемент, и
//игнорируем другую половину массива.

fun main() {

    fun swap(ints: IntArray,first: Int,second: Int) {
        val temp = ints[first]
        ints[first] = ints[second]
        ints[second] = temp
    }

    fun quickSelectUtil(ints: IntArray, start: Int, stop: Int,k: Int) {
        if(stop <= start) return
        val pivot = ints[start]
        var lower = start
        var upper = stop

        while (lower < upper) {
            while (ints[lower] <= pivot && lower < upper) {
                lower++
            }
            while (ints[upper] > pivot && lower <= upper) {
                upper--
            }
            if(lower < upper) {
                swap(ints,upper,lower)
            }
        }
        swap(ints,upper,start)
        if(k < upper) quickSelectUtil(ints,start, upper - 1,k)
        if(k > upper) quickSelectUtil(ints,upper+1,stop,k)
    }

    fun quickSelect(ints: IntArray, k: Int): Int {
        quickSelectUtil(ints,0, ints.size - 1, k - 1)
        return ints[k - 1]
    }
    val arrayOf = intArrayOf(3,4,2,1,6,5,7,8)
    println(quickSelect(arrayOf,5))
}