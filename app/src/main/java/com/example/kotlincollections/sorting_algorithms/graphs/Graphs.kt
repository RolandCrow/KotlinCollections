package com.example.kotlincollections.sorting_algorithms.graphs

interface Graph<T> {
    val allVertices: ArrayList<Vertex<T>>
    fun createVertex(data: T): Vertex<T>
    fun addDirectedEdge(source: Vertex<T>, destination: Vertex<T>,weight: Double?)
    fun addUndirected(source: Vertex<T>,destination: Vertex<T>, weight: Double?)
    fun add(edgeType: EdgeType, source: Vertex<T>,destination: Vertex<T>,weight: Double?)
    fun edges(source: Vertex<T>): ArrayList<Edge<T>>
    fun weight(source: Vertex<T>,destination: Vertex<T>):Double?
}

interface GraphsMatrix<T> {
    fun createVertex(data: T): Vertex<T>
    fun addDirectedEdge(source: Vertex<T>, destination: Vertex<T>,weight: Double?)
    fun edges(source: Vertex<T>): ArrayList<Edge<T>>
    fun weight(source: Vertex<T>,destination: Vertex<T>):Double?
}

enum class EdgeType {
    DIRECTED,
    UNDIRECTED
}

fun main() {
    val graph = AdjacencyList<String>()
    val singapore = graph.createVertex("Singapore")
    val tokyo = graph.createVertex("Tokyo")
    val hongKong = graph.createVertex("Hong Kong")
    val detroit = graph.createVertex("Detroit")
    val sanFrancisco = graph.createVertex("San Francisco")
    val washingtonDC = graph.createVertex("Washington DC")
    val austinTexas = graph.createVertex("Austin Texas")
    val seattle = graph.createVertex("Seattle")

    graph.add(EdgeType.UNDIRECTED,singapore,hongKong,300.0)
    graph.add(EdgeType.UNDIRECTED, singapore,tokyo, 500.0)
    graph.add(EdgeType.UNDIRECTED, hongKong, tokyo, 300.0)
    graph.add(EdgeType.UNDIRECTED, tokyo,detroit,450.0)
    graph.add(EdgeType.UNDIRECTED, tokyo,washingtonDC, 300.0)
    graph.add(EdgeType.UNDIRECTED, hongKong,sanFrancisco, 600.0)
    graph.add(EdgeType.UNDIRECTED,detroit, austinTexas, 60.0)
    graph.add(EdgeType.UNDIRECTED, austinTexas, washingtonDC, 292.0)
    graph.add(EdgeType.UNDIRECTED,sanFrancisco,washingtonDC, 337.0)
    graph.add(EdgeType.UNDIRECTED,washingtonDC, seattle,277.0)
    graph.add(EdgeType.UNDIRECTED,sanFrancisco,seattle,218.0)
    graph.add(EdgeType.UNDIRECTED, austinTexas,sanFrancisco, 297.0)

    println(graph.weight(singapore,tokyo))
}