package com.example.kotlincollections.tree

import kotlin.math.max

//  AVL сбалансированное бинарное дерево поиска(БСТ). AVL-дерево является двоичным деревом поиска (БСТ)
//с дополнительным свойством, что  представляет собой сбалансированное дерево. Разница между высотой левого и
//правого поддерева каждого узла отличается по высоте не более чем на единицу. Разница между левым и правым
//поддеревом каждого узла в дереве равна -1, 0 или +1. В дереве AVL каждый узел содержит дополнительную
//информацию, известную как высота.

class AVLTree(var root: Node? = null) {
    class Node(var data: Int, var left: Node?,var right: Node?) {
        var height = 0
    }

    fun height(n: Node?): Int {
        return n?.height ?: -1
    }

    fun getBalance(node: Node?): Int {
        return if(node == null) {
            0
        } else {
            height(node.left) - height(node.right)
        }
    }

    fun printTree() {
        printTree(root,"",false)
        println()
    }

    private fun printTree(node: Node?,indentIn: String,isLeft: Boolean) {
        var indent = indentIn
        if(node == null) return
        if(isLeft) {
            println("$indent L:")
            indent += "|  "
        } else {
            println("$indent R:")
        }
        println("${node.data} (${node.height})")
        printTree(node.left,indent,true)
        printTree(node.right,indent,false)
    }

    fun leftRotate(x: Node?): Node? {
        val y = x?.right
        val t = y?.left

        y?.left = x
        x?.right = t

        x?.height = max(height(x.left),height(x.right)) + 1
        y?.height = max(height(y.left),height(y.right)) + 1
        return y
    }

    fun rightRotate(x: Node?): Node? {
        val y = x?.left
        val t = y?.right

        y?.right = x
        x?.left = t

        x?.height = max(height(x.left),height(x.right)) + 1
        y?.height = max(height(y.left),height(y.right)) + 1
        return y
    }

    fun leftRightRotate(x: Node): Node? {
        x.left = leftRotate(x.left)
        return rightRotate(x)
    }

    fun rightLeftRotate(x: Node): Node? {
        x.right = rightRotate(x.right)
        return leftRotate(x)
    }

    private fun insert(node:Node?, data: Int): Node? {
        if(node == null) return Node(data,null,null)
        if(node.data > data) {
            node.left = insert(node.left,data)
        } else if(node.data < data)  {
            node.right = insert(node.right,data)
        } else {
            return node
        }
        node.height = max(height(node.left),height(node.right)) + 1
        val balance = getBalance(node)
        if(balance > 1) {
            if(data < node.left!!.data) {
                return rightRotate(node)
            }
            if(data > node.left!!.data) {
                return leftRightRotate(node)
            }
        } else if(balance < -1) {
            if(data > node.right!!.data)  {
                return leftRotate(node)
            }
            if(data < node.right!!.height) {
                return rightRotate(node)
            }
        }
        return node
    }

    fun insert(data: Int) {
        root = insert(root,data)
    }

    fun findMinNode(current: Node?): Node? {
        var node: Node? = current ?: return null
        while (node?.left != null) {
            node = node.left
        }
        return node
    }

    private fun delete(node: Node?,data: Int): Node?  {
        if(node == null) return null
        if(node.data == data) {
            if(node.left == null && node.right == null) {
                return null
            } else if(node.left == null) {
                return node.right
            } else if(node.right == null) {
                return node.left
            } else {
                val minNod = findMinNode(node.right)
                node.data = minNod!!.data
                node.right = delete(node.right,minNod.data)
            }
        } else {
            if(node.data > data) {
                node.left = delete(node.left,data)
            } else {
                node.right = delete(node.right,data)
            }
        }
        node.height =  max(height(node.left),height(node.right))
        val balance = getBalance(node)
        if(balance > 1) {
            if(data >= node.left!!.data) {
                return rightRotate(node)
            } else if(data < node.left!!.data) {
                return leftRightRotate(node)
            }
        } else if(balance < -1) {
            if(data <= node.right!!.data) {
                return leftRotate(node)
            } else if(data > node.right!!.data) {
                return rightLeftRotate(node)
            }
        }
        return node
    }

    fun delete(data: Int) {
        root = delete(root,data)
    }
}

fun main() {
    val t = AVLTree()
    t.insert(1)
    t.insert(2)
    t.insert(3)
    t.insert(4)
    t.insert(5)
    t.insert(6)
    t.insert(7)
    t.insert(8)
    t.printTree()
    t.delete(5)
    t.printTree()
}