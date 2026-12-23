package m33_graphs;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Queue;

// Lectures 7 and 8 (Breadth First Search / BFS Program). Written against the Graph interface,
// so the same bfs runs on AdjacencyMatrixGraph and AdjacencyListGraph.
// Lectures 9 and 10 (Depth First Search / DFS Program): dfsRecursive (the lecture's program) and dfs (same order,
// with an explicit stack, so a long path does not overflow the call stack).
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
        checkStart(g, start);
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

    // Lectures 9 and 10. The lecture's DFS program: visit u, mark it, then for each neighbour v of u
    // (g.neighbors(u) order) that is not visited yet, call DFS on v right away (go deep first).
    // The call stack does the lecture's stack: the calling phase goes deeper, the returning phase backtracks.
    // Returns the visit order of the vertices reachable from start.
    // Same time as BFS: O(n + e) on a list, O(n^2) on a matrix.
    // Every call waits for its child, so a path of n vertices needs n calls on the stack at once.
    // On the default JVM stack a path of 1000 is fine and a path of 100000 throws StackOverflowError;
    // that is why dfs below exists.
    // Cases: same as bfs (call checkStart).
    // Variables: boolean[] visited (length n + 1), int[] order (length n), int count from the helper.
    //   Return Arrays.copyOf(order, count).
    public static int[] dfsRecursive(Graph g, int start) {
        checkStart(g, start);
        boolean[] visited = new boolean[g.vertexCount() + 1];
        int[] order = new int[g.vertexCount()];
        int count = dfsRecursive(g, start, visited, order, 0);
        return Arrays.copyOf(order, count);
    }

    // Helper for dfsRecursive. Puts u in order[count], marks u, recurses on every unvisited neighbour v,
    // and returns the new count (how many vertices are in order now). Each recursive call gets the
    // current count and hands back the updated one: count = dfsRecursive(g, v, visited, order, count).
    private static int dfsRecursive(Graph g, int u, boolean[] visited, int[] order, int count) {
        visited[u] = true;
        order[count++] = u;
        for (int v : g.neighbors(u)) {
            if (!visited[v]) {
                count = dfsRecursive(g, v, visited, order, count);
            }
        }
        return count;
    }

    // Lecture 9's DFS with an explicit stack instead of recursion. Gives exactly the same order as dfsRecursive.
    // Push start. While the stack is not empty: pop u; if u is already visited, skip it (continue).
    // Otherwise mark u, put it in order, and push its unvisited neighbours in REVERSE order
    // (last neighbour first), so the first neighbour is on top and is popped next, like the first recursive call.
    // Unlike bfs, a vertex is marked when it comes OUT, so it can be on the stack more than once;
    // the skip handles that. That is what keeps the order the same as the recursive version.
    // Works on a path of 100000 vertices (the stack is on the heap, not the call stack).
    // Cases: same as bfs (call checkStart).
    // Variables: boolean[] visited, int[] order, int count, Deque<Integer> stack = new ArrayDeque<>()
    //   (push/pop; java.util.Stack is old and synchronized, ArrayDeque is the modern stack),
    //   int u, int[] next = g.neighbors(u), int i (from next.length - 1 down to 0).
    public static int[] dfs(Graph g, int start) {
        checkStart(g, start);
        boolean[] visited = new boolean[g.vertexCount() + 1];
        int[] order = new int[g.vertexCount()];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        int count = 0;
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (visited[u]) {
                continue;
            }
            visited[u] = true;
            order[count++] = u;
            int[] next = g.neighbors(u);
            for (int i = next.length - 1; i >= 0; i--) {
                if (!visited[next[i]]) {
                    stack.push(next[i]);
                }
            }
        }
        return Arrays.copyOf(order, count);
    }

    // The two checks bfs already does, in one place for bfs, dfs and dfsRecursive:
    //   g null throws NullPointerException("graph must not be null")
    //   start outside 1..g.vertexCount() throws IllegalArgumentException("vertex out of range: " + start)
    private static void checkStart(Graph g, int start) {
        if (g == null) {
            throw new NullPointerException("graph must not be null");
        }
        if (start < 1 || start > g.vertexCount()) {
            throw new IllegalArgumentException("vertex out of range: " + start);
        }
    }
}
