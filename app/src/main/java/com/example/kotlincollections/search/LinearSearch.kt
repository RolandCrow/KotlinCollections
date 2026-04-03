package com.example.kotlincollections.search

fun main() {
    // Когда элементы массива не упорядочены или не отсортированы, и мы хотим выполнить поиск значения, нам нужно
    //просмотреть весь список, пока мы не найдем нужное значение. Такой алгоритм известен как неупорядоченный линейный
    //поиск.
    fun linearSearchUnsorted(ints: IntArray, size: Int,value:Int): Boolean {
        for(i in 0 until size) {
            if(value == ints[i]) {
                return true
            }
        }
        return false
    }

    val intArray = intArrayOf(1,3,5,7,9,25,30)
    linearSearchUnsorted(intArray,7,8)
    linearSearchUnsorted(intArray,7,25)

    // Если элементы массива отсортированы либо в порядке возрастания, либо в порядке убывания, поиск
    //нужного элемента будет намного эффективнее, чем при неупорядоченном линейном поиске. Во многих случаях нам не
    //нужно просматривать весь список. Если массив отсортирован в порядке возрастания. Мы можем просмотреть его с самого
    //начала, и когда мы обнаруживаем значение, превышающее значение ключа, мы прекращаем дальнейший поиск и объявляем
    // что ключа в массиве нет.
    fun linearSearchSorted(ints: IntArray, size: Int, value: Int): Boolean {
        for(i in 0 until size) {
            if(value == ints[i]) {
                return true
            } else if(value < ints[i]) {
                return false
            }
        }
        return false
    }


}
