package com.example.kotlincollections.sorting_algorithms

// Поразрядная сортировка - это несопоставимый алгоритм сортировки целых чисел за линейное время. Существует
//множество реализаций radix sort, которые ориентированы на решение различных задач. Чтобы
//упростить задачу, вы сосредоточитесь на сортировке базовых 10 целых чисел, исследуя
//вариант сортировки по наименьшей значащей цифре (LSD) по основанию.
// Сортировка по основанию - это алгоритм сортировки, не основанный на сравнении. Нижняя
//граница для алгоритма сортировки на основе сравнения (сортировка слиянием, быстрая сортировка и т.д.) равна O(n.log(n)). Если
//диапазон значений, которые необходимо отсортировать, довольно мал, то можно использовать счетную сортировку.

fun main() {
    fun MutableList<Int>.radixSort() {
        val base = 10
        var done = false
        var digits = 1
        while (!done) {
            done = true
            val buckets =  arrayListOf<MutableList<Int>>().apply {
                for(i in 0..9) {
                    this.add(arrayListOf())
                }
            }
            this.forEach { number ->
                val remainingPart = number / digits
                val digit = remainingPart % base
                buckets[digit].add(number)
                if (remainingPart > 0) {
                    done = false
                }
            }
            digits *= base
            this.clear()
            this.addAll(buckets.flatten())
        }
    }

    val list = arrayListOf(88,410,1772,20)
    println("Original: $list")
    list.radixSort()
    println("Radix sorted: $list")

    fun countSort(ints: IntArray, n: Int, dividend:Int,) {
        val temp = ints.clone()
        val count = IntArray(10)
        for(i in 0 until n) count[temp[i] / dividend % 10]++
        for(i in 1..9) count[i] += count[i - 1]
        for(i in n - 1 downTo 0) {
            val index = temp[i] /dividend % 10
            ints[count[index] - 1] = temp[i]
            count[index]--
        }
    }

    fun getMax(ints: IntArray, n: Int): Int {
        var max = ints[0]
        for(i in 1 until n) if(max < ints[i]) max = ints[i]
        return max
    }

    fun radixSort(ints: IntArray) {
        val n = ints.size
        val m = getMax(ints,n)
        var div = 1
        while (m / div > 0) {
            countSort(ints,n,div)
            div *= 10
        }
    }

    val arrayOf = intArrayOf(100,49,65,91,709,29,4,55)
    radixSort(arrayOf)
    for(i in arrayOf.indices) {
        println(arrayOf[i].toString())
    }
}