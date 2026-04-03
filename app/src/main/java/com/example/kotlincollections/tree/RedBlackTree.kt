package com.example.kotlincollections.tree

// Красно-черное дерево содержит свои данные, левые и правые дочерние элементы, как и любое другое бинарное дерево. В дополнение к
//этому, его вершина также содержит дополнительный бит информации, представляющий цвет, который может быть красным или
//черным. Красно-черное дерево также содержит специализированный тип узлов, называемых нулевыми узлами. Нулевые узлы - это псевдоузлы, которые находятся на листе дерева и являются черными. Все внутренние узлы содержат
//связанные с ними данные

class RedBlackTree{
    class Node(var data: Int, var left: Node?) {
        var right = left
        var parent = left
        var color = true // true for red / false are black
    }
    private var root: Node?
    private val nullNode: Node = Node(0,null)

    init {
        nullNode.color = false
        root = nullNode
    }



}

fun main() {

}