package com.example.kotlincollections.sorting_algorithms.dijkstra

interface Heap<T>: Collection<T> {
    fun peek(): T?
    fun getNthSmallestT(n: T): T?
    fun merge(heap: AbstractHeap<T>)
    fun isMinHeap(): Boolean
}