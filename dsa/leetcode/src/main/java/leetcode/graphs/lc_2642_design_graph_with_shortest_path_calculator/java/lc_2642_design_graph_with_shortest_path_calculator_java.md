<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2642 — Design Graph With Shortest Path Calculator

### *Graphs & Shortest Path · Graph Theory, Design, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2642** | 🔴 Hard | Graph Theory, Design, Heap (Priority Queue), Shortest Path | [`Solution2642_DesignGraphWithShortestPathCalculator_Approach1.java`](./Solution2642_DesignGraphWithShortestPathCalculator_Approach1.java) · [`Solution2642_DesignGraphWithShortestPathCalculator_Approach2.java`](./Solution2642_DesignGraphWithShortestPathCalculator_Approach2.java) | [Open Problem](https://leetcode.com/problems/design-graph-with-shortest-path-calculator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **directed weighted** graph that consists of `n` nodes numbered from `0` to `n - 1`. The edges of the graph are initially represented by the given array `edges` where `edges[i] = [from_i, to_i, edgeCost_i]` meaning that there is an edge from `from_i` to `to_i` with the cost `edgeCost_i`.

Implement the `Graph` class:

  * `Graph(int n, int[][] edges)` initializes the object with `n` nodes and the given edges.
  * `addEdge(int[] edge)` adds an edge to the list of edges where `edge = [from, to, edgeCost]`. It is guaranteed that there is no edge between the two nodes before adding this one.
  * `int shortestPath(int node1, int node2)` returns the **minimum** cost of a path from `node1` to `node2`. If no path exists, return `-1`. The cost of a path is the sum of the costs of the edges in the path.



**Example 1:**

![](./images/lc_2642_design_graph_with_shortest_path_calculator_img1.png)
    
    
    **Input**
    ["Graph", "shortestPath", "shortestPath", "addEdge", "shortestPath"]
    [[4, [[0, 2, 5], [0, 1, 2], [1, 2, 1], [3, 0, 3]]], [3, 2], [0, 3], [[1, 3, 4]], [0, 3]]
    **Output**
    [null, 6, -1, null, 6]
    
    **Explanation**
    Graph g = new Graph(4, [[0, 2, 5], [0, 1, 2], [1, 2, 1], [3, 0, 3]]);
    g.shortestPath(3, 2); // return 6. The shortest path from 3 to 2 in the first diagram above is 3 -> 0 -> 1 -> 2 with a total cost of 3 + 2 + 1 = 6.
    g.shortestPath(0, 3); // return -1. There is no path from 0 to 3.
    g.addEdge([1, 3, 4]); // We add an edge from node 1 to node 3, and we get the second diagram above.
    g.shortestPath(0, 3); // return 6. The shortest path from 0 to 3 now is 0 -> 1 -> 3 with a total cost of 2 + 4 = 6.
    

