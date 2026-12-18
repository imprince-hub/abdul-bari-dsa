package m33_graphs;

// What BFS (and later DFS) needs from a graph, whatever the representation.
// AdjacencyMatrixGraph and AdjacencyListGraph both implement it, so GraphSearch.bfs is written once
// and runs on both. Vertices are numbered 1..vertexCount(), like the lectures.
public interface Graph {
    int vertexCount();

    boolean isDirected();

    // The vertices you can go to from u in one step (adjacent vertices; in a digraph, only the out-edges).
    // Named u, v like the lecture's BFS: u is the vertex being explored, v its adjacent vertices.
    // Matrix: in increasing vertex order. List: in the order the edges were added.
    // Returns a new array, so the caller can never change the graph through it.
    // u outside 1..vertexCount() throws IllegalArgumentException("vertex out of range: " + u)
    int[] neighbors(int u);
}
