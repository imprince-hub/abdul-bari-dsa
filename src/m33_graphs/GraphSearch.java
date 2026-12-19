package m33_graphs;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

// Lectures 7 and 8 (Breadth First Search / BFS Program). Written against the Graph interface,
// so the same bfs runs on AdjacencyMatrixGraph and AdjacencyListGraph.
// DFS (lectures 9 and 10) will be added to this class.
public final class GraphSearch {
    private GraphSearch() {
    }

    // The lecture's BFS: mark start and add it to the queue. While the queue is not empty:
    // take u from the front and put it in the result, then for each neighbour v of u (g.neighbors(u) order)
    // that is not visited yet: mark it and add it to the queue.
    // Mark a vertex when it goes INTO the queue, not when it comes out, or a vertex can be queued twice.
    // The lecture prints a vertex when it goes in; this records it when it comes out. The queue is FIFO,
    // so both give the same order.
    // Returns the visit order. Only vertices reachable from start are in it, so in a graph that is not
    // connected (or a digraph) it can be shorter than vertexCount.
    // O(n + e) on a list, O(n^2) on a matrix (neighbors scans a whole row).
    //
    // Cases:
    //   g null throws NullPointerException("graph must not be null")
    //   start outside 1..g.vertexCount() throws IllegalArgumentException("vertex out of range: " + start)
    //     (so a graph with 0 vertices always throws: there is no start vertex)
    // Variables: boolean[] visited (length n + 1), Queue<Integer> queue = new ArrayDeque<>(),
    //   int[] order (length n), int count (how many are in order), int u, int v.
    //   Return Arrays.copyOf(order, count) at the end.
    public static int[] bfs(Graph g, int start) {
        if (g == null) {
            throw new NullPointerException("graph must not be null");
        }
        if (start < 1 || start > g.vertexCount()) {
            throw new IllegalArgumentException("vertex out of range: " + start);
        }
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[g.vertexCount() + 1];
        queue.add(start);
        visited[start] = true;
        int count = 0;
        int[] order = new int[g.vertexCount()];
        while (!queue.isEmpty()) {
            int u = queue.remove();
            order[count++] = u;
            for (int v : g.neighbors(u)) {
                if (!visited[v]) {
                    queue.add(v);
                    visited[v] = true;
                }
            }
        }
        return Arrays.copyOf(order, count);
    }
}
