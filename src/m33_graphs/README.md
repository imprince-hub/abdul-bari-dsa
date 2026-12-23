# 33. Graphs

Package: `m33_graphs` · 12 lectures · 12 done

Put this line at the top of every file in this folder:

```java
package m33_graphs;
```

## Introduction to Graphs and Graph Types

- [x] Introduction to Graph
- [x] Types of Graphs - 1
- [x] Types of Graphs - 2
- [x] Spanning Tree

## Graph Representations

- [x] Representations of Graph
- [x] Representations of DiGraph

## Graph Traversals

- [x] Breadth First Search
- [x] Breadth First Search Program
- [x] Depth First Search
- [x] Depth First Search Program

## Advanced Graph Operations

- [x] Disjoint Subsets
- [x] Disjoint Subsets - Improvements

## Code in this folder

| File | What it has |
|------|-------------|
| `Edge.java` | Introduction to Graphs and Graph Types (lectures 1 to 4). One edge `(from, to)`, public final fields, vertices numbered from 1 |
| `GraphBasics.java` | Introduction to Graphs and Graph Types (lectures 1 to 4), code complete. G = (V, E) as a plain edge list (matrix and adjacency list come in lectures 5 and 6). Self loops and parallel edges are allowed so a non-simple graph can be built. Your code: `checkVertex` (`v < 1 || v > vertexCount`), `addEdge` (one `Edge` per call, even undirected), `degree` (two separate ifs, so a self loop counts 2; first `||` version counted it once), `inDegree` (`to == v`), `outDegree` (`from == v`; first version had the `to` check copied), `hasSelfLoop`, `isSimple` (`!hasParallelEdges() && !hasSelfLoop()`; first version had `!(A && B)`). Also: `hasParallelEdges` (every pair once, `sameWay || oppositeWay`; the course counts u->v and v->u as parallel in a digraph too, so direction never matters), `display` (header first, `(no edges)` with early return, edges on one line), `spanningTreeEdgeCount` (n - 1) and `spanningTreeUpperBound` (C(e, n - 1) in a loop with `Math.multiplyExact`; 0 when e < n - 1; checked against BigInteger for n up to 25, e up to 70, never a wrong number, 12 answers near `Long.MAX_VALUE` throw because the product overflows before the division). Tested: every expected output in the demo, self loops, `(1,2) (2,1)`, star graph, empty graph, vertices 0, 6, -3, `Integer.MAX_VALUE` |
| `GraphBasicsDemo.java` | `main()` calls `demoUndirected()`, `demoDirected()`, `demoNotSimple()`, `demoErrors()` and `demoSpanningTree()`, with helpers `addEdges(graph, edges)` and `printError(label, action)`. Expected output is in the comments above each method, and the real output matches it |
| `Graph.java` | Lectures 5 to 8. Interface with `vertexCount()`, `isDirected()`, `neighbors(v)`, so `GraphSearch.bfs` runs on both representations |
| `AdjacencyMatrixGraph.java` | Graph Representations (lectures 5 and 6), code complete. `int[n + 1][n + 1]` matrix, row and column 0 unused, no self loop, no duplicate `u -> v` (a digraph may have both `u -> v` and `v -> u`). Your code: `checkVertex` (`v < 1 || v > vertexCount`), `addEdge` (all checks before any change; sets `A[v][u]` too only when undirected, so one `A[u][v]` check catches `(2, 1)` after `(1, 2)`), `hasEdge` (added the missing `checkVertex` calls), `neighbors(u)` (two passes over row u: count, then fill with a separate index `k`; renamed the parameter to `u` and the loop variable to `v` to match the lecture's BFS, and fixed the message to "out of range"). `degree` and `outDegree` (row sum; changed `degree` to read `matrix[v][j]` instead of calling `hasEdge` per cell), `inDegree` (column sum), `display` (fixed: `(empty matrix)`, no trailing space, no extra blank line). Tested: degrees `2 2 2 4 1 1` (sum 12), K500 (degree 499), directed in/out `1/1 1/1 1/2 1/0`, display output line by line, all 6 neighbour lists of the demo graph, directed `1->2, 3->1`, vertices 0 and 7, self loop, duplicate `(2, 1)` |
| `AdjacencyListGraph.java` | Graph Representations (lectures 5 and 6), code complete. `List<List<Integer>>`, index 0 unused, same rules and messages as the matrix. Your code: `checkVertex`, `addEdge` (`contains` for the duplicate check, O(degree); first version missed `edgeCount++`), `hasEdge`, `neighbors(u)` (first version sized the array `vertexCount`, so trailing 0s crashed BFS; fixed it to `list.size()`), `degree` and `outDegree` (list size, O(1)), `inDegree` (counts the lists that contain v), `toCompactList` (count entries, then `compact[u] = next` and copy u's list; `compact[n + 1] = length`). Also: `degree` checks directed before the range like the matrix, `inDegree` uses `list.contains(v)`, `display` rewritten (`u:` then ` v` per neighbour, one line per vertex), names `entries` and `list` in `toCompactList`. Tested: every expected output in `GraphRepresentationDemo` and `BfsDemo`, 500 random graphs against the matrix (hasEdge, sorted neighbours, edgeCount, BFS order: 0 failures), 300 random digraphs for in/out degree, 500 random graphs rebuilding each list from the compact array (0 failures), path of 100000 |
| `GraphSearch.java` | Graph Traversals (lectures 7 to 10), BFS and DFS code complete. `static int[] bfs(Graph g, int start)`, written against the `Graph` interface so it runs on the matrix and the list. Your code: the lecture's queue BFS with `boolean[] visited` (length n + 1) and `Queue<Integer>` (`ArrayDeque`); a vertex is marked when it goes into the queue (so it is queued once) and put in `order` when it comes out (the lecture prints on the way in; FIFO makes both orders the same); returns `Arrays.copyOf(order, count)`, so only reachable vertices. `Deque` changed to `Queue` and `poll()` to `remove()`. `null` graph throws `NullPointerException`, start outside 1..n throws `IllegalArgumentException`. Tested on the matrix: every matrix case in `BfsDemo`'s comments, one vertex, isolated vertex, directed, complete graph K300 (each vertex once), path of 5000 from the middle, 500 random graphs against a reference BFS (0 failures). Lectures 9 and 10 (DFS), code complete. Your code: `checkStart(g, start)` (null check, then range; `bfs`, `dfs` and `dfsRecursive` all call it), `dfsRecursive(g, start)` (public wrapper plus private helper `dfsRecursive(g, u, visited, order, count)`: mark u, put it in `order`, recurse on each unvisited neighbour with `count = dfsRecursive(...)`, return count; first version dropped the returned count and never marked the start vertex, so it gave `[1]` and crashed on a directed cycle), `dfs(g, start)` (explicit `ArrayDeque` stack, mark on pop and skip if already visited, push `neighbors(u)` from the last index down so the smallest neighbour comes out first; first version marked on push like BFS, which is not a real DFS). Tested: every expected output in `DfsDemo`, directed cycle, one vertex, null and out-of-range start, path of 100000 (iterative fine, recursive overflows), 500 random graphs `dfs` vs `dfsRecursive` (0 failures), every order checked to be a valid DFS order |
| `GraphRepresentationDemo.java` | `main()` calls `demoMatrix()`, `demoList()`, `demoDirected()`, `demoErrors()` and `demoEmpty()`, with constants `UNDIRECTED_EDGES`, `DIRECTED_EDGES` and helpers `matrixOf`, `listOf`, `printError`. Expected output is in the comments above each method, and the real output matches it |
| `BfsDemo.java` | `main()` calls `demoBfsMatrix()`, `demoBfsEdgeOrder()`, `demoBfsDirected()`, `demoBfsNotConnected()`, `demoBfsErrors()`, `demoBfsLarge()` and `demoBfsRandomCheck()` (helper `roundFailures(random)`, `new Random(41)`), same constants and helpers as `GraphRepresentationDemo`. Expected output is in the comments above each method, and the real output matches it |
| `DfsDemo.java` | `main()` calls `demoDfsMatrix()`, `demoDfsTree()`, `demoDfsEdgeOrder()`, `demoDfsDirected()`, `demoDfsNotConnected()`, `demoDfsErrors()`, `demoDfsLarge()` and `demoDfsRandomCheck()` (helper `roundFailures(random)`, `new Random(42)`), with constants `UNDIRECTED_EDGES`, `DIRECTED_EDGES`, `TREE_EDGES` and helpers `matrixOf`, `pathOf`, `printError`. Expected output is in the comments above each method, and the real output matches it |
| `SimpleDisjointSet.java` | Disjoint Subsets (lecture 11), code complete. One `int[] parent` array, index 0 unused, a root holds -1. Your code: `checkVertex` (first version `v < 0`, so `find(0)` returned 0), `find` (walk up), `union` (roots first, then `parent[rootV] = rootU`, false if same root; first versions joined the vertices instead of the roots, which split sets), `sameSet`, `depth` (first version looped on `sameSet` and hung on vertex 0). Also: `checkVertex` written as `v < 1 || v > size()`, removed the extra checks in `sameSet` |
| `DisjointSet.java` | Disjoint Subsets - Improvements (lecture 12), code complete. A root holds minus its set size. Your code: `checkVertex`, `find` (collapsing, two passes; first version walked the path without setting `parent[v] = root`), `union` (weighted: compares `Math.abs(parent[root])`, smaller set goes under the bigger one, equal sizes rootV under rootU, `setCount--`; first version compared vertex numbers, never linked the losing root and had no same-root check), `sameSet`, `depth` (no collapsing). Also: `setSize` returns `-parent[find(v)]` (your version subtracted 1). Tested: every expected output in `DisjointSetDemo`, 500 random rounds against a reference (return value, whole array, setCount: 0 failures), chain of 100000 (max depth 1) |
| `GraphCycles.java` | Disjoint Subsets (lecture 11). `static boolean hasCycle(int vertexCount, int[][] edges)` for undirected graphs: one `DisjointSet`, `union` returns false on the edge that closes a cycle. Self loop and `(1,2) (2,1)` count as cycles |
| `DisjointSetDemo.java` | Lectures 11 and 12. `main()` calls `demoSimple()`, `demoSimpleChain()`, `demoWeightedUnion()`, `demoCollapsingFind()`, `demoCycle()`, `demoErrors()`, `demoLarge()` and `demoRandomCheck()` (helper `roundFailures(random)`, `new Random(42)`). Expected output is in the comments above each method, and the real output matches it (47 lines) |

[Back to all modules](../../README.md)
