package com.example.kotlincollections.sorting_algorithms

// Выборочная сортировка соответствует основной идее пузырьковой сортировки, но улучшает этот
//алгоритм за счет уменьшения количества операций swapAt. Выборочная сортировка выполняется только в
//конце каждого прохода.
// Алгоритм сортировки по выборке обходит несортированный массив и помещает наибольшее значение в конец. Этот
//процесс повторяется n-1 раз. Этот алгоритм также имеет квадратичную временную сложность, но он работает лучше
//, чем пузырьковая сортировка и сортировка вставками, поскольку при таком подходе требуется меньше операций обмена. Отсортированный массив
//создается в обратном порядке при сортировке по выборке.

fun main() {

    fun <T: Comparable<T>> ArrayList<T>.selectionSort(showPasses: Boolean = false) {
        if(this.size < 2)  {
            return
        } else {
            for (current in 0 until (this.size - 1)) {
                var lowest = current
                for (other in (current + 1) until this.size) {
                    if (this[lowest] > this[other]) {
                        lowest = other
                    }
                }
                if (lowest != current) {
                    this.swapAt(lowest, current)
                }
                if (showPasses) println(this)
            }
        }
    }

    fun selectionSort(int: IntArray) {
        val size = int.size
        for(i in 0 until size - 1) {
         var max = 0
         for(j in 1 until (size -1)) {
             if(int[j] > int[max]){
                 max = j
             }
         }
         var temp = int[size-1-i]
         int[size -1 -i] = int[max]
         int[max] = temp
        }
    }

    fun selectionSortInForwardDirection(int: IntArray) {
        val size = int.size
        for(i in 1 until size-1) {
            var min = i
            for(j in i + 1 until size) {
                if(int[j] < int[min]) {
                    min = j
                }
            }
            var temp = int[i]
            int[i] = int[min]
            int[min] = temp
        }
    }

    val list = arrayListOf(9,4,10,3)
    val array = intArrayOf(9,1,8,2,7,3,6,4,5)
    val array2 = intArrayOf(9,1,8,2,7,3,6,4,5)
    println("Original $list")
    list.selectionSort(true)
    println("Bubble sorted: $list")
    selectionSort(array)
    selectionSortInForwardDirection(array)
    for(i in array) {
        println(i.toString())
    }
    for(i in array2) {
        println(i.toString())
    }

}