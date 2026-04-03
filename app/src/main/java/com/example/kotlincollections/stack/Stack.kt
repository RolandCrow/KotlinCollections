package com.example.kotlincollections.stack

// Стек - это базовая структура данных, которая упорядочивает данные в соответствии с принципом LIFO. Последний
//элемент, вставленный в стек, будет удален из него первым.
// 1 Push(): Добавляет один элемент в верхнюю часть стека
//2 Pop(): Удаляет один элемент из верхней части стека.
//3 Top(): Считывает значение верхнего элемента стека (не удаляет его)
//4 isEmpty(): Возвращает 1, если стек пуст, в противном случае возвращает 0.
//5 Size(): Возвращает количество элементов в стеке.

class Stack constructor(s: Int = 1000)  {
    private var capacity: Int = s
    private var data: IntArray = IntArray(s)
    private var top = -1
    private val minCapacity = s

    val isEmpty: Boolean
        get() = top == -1

    fun size(): Int {
        return  top + 1
    }

    fun print() {
        for(i in top downTo 0) {
            println(data[i].toString())
        }
    }

    fun push(value: Int) {
        if(top + 1 == capacity){
            throw IllegalStateException("StackOverflow Exception")
        }
        top++
        data[top] = value
    }

    fun pushWithExternal(value: Int) {
        if(top + 1 == capacity) {
            println("Size doubled")
            val newData = IntArray(capacity*2)
            System.arraycopy(data,0,newData,0,capacity)
            data = newData
            capacity *= 2
        }
        top++
        data[top] = value
    }

    fun pop(): Int {
        if(isEmpty) {
            throw IllegalStateException("StackEmpty Exception")
        }
        val topVal = data[top]
        top--
        return topVal
    }

    fun popWithReduce(): Int {
        if(isEmpty) {
            throw IllegalStateException("StackEmpty Exception")
        }
        val topVal = data[top]
        top--
        if(top + 1 < capacity / 2 && capacity > minCapacity) {
            println("Size halved")
            capacity /= 2
            val newData = IntArray(capacity)
            System.arraycopy(data,0,newData,0,capacity)
            data = newData
        }
        return topVal
    }

    fun top(): Int {
        if(isEmpty) {
            throw IllegalStateException("StackEmpty Exception")
        }
        return data[top]
    }

}

fun main() {
    val s = Stack()
    s.push(1)
    s.push(2)
    s.push(3)
    s.print()
    println(s.pop())
    println(s.pop())

}
