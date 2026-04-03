package com.example.kotlincollections.tree

import kotlin.math.sin

// Код реализует дерево Фенвика (Fenwick Tree / Binary Indexed Tree, BIT) — структуру данных для эффективного выполнения двух операций:
//обновление элемента;
//подсчёт префиксных сумм (сумм элементов от начала массива до заданного индекса).
//Дерево Фенвика позволяет выполнять обе операции за O(logn), что быстрее полного пересчёта массива (O(n)).

class BinaryTree internal constructor(array: IntArray) {
    var size = array.size
    var binaryTree = IntArray(size+1)

    private fun update(index: Int,value: Int) {
        var tempIndex = index
        tempIndex += 1
        while (tempIndex <= size) {
            binaryTree[tempIndex] += value
            tempIndex += tempIndex and -tempIndex
        }
    }

    init {
        for(i in 0 until size) {
            update(i,array[i])
        }
    }

    operator fun set(array: IntArray, index: Int, value: Int) {
        val diff = value - array[index]
        array[index] = value
        update(index,diff)
    }

    fun rangeSum(start: Int, end: Int): Int {
        if(start !in 0..end || end > size - 1) {
            println("Invalid Input")
            return  - 1
        }
        return prefixSum(end) - prefixSum(start-1)
    }

    fun prefixSum(index: Int):Int {
        var tempIndex = index
        var sum = 0
        tempIndex += 1
        while (tempIndex > 0) {
            sum += binaryTree[tempIndex]
            tempIndex -= tempIndex and -tempIndex
        }
        return sum
    }
}


fun main() {
    val array = intArrayOf(1,2,3,4,5,6,7,8,9,10)
    val tree = BinaryTree(array)
    println("Sum of the element in range 0..5 ${tree.prefixSum(5)}") // 21 индекс считается с 0
    println("Sum of the element in range 2..7 ${tree.rangeSum(2,5)}") // 18
    tree[array,3] = 10
    println("Sun of the element in range 0..5 ${tree.prefixSum(5)}") // 27
}