package com.example.kotlincollections.sorting_algorithms

// Сортировка вставкой является более полезным алгоритмом. Как и пузырьковая сортировка и сортировка по выбору
// сортировка вставкой имеет среднюю временную сложность, равную O (n2), но производительность
//сортировки вставкой может варьироваться. Чем больше данных уже отсортировано, тем меньше работы требуется
//выполнить. Сортировка вставкой имеет наилучшую временную сложность O(n), если данные уже отсортированы.
// Сортировка с помощью вставки работает аналогично тому, как мы упорядочиваем колоду карт. Мы сохраняем отсортированный подмассив. Каждое
//значение помещается в отсортированный подмассив в соответствующем месте, чтобы подмассив оставался отсортированным.

fun main() {
    fun greater(value1: Int, value2: Int): Boolean {
        return value1 > value2
    }

    fun <T: Comparable<T>> ArrayList<T>.insertionSort(showPasses: Boolean = false) {
        if(this.size < 2) return
        for(current in 1 until this.size - 1) {
            for(shifting in (1..current).reversed()) {
                if(this[shifting] < this[shifting - 1]) {
                    this.swapAt(shifting,shifting -1)
                } else {
                    break
                }
            }
            if(showPasses) println(this)
        }
    }

    fun insertionSort(int: IntArray) {
        val size = int.size
        for(i in 1 until size) {
            var temp = int[i]
            var j = i
            while (j > 0 && greater(int[j - 1],temp)) {
                int[j] = int[j-1]
                j--
            }
            int[j] = temp
        }
    }

    val list = arrayListOf(9,4,10,3)
    println("Original $list")
    list.insertionSort(true)
    println("Bubble sorted: $list")
    val array2 = intArrayOf(9,1,8,2,7,3,6,4,5)
    insertionSort(array2)
    for(i in array2) {
        println("$i ")
    }
}