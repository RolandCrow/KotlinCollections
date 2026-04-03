package com.example.kotlincollections.sorting_algorithms

//  Быстрая сортировка - это еще один алгоритм сортировки, основанный на сравнении. Как и сортировка слиянием, он
//использует ту же стратегию "разделяй и властвуй". Одной из важных функций быстрой сортировки является
//выбор точки пересечения
// 1. Быстрая сортировка - это рекурсивный алгоритм. На каждом шаге мы выбираем точку опоры (скажем, первый элемент
//массива).
//2. Разделите массив на две части, при этом все элементы, меньшие по размеру, чем опорная точка, перемещаются в левую
//часть, а все элементы, превышающие опорную точку, перемещаются в правую часть массива.

fun <T> MutableList<T>.swapAt(first: Int,second: Int) {
    val aux = this[first]
    this[first] = this[second]
    this[second] = aux
}

fun main() {
    fun <T: Comparable<T>> List<T>.quickSortNaive(): List<T> {
        if(size < 2) return this
        val pivot = this[this.size / 2]
        val less = this.filter { it < pivot }
        val equal = this.filter { it == pivot }
        val greater = this.filter { it > pivot }
        return less.quickSortNaive() + equal + greater.quickSortNaive()
    }

    fun <T: Comparable<T>> MutableList<T>.partitionLomuto(
        low: Int, high:Int
    ): Int {
        val pivot = this[high]
        var i  = low
        for(j in low until high) {
            if(this[j] <= pivot) {
                this.swapAt(i,j)
                i += 1
            }
        }
        this.swapAt(i,high)
        return i
    }

    fun <T: Comparable<T>> MutableList<T>.quickSortLomuto(
        low: Int, high: Int
    ) {
        if(low < high) {
            val pivot = this.partitionLomuto(low,high)
            this.quickSortLomuto(low,pivot - 1)
            this.quickSortLomuto(pivot + 1, high)
        }
    }
    val list = arrayListOf(12,0,3,9,2,21,18,27,1,5,8,-1,8)
    println("Original: $list")
    list.quickSortLomuto(0,list.size - 1)
    println("Sorted: $list")

    fun <T: Comparable<T>> MutableList<T>.partitionHoare(
        low: Int, high: Int
    ) : Int {
        val pivot = this[low]
        var i = low - 1
        var j = high + 1
        while (true) {
            do {
                j -= 1
            } while (this[j] > pivot)
            do {
                i += 1
            } while (this[i] < pivot)
            if(i < j) {
                this.swapAt(i,j)
            } else {
                return j
            }
        }
    }

    fun <T: Comparable<T>> MutableList<T>.quickSortHoare(
        low: Int, high: Int
    ) {
        if(low < high){
            val p = this.partitionHoare(low,high)
            this.quickSortHoare(low,p)
            this.quickSortHoare(p + 1, high)
        }
    }
    val list2 = arrayListOf(12,0,3,9,2,21,18,27,1,5,8,-1,8)
    println("Original: $list2")
    list2.quickSortHoare(0,list2.size - 1)
    println("Sorted: $list2")

    fun <T: Comparable<T>> MutableList<T>.medianOfThree(
        low: Int, high: Int
    ): Int {
        val center = (low + high) / 2
        if(this[low] > this[center]) {
            this.swapAt(low,center)
        }
        if(this[low] > this[high]) {
            this.swapAt(low,high)
        }
        if(this[center] > this[high]) {
            this.swapAt(center,high)
        }
        return center
    }

    fun<T: Comparable<T>> MutableList<T>.quickSortMedian(
        low: Int, high: Int
    ) {
        if(low < high) {
            val pivotIndex = medianOfThree(low,high)
            this.swapAt(pivotIndex,high)
            val pivot = partitionLomuto(low,high)
            this.quickSortLomuto(low,pivot - 1)
            this.quickSortLomuto(pivot + 1,high)
        }
    }

    val list3 = arrayListOf(12,0,3,9,2,21,18,27,1,5, 8,-1,8)
    println("Original: $list3")
    list3.quickSortMedian(0,list3.size - 1)
    println("Sorted: $list3")

    fun<T: Comparable<T>> MutableList<T>.partitionDutchFlag(
        low: Int, high: Int, pivotIndex: Int
    ) : Pair<Int,Int> {
        val pivot = this[pivotIndex]
        var smaller = low
        var equal = low
        var larger = high
        while (equal <= larger) {
            if(this[equal] < pivot) {
                this.swapAt(smaller,equal)
                smaller += 1
                equal += 1
            } else if(this[equal] == pivot) {
                equal += 1
            } else {
                this.swapAt(equal,larger)
                larger -= 1
            }
        }
        return Pair(smaller,larger)
    }

    fun<T: Comparable<T>> MutableList<T>.quickDutchFlag(
        low: Int, high: Int
    ) {
        if(low < high) {
            val middle = partitionDutchFlag(low,high, high)
            this.quickDutchFlag(low,middle.first - 1)
            this.quickDutchFlag(middle.second + 1,high )
        }
    }

    val list4 = arrayListOf(12,0,3,9,21,18,27,1,5,8,-1,8)
    println("Original: $list")
    list4.quickDutchFlag(0,list4.size - 1)
    println("Sorted: $list4")

    fun swap(ints: IntArray, first: Int,second:Int) {
        val temp = ints[first]
        ints[first] = ints[second]
        ints[second] = temp
    }

    fun quickSortUtil(ints: IntArray, start: Int,stop: Int) {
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
        quickSortUtil(ints,start,upper - 1)
        quickSortUtil(ints,upper + 1,stop)
    }

    fun quickSort(ints: IntArray) {
        quickSortUtil(ints,0,ints.size - 1)
    }

    val intArray = intArrayOf(3,4,1,6,5,7,9,10,8)
    quickSort(intArray)
    for(i in intArray.indices) {
        println(intArray[i].toString())
    }
}