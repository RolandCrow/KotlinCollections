package com.example.kotlincollections.sorting_algorithms.dijkstra

import com.example.kotlincollections.sorting_algorithms.graphs.AdjacencyList
import com.example.kotlincollections.sorting_algorithms.graphs.Edge
import com.example.kotlincollections.sorting_algorithms.graphs.EdgeType
import com.example.kotlincollections.sorting_algorithms.graphs.Vertex

// Алгоритм Дейкстры - это жадный алгоритм. Жадный алгоритм
//шаг за шагом создает решение и на каждом шаге выбирает наиболее оптимальный путь. В частности,
//Алгоритм Дейкстры находит кратчайшие пути между вершинами как в направленных, так и
//в ненаправленных графах. При наличии вершины в графе алгоритм найдет все кратчайшие
//пути из начальной вершины.

class Dijkstra<T>(private val graph: AdjacencyList<T>) {
    private fun route(destination: Vertex<T>, paths: HashMap<Vertex<T>, Visit<T>>): ArrayList<Edge<T>> {
        var vertex = destination
        val path = arrayListOf<Edge<T>>()

        loop@ while (true) {
            val visit = paths[vertex] ?: break
            when(visit.type) {
                VisitType.EDGE -> visit.edge?.let {
                    path.add(it)
                    vertex = it.source
                }

                VisitType.START -> break@loop
            }
        }
        return path
    }

    private fun distance(destination: Vertex<T>,paths: HashMap<Vertex<T>, Visit<T>>): Double {
        val path = route(destination,paths)
        return path.sumOf { it.weight ?: 0.0}
    }

    fun shortestPath(start: Vertex<T>): HashMap<Vertex<T>, Visit<T>> {
        val paths: HashMap<Vertex<T>, Visit<T>> = HashMap()
        paths[start] = Visit(VisitType.START)

        val distanceComparator = Comparator<Vertex<T>>({ first,second ->
            (distance(second,paths) - distance(first,paths)).toInt()
        })
        val priorityQueue = ComparatorPriorityQueue(distanceComparator)
        priorityQueue.enqueue(start)

        while (true) {
            val vertex = priorityQueue.dequeue() ?: break
            val edges = graph.edges(vertex)
            edges.forEach {
                val weight = it.weight ?: return@forEach
                if(paths[it.destination] == null || distance(vertex,paths) + weight < distance(it.destination,paths)) {
                    paths[it.destination] = Visit(VisitType.EDGE,it)
                    priorityQueue.enqueue(it.destination)
                }
            }
        }
        return paths
    }

    fun shortestPath(destination: Vertex<T>, paths: HashMap<Vertex<T>,Visit<T>>): ArrayList<Edge<T>>{
        return route(destination,paths)
    }

    fun getAllShortestPath(source: Vertex<T>): HashMap<Vertex<T>, ArrayList<Edge<T>>> {
        val paths = HashMap<Vertex<T>, ArrayList<Edge<T>>>()
        val pathsFromSource = shortestPath(source)

        graph.allVertices.forEach {
            val path = shortestPath(it,pathsFromSource)
            paths[it] = path
        }
        return paths
    }

}

class Visit<T>(val type: VisitType,val edge: Edge<T>? = null)

enum class VisitType {
    START,
    EDGE
}

fun main() {
    val graph = AdjacencyList<String>()
    val a = graph.createVertex("A")
    val b = graph.createVertex("B")
    val c = graph.createVertex("C")
    val d = graph.createVertex("D")
    val e = graph.createVertex("E")
    val f = graph.createVertex("F")
    val g = graph.createVertex("G")
    val h = graph.createVertex("H")

    graph.add(EdgeType.DIRECTED, a, b, 8.0)
    graph.add(EdgeType.DIRECTED, a, f, 9.0)
    graph.add(EdgeType.DIRECTED, a, g, 1.0)
    graph.add(EdgeType.DIRECTED, b, f, 3.0)
    graph.add(EdgeType.DIRECTED, b, e, 1.0)
    graph.add(EdgeType.DIRECTED, f, a, 2.0)
    graph.add(EdgeType.DIRECTED, h, f, 2.0)
    graph.add(EdgeType.DIRECTED, h, g, 5.0)
    graph.add(EdgeType.DIRECTED, g, c, 3.0)
    graph.add(EdgeType.DIRECTED, c, e, 1.0)
    graph.add(EdgeType.DIRECTED, c, b, 3.0)
    graph.add(EdgeType.UNDIRECTED, e, c, 8.0)
    graph.add(EdgeType.DIRECTED, e, b, 1.0)
    graph.add(EdgeType.DIRECTED, e, d, 2.0)

    val dijkstra = Dijkstra(graph = graph)
    val pathsFromA = dijkstra.shortestPath(a)
    val path = dijkstra.shortestPath(d,pathsFromA)
    path.forEach {
        println("${it.source.data} --|${it.weight ?: 0.0} + ${it.destination.data}")
    }

}