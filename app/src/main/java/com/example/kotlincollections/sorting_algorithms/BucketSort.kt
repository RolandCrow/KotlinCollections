package com.example.kotlincollections.sorting_algorithms

import kotlin.math.ceil

// Групповая сортировка в основном полезна, когда входные данные равномерно распределены по диапазону. При групповой сортировке элементы входного
//массива делятся на несколько групп, называемых сегментами. Каждый сегмент заполняется определенным
//диапазоном элементов. Элементы внутри каждого сегмента сортируются отдельно с использованием любого другого
//алгоритма сортировки. Наконец, элементы групп объединяются, чтобы получить окончательный отсортированный массив

fun main() {

    fun bucketSortUtil(ints: IntArray,maxValue: Int, numBucket: Int) {
        val length = ints.size
        if(length == 0) return

        val bucket: ArrayList<ArrayList<Int>> = ArrayList(numBucket)

        for(i in 0 until numBucket) {
            bucket.add(ArrayList())
        }
        val div = ceil(maxValue.toDouble() / numBucket).toInt()
        for(i in 0 until length) {
            if(ints[i] !in 0..maxValue) {
                println("Value out of range")
                return
            }
            var bucketIndex = ints[i] / div
            if(bucketIndex >= numBucket) {
                bucketIndex = numBucket- 1
            }
            bucket[bucketIndex].add(ints[i])
        }
        for(i in 0 until numBucket) {
            bucket[i].sort()
        }
        var index = 0
        for(i in 0 until numBucket) {
            val temp: ArrayList<Int> = bucket[i]
            val count = temp.size
            for(j in 0 until count) {
                ints[index++] = temp[j]
            }
        }
    }

    fun bucketSort(ints: IntArray, maxValue: Int) {
        val numBucket = 5
        bucketSortUtil(ints,maxValue,numBucket)
    }

    val intArray = intArrayOf(1,34,7,99,5,23,45,88,77,19,91,100)
    val maxValue = 100
    bucketSort(intArray,maxValue)
    for(i in intArray.indices) {
        println(intArray[i].toString())
    }

}