package com.example.kotlincollections.tree

import kotlin.math.ceil
import kotlin.math.ln
import kotlin.math.pow

// Дерево сегментов - это двоичное дерево, которое используется для выполнения нескольких запросов к диапазону и обновления диапазона в
//массиве.
// Дерево сегментов создается с использованием массива. Количество узлов, необходимое для создания
// дерева сегментов, равно (2*n – 1), если n имеет степень 2. В противном случае это будет 2* (степень 2 больше, чем n) – 1/.

class SegmentTree(input: IntArray) {
    var segmentArray: IntArray
    var n = input.size

    fun max(first: Int,second: Int): Int {
        return if(first > second)  {
            first
        } else {
            second
        }
    }

    fun constructSegmentTree(input: IntArray, start: Int,end: Int, index: Int): Int {
        if(start == end) {
            segmentArray[index] = input[start]
            return input[start]
        }
        val middle = (start + end) / 2
        segmentArray[index] = max(constructSegmentTree(input,start,middle,index * 2 +1 ),
            constructSegmentTree(input,middle + 1,end, index * 2 + 2))
        return segmentArray[index]
    }

    init {
        val x = ceil(ln(n.toDouble()) / ln(2.0)).toInt()
        val maxSize = 2 * 2.0.pow(x.toDouble()).toInt() - 1
        segmentArray = IntArray(maxSize)
        constructSegmentTree(input, 0, n-1,0)
    }

    fun getMaxUtil(segStart: Int, segEnd: Int,queryStart: Int, queryEnd: Int, index: Int): Int {
        if(queryStart <= segStart && segEnd <= queryEnd) {
            return segmentArray[index]
        } else if(segEnd < queryStart || queryEnd < queryStart){
            return Int.MIN_VALUE
        }
        val middle = (segStart + segEnd) / 2
        return max(getMaxUtil(segStart,middle,queryStart,queryEnd, 2 *index +2),
            getMaxUtil(middle + 1, segEnd, queryStart,queryEnd, 2 * index + 2 ))
    }

    fun getMax(start: Int, end: Int): Int {
        if(start !in 0..end || end > n- 1 ) {
            println("Invalid Input")
            return Int.MIN_VALUE
        }
        return getMaxUtil(0,n-1,start,end,0)
    }

    fun updateUtil(segStart: Int, segEnd: Int,ind: Int, value: Int,index: Int): Int {
        if(ind !in segStart..segEnd) {
            return segmentArray[index]
        }
        if(segStart == segEnd) {
            return if(segStart.equals(ind)) {
                segmentArray[index] = value
                value
            } else {
                segmentArray[index]
            }
        }
        val middle = (segStart+segEnd) / 2
        segmentArray[index] = max(updateUtil(segStart,middle,ind,value, 2* index + 1),
            updateUtil(middle+1,segEnd,ind,value,2*index + 2))
        return segmentArray[index]
    }

    fun update(ind: Int,value: Int) {
        if(ind !in 0..< n) {
            println("Invalid Input")
            return
        }
        updateUtil(0,n-1,ind,value,0)
    }

}


fun main() {
    val array = intArrayOf(1,8,2,7,3,6,4,5)
    val tree = SegmentTree(array)
    println("Max value in the range 1-5: ${tree.getMax(1,5)}") // 8
    println("Max value in the range 2-7 ${tree.getMax(2,7)}") // 7
    println("Max value of all element ${tree.getMax(0, array.size-1)}") // 8
    tree.update(2,9)
    println("Max value in the range 1-5: ${tree.getMax(1,5)}") // 9
    println("Max value of all element ${tree.getMax(0, array.size-1)}") // 9

}