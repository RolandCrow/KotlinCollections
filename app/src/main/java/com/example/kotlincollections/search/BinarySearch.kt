package com.example.kotlincollections.search

// Алгоритм бинарного поиска используется для поиска определенного значения в отсортированном массиве. На каждом шаге мы смотрим
//на средний индекс. Если элемент со средним индексом совпадает с искомым, он возвращается.
//В противном случае среднее значение будет больше или меньше искомого значения. Если искомое значение
//меньше, мы ограничиваем область поиска левой половиной массива и игнорируем правую половину
//, и наоборот. На каждом этапе мы будем сокращать половину пространства поиска, что сделает этот алгоритм более эффективным
//, чем алгоритм линейного поиска.

fun main() {

    fun binarySearch(ints: IntArray, size: Int, value: Int): Boolean {
        var low = 0
        var high = size - 1

        while (low <= high) {
            val mid = (low+high) / 2
            if(ints[mid] == value) {
                return true
            } else if(ints[mid] < value) {
                low = mid + 1
            } else {
                high = mid - 1
            }
        }
        return false
    }

    val intArray = intArrayOf(1,3,5,7,9,25,30)
    println(binarySearch(intArray,7,8))
    println(binarySearch(intArray,7,25))


    fun binarySearchRecursionUtil(ints: IntArray, low: Int, high: Int,value: Int): Boolean {
        if(low > high) {
            return false
        }
        val mid = (low + high) / 2
        return if(ints[mid] == value) {
            true
        } else if(ints[mid] < value) {
            binarySearchRecursionUtil(ints,mid+1,high,value)
        } else {
            binarySearchRecursionUtil(ints,low,mid - 1,value )
        }
    }

    fun binarySearchWithRecursion(ints: IntArray, size: Int, value: Int): Boolean {
        val low = 0
        val high = size - 1
        return binarySearchRecursionUtil(ints,low,high,value)
    }
}