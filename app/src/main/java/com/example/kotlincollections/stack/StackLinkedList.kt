package com.example.kotlincollections.stack

class StackLinkedList {
    private class Node(val value: Int, var next: Node?)
    private var head: Node? = null
    private var length = 0

    fun size(): Int {
        return length
    }

    val isEmpty: Boolean
        get() = length == 0

    fun peek(): Int {
        if(isEmpty) {
            throw IllegalStateException("StackEmptyException")
        }
        return head!!.value
    }

    fun push(value: Int) {
        head = Node(value,head)
        length++
    }

    fun pop(): Int {
        if(isEmpty) {
            throw IllegalStateException("StackEmptyException")
        }
        val value = head!!.value
        head = head!!.next
        length--
        return value
    }

    fun print() {
        var temp = head
        while(head != null) {
            println(temp?.value.toString())
            temp = temp?.next
        }
    }


}

fun main() {
    val stack = StackLinkedList()
    stack.push(1)
    stack.push(2)
    stack.push(3)
    stack.print() // 1 2 3
    println(stack.pop()) // 1 2
    println(stack.pop()) // 1
}