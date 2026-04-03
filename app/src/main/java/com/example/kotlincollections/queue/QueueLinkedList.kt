package com.example.kotlincollections.queue

class QueueLinkedList {
    private class Node(val value: Int, var next: Node?)
    private var tail: Node? = null
    private var size = 0

    val isEmpty: Boolean
        get() = size == 0

    fun size(): Int {
        return size
    }

    fun print() {
        if(size == 0) {
            println("Queue is empty")
            return
        }
        val temp = tail!!.next
        repeat(size) {
            println(temp!!.value.toString())
        }
    }

    fun peek(): Int {
        if(isEmpty) {
            throw IllegalStateException("EmptyStack Exception")
        }
        val value: Int = if(tail == tail!!.next) {
            tail!!.value
        } else {
            tail!!.next!!.value
        }
        return value
    }

    fun add(value: Int) {
        val temp = Node(value,null)
        if(tail == null) {
            tail = temp
            tail!!.next = tail
        } else {
            temp.next = tail!!.next
            tail!!.next = temp
            tail = temp
        }
        size++
    }

    fun remove(): Int {
        if(size == 0) {
            throw IllegalStateException("EmptyStack Exception")
        }
        var value: Int
        if(tail == tail!!.next) {
            value = tail!!.value
            tail = null
        } else {
            value = tail!!.next!!.value
            tail!!.next = tail!!.next!!.next
        }
        return value
    }
}

fun main() {
    val queueLinkedList = QueueLinkedList()
    queueLinkedList.add(1)
    queueLinkedList.add(2)
    queueLinkedList.add(3) // 1 2 3
    println("IsEmpty ${queueLinkedList.isEmpty}")
    println("Remove ${queueLinkedList.remove()}") // 2 3
    println("Remove ${queueLinkedList.remove()}") // 3


}