**Constraints:**

  * `1 <= n <= 100`
  * `0 <= edges.length <= n * (n - 1)`
  * `edges[i].length == edge.length == 3`
  * `0 <= from_i, to_i, from, to, node1, node2 <= n - 1`
  * `1 <= edgeCost_i, edgeCost <= 10^6`
  * There are no repeated edges and no self-loops in the graph at any point.
  * At most `100` calls will be made for `addEdge`.
  * At most `100` calls will be made for `shortestPath`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2642_DesignGraphWithShortestPathCalculator_Approach1.java`](./Solution2642_DesignGraphWithShortestPathCalculator_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Description**

The task today is implementing a **Graph** class to handle a directed **weighted** graph consisting of `n` nodes `(numbered from 0 to n - 1)`and a set of initial edges. The edges are represented by a given array edges, where `edges[i] = [fromi, toi, edgeCosti]` indicates that there is an edge **from** node `fromi` **to** node `toi` with a **cost** of `edgeCosti`.

- The Graph class have the following **functionalities**:
    - **Initialization**: `Graph(int n, int[][] edges)`: Initializes the graph with `n` nodes and the provided set of edges.
    - **Edge Addition**: `addEdge(int[] edge):` **Adds** a new edge to the graph. The parameter edge is of the form `[from, to, edgeCost]`.
    - **Shortest Path Calculation**: `int shortestPath(int node1, int node2)`: Returns the **minimum** cost of a path from node `node1` to node `node2`. If no path exists between the specified nodes, the function should return `-1`.

- **Constraints:**
    - The graph is **directed** and **weighted**.
    - There is **no duplicated** edge between any two node and **no self-loops**.
    - The **cost** of a path is defined as the sum of the costs of the edges in that path.
    - $1 <= n <= 100$
    - $0 <= edges.length <= n * (n - 1)$
    - $edges[i].length == edge.length == 3$
    - $0 <= fromi, toi, from, to, node1, node2 <= n - 1$
    - $1 <= edgeCosti, edgeCost <= 10^6$

---

**Intuition**

Hello There\uD83D\uDE04
Let\'s take a look\uD83D\uDC40 on our interesting problem\uD83D\uDE80

Our problem says that we have a special class called **Graph** and we want to **implement** its methods to `make a graph`, `add edges` freely to it and `calculate shortest path` between any two nodes.
our **bottleneck** function will be to find the shortest path between any two node.\uD83E\uDD14

But for my I don\'t think it is a hard problem.\uD83D\uDE03\uD83D\uDCAA

- Let\'s focus on **two important** things:\uD83E\uDD29
    - We want to find a **path** between two nodes.
    - We want to **minimize** the cost of the path.

It looks like something that **Dijkstra\'s Algorithm** can solve, our hero today\uD83E\uDDB8\u200D\u2642\uFE0F!

But what is **DIJKSTRA** ?!!\uD83E\uDD28
Dijkstra\'s Algorithm is an algorithm to find the **shortest** path between two nodes in a **graph** or two cells in a **matrix** or any problem that can be represented as a graph.\uD83D\uDCC8

It\'s part of a **family** of algorithms designed to uncover the shortest path between nodes or cells **like** BFS, Bellman-Ford Algorithm, Floyd-Warsahll Algorithm. Each algorithm has its **unique** applications.

- Let\'s focus on Dijkstra\'s Algorithm:
    - **Nature:** It\'s a single-source, multiple-destination algorithm. In simpler terms, it pinpoints the shortest path from a starting node to any other node in our graph.
    - **Constraints:** Dijkstra\'s Algorithm is suitable for graphs or problems featuring **positive** weights. If we encounter **negative** weights, we\'d choose alternative algorithms such as `Bellman-Ford`.

And there you have it! Dijkstra\'s Algorithm is the **key** \uD83D\uDDDDto our problem, well-known for tackling precisely these types of challenges.

We will **construct** our graph simply like any other graph problem and when we are required to **calculate** shortest path between two nodes we will call our svaior **Dijkstra\'s Algorithm**.

And this is the solution for our today\'S problem I hope that you understood it\uD83D\uDE80\uD83D\uDE80

---

**Approach**

1. **Graph Initialization:**
    - Initializes the adjacency list by resizing it to the number of nodes and populates it with edges.
2. **Adding an Edge:**
   - Appends a new edge to the adjacency list based on the input vector `edge` representing the edge information.
3. **Finding Shortest Path:**
   - Calls the private `dijkstra` method to find the shortest path between two nodes (`node1` and `node2`) using **Dijkstra\'s algorithm**.
4. **Dijkstra\'s Algorithm Implementation:**
   - Uses a **priority queue** to efficiently retrieve the node with the **minimum** distance.
   - The algorithm **updates** distances and **explores** neighbors until it finds the target node or completes the traversal.
   - Returns the **minimum** distance or `-1` if no path exists.

---

**Complexity**

**Time complexity**

- **Graph(int n, int[][] edges):** $O(E)$
    - Initialization will require to loop over the edges to add them to the adjacent list which cost `O(E)`.
- **addEdge(int[] edge):** $O(1)$
    - It is only constant time since we simply add the edge to the adjacent list.
- **Shortest Path Calculation:** $O(V + E * log(E))$
    - Since initializing the `distances` vector is **linear** operation with length `V` for all the elements and priority queue will cost `log(E)` in the single time to be called since it can have atmost `E` edges and at worst complexity it will be called for `E` time.

**Space complexity**

- **The graph class:** $O(V + E)$
    - Since the class will store **adjacency list** all the time for the graph which contains of `N` vectors for each node and all vectors have `E` elements.
- **Graph(int n, int[][] edges):** $O(1)$
    - Doesn\'t require any additional space than the adjacency list to be called.
- **addEdge(int[] edge):** $O(1)$
    - Doesn\'t require any additional space to add an edge.
- **Shortest Path Calculation:** $O(E)$
    - The** priority queue** of the Dijkstra Algorithm will store at most `E` edges in it so the space complexity when calling this function is `O(E)`.

> Where V is number of nodes and E is number of edges.

---

_Explanation source: [original post](https://leetcode.com/problems/design-graph-with-shortest-path-calculator/solutions/4274432/)_

```java
import java.util.*;

