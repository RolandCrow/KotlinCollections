package com.example.kotlincollections.sorting_algorithms

//Одной из простейших сортировок является пузырьковая сортировка. При пузырьковой сортировке последовательно сравниваются
//соседние значения и, при необходимости, меняются местами для выполнения сортировки. Таким образом, значения большего размера в
//наборе будут отображаться в виде пузырьков до конца коллекции.

fun <T> ArrayList<T>.swapAt(first: Int,second: Int) {
    val aux = this[first]
    this[first] = this[second]
    this[second] = aux
}

fun main() {

    fun less(value1: Int,value2: Int): Boolean {
        return value1 < value2
    }

    fun greater(value1: Int, value2: Int): Boolean {
        return value1 > value2
    }

    fun <T: Comparable<T>> ArrayList<T>.bubbleSort(showPasses: Boolean = false) {
        if(this.size <  2) return
        for(end in (1 until this.size).reversed()) {
            var swapped = false
            for(current in 0 until end) {
                if(this[current] > this[current + 1]) {
                    this.swapAt(current,current + 1)
                    swapped = true
                }
            }
            if(showPasses) println(this)
            if(!swapped) return
        }
    }

    fun bubble(arr: IntArray) {
        val size = arr.size
        var i = 0
        while (i < size - 1) {
            var j = 0
            while (j < size - i - 1) {
                if(greater(arr[j],arr[j+1])) {
                    var temp = arr[j]
                    arr[j] = arr[j+ 1]
                    arr[j+1] = temp
                }
                j++
            }
            i++
        }
    }

    fun bubbleSort2(intArray: IntArray){
        val size = intArray.size
        var swapped = 1
        var i = 0
        while (i < size - 1 && swapped == 1) {
            swapped = 0
            var j = 0
            while (j < size - i - 1) {
                if(greater(intArray[j],intArray[j+1])) {
                    var temp = intArray[j]
                    intArray[j] = intArray[j+1]
                    intArray[j+1]= temp
                    swapped = 1
                }
                j++
            }
            i++
        }
    }

    val list = arrayListOf(9,4,10,3)
    list.bubbleSort(true)
    println("Bubble sorted: $list")
    val array = intArrayOf(9,1,8,2,7,3,6,4,5)
    bubble(array)
    for(i in array) {
        println(array[i].toString() + " ")
    }
    val array2 = intArrayOf(9,1,8,2,7,3,6,4,5)
    bubbleSort2(array2)
    for(i in array2) {
        println("$i ")
    }

}