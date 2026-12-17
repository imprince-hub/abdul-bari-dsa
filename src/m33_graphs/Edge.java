package m33_graphs;

// One edge (u, v) of a graph, for the m33 lectures. Vertices are numbered from 1, like the lectures.
// In a directed graph the edge goes from -> to. In an undirected graph (u, v) and (v, u) are the same edge.
// Simple data class, so the fields are public (like Node in earlier modules) and final (an edge never changes).
public class Edge {
    public final int from;
    public final int to;

    public Edge(int from, int to) {
        this.from = from;
        this.to = to;
    }
}
