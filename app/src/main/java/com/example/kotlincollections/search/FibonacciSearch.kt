package com.example.kotlincollections.search

// Поиск по Фибоначчи - это основанный на сравнении алгоритм, который использует числа Фибоначчи для поиска
//элемента в отсортированном массиве. Числа Фибоначчи рекурсивно определяются как F(n) = F(n-1) + F(n-2),
//F(0) = 0 и F(1) = 1.
//Поиск по Фибоначчи аналогичен бинарному поиску, но вместо деления интервала используется деление на 2.
//Поиск по Фибоначчи использует сложение и вычитание. На некоторых компьютерах операция деления может быть дорогостоящей
//.

fun main() {
    fun fibonacciSearch(ints: IntArray, size: Int,value: Int): Boolean {
        var fibMn2 = 0
        var fibMn1 = 1
        var fibN = fibMn2 + fibMn1
        while (fibN < size) {
            fibMn2 = fibMn1
            fibMn1 = fibN
            fibN = fibMn2 + fibMn1
        }

        var low = 0
        while (fibN > 1) {
          val i = (low + fibMn2).coerceAtMost(size - 1)
          if(ints[i] == value) {
              return true
          } else if(ints[i] < value ) {
              fibN = fibMn2
              fibMn1 = fibMn2
              fibMn2 = fibN - fibMn1
              low = i
          } else {
              fibN = fibMn2
              fibMn1 -= fibMn2
              fibMn2 = fibN - fibMn1
          }
        }
        return if(ints[low + fibMn2] == value) true else false
    }
}