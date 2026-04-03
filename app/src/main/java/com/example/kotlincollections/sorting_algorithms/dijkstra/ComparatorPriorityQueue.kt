package com.example.kotlincollections.sorting_algorithms.dijkstra

class ComparatorPriorityQueue<T>(comparator: Comparator<T>): AbstractPriorityQueue<T>() {
    override val heap: Heap<T> = ComparatorHeap(comparator)
    override val isEmpty: Boolean
        get() = heap.isEmpty
}