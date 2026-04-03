package com.example.kotlincollections.sorting_algorithms.trees

import com.example.kotlincollections.sorting_algorithms.dijkstra.AbstractPriorityQueue
import com.example.kotlincollections.sorting_algorithms.dijkstra.ComparatorPriorityQueue
import com.example.kotlincollections.sorting_algorithms.graphs.AdjacencyList
import com.example.kotlincollections.sorting_algorithms.graphs.Edge
import com.example.kotlincollections.sorting_algorithms.graphs.EdgeType
import com.example.kotlincollections.sorting_algorithms.graphs.Graph
import com.example.kotlincollections.sorting_algorithms.graphs.Vertex
import kotlin.math.roundToInt

// Связующее дерево - это подграф неориентированного графа, содержащий все вершины графа
//, соединенные наименьшим числом ребер. Связующее дерево не может содержать
//цикл и не может быть разъединено.

object Prim {
    private fun <T> addAvailableEdges(
        vertex: Vertex<T>,
        graph: Graph<T>,
        visited: Set<Vertex<T>>,
        priorityQueue: AbstractPriorityQueue<Edge<T>>
    ) {
        graph.edges(vertex).forEach { edge ->
            if (edge.destination !in visited) {
                priorityQueue.enqueue(edge)
            }
        }
    }

    fun <T> produceMinimumSpanningTree(
        graph: AdjacencyList<T>
    ): Pair<Double, AdjacencyList<T>> {
        var cost = 0.0
        val mst = AdjacencyList<T>()
        val visited = mutableSetOf<Vertex<T>>()
        val comparator = Comparator<Edge<T>> { first,second ->
            val firstWeight = first.weight ?: 0.0
            val secondWeight = second.weight ?: 0.0
            (secondWeight - firstWeight).roundToInt()
        }
        val priorityQueue = ComparatorPriorityQueue(comparator)
        mst.copyVertices(graph)
        val start = graph.vertices.firstOrNull() ?: return  Pair(cost,mst)
        visited.add(start)
        addAvailableEdges(start,graph,visited,priorityQueue)
        while (true) {
            val smallestEdge = priorityQueue.dequeue() ?: break
            val vertex = smallestEdge.destination
            if(vertex in visited) continue
            visited.add(vertex)
            cost += smallestEdge.weight ?: 0.0
            mst.add(EdgeType.UNDIRECTED, smallestEdge.source,smallestEdge.destination, smallestEdge.weight)
            addAvailableEdges(vertex,graph,visited,priorityQueue)
        }
        return Pair(cost,mst)
    }
}

fun main() {
    val graph = AdjacencyList<Int>()
    val one = graph.createVertex(1)
    val two = graph.createVertex(2)
    val three = graph.createVertex(3)
    val four = graph.createVertex(4)
    val five = graph.createVertex(5)
    val six = graph.createVertex(6)

    graph.add(EdgeType.UNDIRECTED,one,two,6.0)
    graph.add(EdgeType.UNDIRECTED,one,three,1.0)
    graph.add(EdgeType.UNDIRECTED,one,four,5.0)
    graph.add(EdgeType.UNDIRECTED,two,three,5.0)
    graph.add(EdgeType.UNDIRECTED,two,five,3.0)
    graph.add(EdgeType.UNDIRECTED,three,four,5.0)
    graph.add(EdgeType.UNDIRECTED,three,five,6.0)
    graph.add(EdgeType.UNDIRECTED,four,six,2.0)
    graph.add(EdgeType.UNDIRECTED,five,six,6.0)

    val (cost,mst) = Prim.produceMinimumSpanningTree(graph)
    println("cost: $cost")
    println("mst:")
    println(mst)
}