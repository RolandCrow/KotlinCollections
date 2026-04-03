package com.example.kotlincollections.sorting_algorithms.dijkstra

interface Collection<T> {
    val count: Int

    val isEmpty: Boolean
        get() = count == 0

    fun insert(element: T)

    fun remove(): T?

    fun remove(index: Int): T?
}