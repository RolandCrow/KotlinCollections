package com.example.kotlincollections.queue

// Очередь - это структура данных, которая упорядочивает элементы по принципу "первый пришел-первый вышел" (FIFO). Первый элемент,
//добавленный в очередь, будет удален первым. Это также известно как "первый пришедший-первый обслуженный".
// Чтобы реализовать очередь с использованием массива, создайте массив arr размером N и возьмите две переменные front и
//back, обе из которых инициализированы значением 0. Изначально размер очереди равен 0. Функция Add() используется для добавления
//элемента в конец очереди с помощью переменной back. Функция remove() используется для удаления
//элементов из начала очереди с помощью переменной front. Переменная back увеличивается при
//добавлении нового значения в очередь, а переменная back увеличивается при удалении значения из
//очереди. Модульный оператор используется для получения следующего значения переменной back и переменной front, чтобы
//массив вел себя как циклический массив.


class Queue constructor(private val capacity: Int = 1000) {
    private val data = IntArray(capacity)
    private var size = 0
    var front = 0
    var back = 0

    val isEmpty: Boolean
        get() = size == 0

    fun size(): Int {
        return size
    }

    fun add(value: Int): Boolean {
        if(size > capacity) {
            println("Queue is full")
            return false
        } else {
            size++
            data[back] = value
            back = ++back % capacity
        }
        return true
    }

    fun remove(): Int {
        val value = data[front]
        if(size <= 0) {
            println("Queue is empty")
            return Int.MIN_VALUE
        } else {
            size--
            front == ++front % capacity
        }
        return value
    }

    fun print() {
        if(size == 0) {
            println("Queue is Empty")
            return
        }
        var temp = front
        repeat(size) {
            println(data[temp].toString())
            temp = (temp+ 1) % capacity
        }
    }
}

fun main() {
    val queue = Queue()
    queue.add(1)
    queue.add(2)
    queue.add(3)
    println("isEmpty ${queue.isEmpty}")
    println("size queue: ${queue.size()}")
    println("Remove ${queue.remove()}")
    println("Remove ${queue.remove()}")

}