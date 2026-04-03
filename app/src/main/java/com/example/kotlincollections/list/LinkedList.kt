package com.example.kotlincollections.list

class LinkedList {
    class Node(var value: Int,var next: Node? = null)
    private var head: Node? = null
    private var size = 0

    val isEmpty: Boolean
        get() = size == 0

    fun size(): Int {
        return size
    }

    fun peek(): Int {
        if(isEmpty) throw IllegalArgumentException("EmptyListException")
        return head!!.value
    }

    fun addHead(value: Int) {
        head = Node(value,head)
        size++
    }

    fun addTail(value:Int) {
        val newNode = Node(value,null)
        var current = head

        if(head == null) {
            head = newNode
        }
        while (current!!.next != null) {
            current = current.next
        }
        current.next = newNode
    }

    fun print() {
        var temp = head
        while (temp != null) {
            println(temp.value.toString())
            temp = temp.next
        }
        println()
    }

    fun sortedInsert(value: Int) {
        val newNode = Node(value,null)
        var current = head
        if(current == null || current.value > value) {
            newNode.next = head
            head = newNode
            return
        }
        while (current!!.next != null && current.value < value) {
            current = current.next
        }
    }

    fun search(data: Int): Boolean {
        var temp = head
        while (temp != null) {
            if(temp.value == data) return true
            temp = temp.next
        }
        return false
    }

    fun removeHead(): Int {
        if(isEmpty) throw IllegalStateException("EmptyListException")
        val value = head!!.value
        head = head!!.next
        size--
        return value
    }

    fun deleteNode(deleteValue: Int): Boolean {
        if(isEmpty) throw IllegalStateException("EmptyListException")
        if(deleteValue == head!!.value) {
            head = head!!.next
            size--
            return true
        }
        var temp = head
        while (temp!!.next != null) {
            if(temp.next!!.value == deleteValue) {
                temp.next = temp.next!!.next
                size--
                return true
            }
            temp = temp.next
        }
        return false
    }

    fun deleteNodes(deleteValue: Int): Boolean {
        var currentNode = head
        var found = false
        while (currentNode != null && currentNode.value ==deleteValue) {
            head = currentNode.next
            currentNode = head
            found = true
        }

        while (currentNode != null) {
            val nextNode = currentNode.next
            if(nextNode != null && nextNode.value == deleteValue) {
                currentNode.next = nextNode.next
                found = true
            } else {
                currentNode = nextNode
            }
        }

        return found
    }

    fun deleteList(){
        head = null
        size = 0
    }

    fun reverse() {
        var current = head
        var previous: Node? = null
        while (current != null) {
            val next = current.next
            current.next = previous
            previous = current
            current = next
        }
        head = previous
    }

    fun copyList(): LinkedList {
        val linkedList = LinkedList()
        if(head == null) {
            return linkedList
        }
        var current = head
        val headNode = Node(current!!.value, null)
        var tailNode= headNode
        current = current.next
        while (current != null) {
            val tempNode = Node(current.value,null)
            tailNode.next = tempNode
            tailNode = tempNode
            current = current.next
        }
        linkedList.head = headNode
        return linkedList
    }

    fun compareList(linkList: LinkedList?): Boolean {
        var head1 = head
        var head2 = linkList!!.head
        while (head1 != null && head2 != null) {
            if(head1.value != head2.value) {
                return false
            }
            head1 = head1.next
            head2 = head2.next
        }
        return head1 == null && head2 == null
    }

}

fun main() {
    val linkList = LinkedList()
    linkList.addHead(1)
    linkList.addHead(2)
    linkList.addHead(3)
    linkList.print()
    println("Size ${linkList.size()}")
    val linkList2 = LinkedList()
    linkList2.sortedInsert(1)
    linkList2.sortedInsert(2)
    linkList2.sortedInsert(3)
    linkList2.sortedInsert(1)
    linkList2.sortedInsert(2)
    linkList2.sortedInsert(3)
    linkList2.print()
    val linkList3 = LinkedList()
    linkList3.addHead(1)
    linkList3.addHead(2)
    linkList3.addHead(1)
    linkList3.addHead(2)
    linkList3.addHead(1)
    linkList3.addHead(3)
    linkList3.print()
    println("deleteNode: " + linkList3.deleteNode(2))
    linkList3.print()
    val linkList4 = LinkedList()
    linkList4.addHead(1)
    linkList4.addHead(2)
    linkList4.addHead(1)
    linkList4.addHead(1)
    linkList4.addHead(3)
    linkList4.print()
    println("deleteNode: ${linkList4.deleteNodes(2)}")
    linkList4.print()
    println("deleteNode: ${linkList4.deleteNodes(1)}")
    val linkList5 = LinkedList()
    linkList5.addHead(1)
    linkList5.addHead(2)
    linkList5.addHead(3)
    linkList5.print()
    linkList5.reverse()
    linkList5.print()
    val linkList6 = LinkedList()
    linkList6.addHead(1)
    linkList6.addHead(2)
    linkList6.addHead(3)
    linkList6.print()
    val linkList7 = linkList6.copyList()
    linkList7.print()
    val linkList8 = LinkedList()
    linkList8.addHead(1)
    linkList8.addHead(2)
    linkList8.addHead(3)
    linkList8.print()
    val linkList9 = linkList.copyList()
    linkList9.print()
    println("compare list" + linkList8.compareList(linkList9))

}