public class Solution2642_DesignGraphWithShortestPathCalculator_Approach1 {
    class Graph {
        List<List<Pair<Integer, Integer>>> adjList;
        public Graph(int n, int[][] edges) {
            adjList = new ArrayList<>();
            for (int i = 0; i < n; i++)
                adjList.add(new ArrayList<>());
            for (int[] e : edges)
                adjList.get(e[0]).add(new Pair<>(e[1], e[2]));
        }
    
        public void addEdge(int[] edge) {
            adjList.get(edge[0]).add(new Pair<>(edge[1], edge[2]));
        }
    
        public int shortestPath(int node1, int node2) {
            int n = adjList.size();
            var pq = new PriorityQueue<List<Integer>>(Comparator.comparingInt(list -> list.get(0)));
            int[] costForNode = new int[n];
            Arrays.fill(costForNode, Integer.MAX_VALUE);
            costForNode[node1] = 0;
            pq.offer(Arrays.asList(0, node1));
    
            while (!pq.isEmpty()) {
                var curr = pq.poll();
                int currCost = curr.get(0);
                int currNode = curr.get(1);
    
                if (currCost > costForNode[currNode]) {
                    continue;
                }
                if (currNode == node2) {
                    return currCost;
                }
                for (var neighbor : adjList.get(currNode)) {
                    int neighborNode = neighbor.getKey();
                    int cost = neighbor.getValue();
                    int newCost = currCost + cost;
    
                    if (newCost < costForNode[neighborNode]) {
                        costForNode[neighborNode] = newCost;
                        pq.offer(Arrays.asList(newCost, neighborNode));
                    }
                }
            }
    
            return -1;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2642_DesignGraphWithShortestPathCalculator_Approach2.java`](./Solution2642_DesignGraphWithShortestPathCalculator_Approach2.java)

```java
import java.util.*;

public class Solution2642_DesignGraphWithShortestPathCalculator_Approach2 {
    class Graph {
        private int[][] adjMatrix;
    
        public Graph(int n, int[][] edges) {
            adjMatrix = new int[n][n];
            Arrays.stream(adjMatrix).forEach(row -> Arrays.fill(row, (int)1e9));
            for (int[] e : edges) {
                adjMatrix[e[0]][e[1]] = e[2];
            }
            for (int i = 0; i < n; i++) {
                adjMatrix[i][i] = 0;
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int k = 0; k < n; k++) {
                        adjMatrix[j][k] = Math.min(adjMatrix[j][k], 
                                                   adjMatrix[j][i] +
                                                   adjMatrix[i][k]);
                    }
                }
            }
        }
    
        public void addEdge(int[] edge) {
            int n = adjMatrix.length;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    adjMatrix[i][j] = Math.min(adjMatrix[i][j],
                                               adjMatrix[i][edge[0]] +
                                               adjMatrix[edge[1]][j] +
                                               edge[2]);
                }
            }
        }
    
        public int shortestPath(int node1, int node2) {
            if (adjMatrix[node1][node2] == (int)1e9)
                return -1;
            return adjMatrix[node1][node2];
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2642_DesignGraphWithShortestPathCalculator_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2642_design_graph_with_shortest_path_calculator/java/Solution2642_DesignGraphWithShortestPathCalculator_Approach1Test.java)
- [`Solution2642_DesignGraphWithShortestPathCalculator_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2642_design_graph_with_shortest_path_calculator/java/Solution2642_DesignGraphWithShortestPathCalculator_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
