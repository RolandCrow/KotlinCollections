package com.example.kotlincollections.sorting_algorithms

// Сортировка с помощью подсчета - это самый простой и эффективный вид сортировки. Для сортировки с помощью подсчета требуется строго
//определенный диапазон данных. Например, мы хотим отсортировать количество людей в каждой возрастной группе.
//Мы знаем, что возраст людей может варьироваться от 0 до 130 лет. Мы можем напрямую хранить значения в массиве
//размером 130. Если мы знаем диапазон входных данных, то сортировку можно выполнить, используя метод подсчета в O(n+k).
//Где n - количество элементов, а k - возможный диапазон, в приведенном выше примере это 130.

fun main() {

    fun countSort(ints: IntArray, lowerRange: Int,upperRange: Int) {
        val size = ints.size
        val range = upperRange - lowerRange
        val count = IntArray(range)
        var i = 0
        while (i < size) {
            count[ints[i] - lowerRange] ++
            i++
        }
        i = 0
        var j = 0
        while (i < range) {
            while (count[i] > 0) {
                ints[j++] = i + lowerRange
                count[i]--
            }
            i++
        }
    }

    val arrayOf = intArrayOf(23,24,22,21,26,25,27,28,21,21)
    countSort(arrayOf,20,30)
    for(i in arrayOf.indices) {
        println(arrayOf[i].toString())
    }
}