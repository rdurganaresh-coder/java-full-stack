<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #684 — Redundant Connection

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#684** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution0684_RedundantConnection_Approach1.java`](./Solution0684_RedundantConnection_Approach1.java) · [`Solution0684_RedundantConnection_Approach2.java`](./Solution0684_RedundantConnection_Approach2.java) · [`Solution0684_RedundantConnection_Approach3.java`](./Solution0684_RedundantConnection_Approach3.java) | [Open Problem](https://leetcode.com/problems/redundant-connection/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In this problem, a tree is an **undirected graph** that is connected and has no cycles.

You are given a graph that started as a tree with `n` nodes labeled from `1` to `n`, with one additional edge added. The added edge has two **different** vertices chosen from `1` to `n`, and was not an edge that already existed. The graph is represented as an array `edges` of length `n` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the graph.

Return _an edge that can be removed so that the resulting graph is a tree of_`n` _nodes_. If there are multiple answers, return the answer that occurs last in the input.

**Example 1:**

![](./images/lc_0684_redundant_connection_img1.jpg)
    
    
    **Input:** edges = [[1,2],[1,3],[2,3]]
    **Output:** [2,3]
    

**Example 2:**

![](./images/lc_0684_redundant_connection_img2.jpg)
    
    
    **Input:** edges = [[1,2],[2,3],[3,4],[1,4],[1,5]]
    **Output:** [1,4]
    

**Constraints:**

  * `n == edges.length`
  * `3 <= n <= 1000`
  * `edges[i].length == 2`
  * `1 <= a_i < b_i <= edges.length`
  * `a_i != b_i`
  * There are no repeated edges.
  * The given graph is connected.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0684_RedundantConnection_Approach1.java`](./Solution0684_RedundantConnection_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

In this problem, the redundant edge will be the one that links together an already-linked graph. To determine whether already-seen segments of the graph have been connected, we can use a simple **union-find** (**UF**) implementation to keep track of the different segments.

With **UF**, we must define two functions: **union** and **find**. The **find** function will **recursively** trace a node\'s lineage back to its ultimate parent and update its value in the parent array (**par**), providing a shortcut for the next link.

The **union** function merges two segments by assigning the ultimate parent of one segment to another.

We can iterate through **edges** and **find** both vertices of the edge to see if they belong to the same segment. If so, we\'ve located our redundant edge and can **return** it. If not, we should merge the two different segments with **union**.

 - _**Time Complexity: O(N)** where **N** is the length of **edges**_
 - _**Space Complexity: O(N)** for **par** and the recursion stack_

---

**Javascript Code**

The best result for the code below is **76ms / 41.2MB** (beats 98% / 44%).

---

**Python Code**

The best result for the code below is **44ms / 14.6MB** (beats 99% / 95%).

---

**Java Code**

The best result for the code below is **0ms / 39.2MB** (beats 100% / 70%).

---

**C++ Code**

The best result for the code below is **4ms / 8.7MB** (beats 98% / 83%).

_Explanation source: [original post](https://leetcode.com/problems/redundant-connection/solutions/1295728/)_

```java
import java.util.*;

public class Solution0684_RedundantConnection_Approach1 {

    // Performs DFS and returns true if there's a path between src and target.
    private boolean isConnected(
        int src,
        int target,
        boolean[] visited,
        List<Integer>[] adjList
    ) {
        visited[src] = true;

        if (src == target) {
            return true;
        }

        boolean isFound = false;
        for (int adj : adjList[src]) {
            if (!visited[adj]) {
                isFound = isFound || isConnected(adj, target, visited, adjList);
            }
        }

        return isFound;
    }

    public int[] findRedundantConnection(int[][] edges) {
        int N = edges.length;

        List<Integer>[] adjList = new ArrayList[N];
        for (int i = 0; i < N; i++) {
            adjList[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            boolean[] visited = new boolean[N];

            // If DFS returns true, we will return the edge.
            if (isConnected(edge[0] - 1, edge[1] - 1, visited, adjList)) {
                return new int[] { edge[0], edge[1] };
            }

            adjList[edge[0] - 1].add(edge[1] - 1);
            adjList[edge[1] - 1].add(edge[0] - 1);
        }

        return new int[] {};
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0684_RedundantConnection_Approach2.java`](./Solution0684_RedundantConnection_Approach2.java)

```java
import java.util.*;

public class Solution0684_RedundantConnection_Approach2 {

    int cycleStart = -1;

    // Perform the DFS and store a node in the cycle as cycleStart.
    private void DFS(
        int src,
        boolean[] visited,
        List<Integer>[] adjList,
        int[] parent
    ) {
        visited[src] = true;

        for (int adj : adjList[src]) {
            if (!visited[adj]) {
                parent[adj] = src;
                DFS(adj, visited, adjList, parent);
                // If the node is visited and the parent is different then the
                // node is part of the cycle.
            } else if (adj != parent[src] && cycleStart == -1) {
                cycleStart = adj;
                parent[adj] = src;
            }
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        int N = edges.length;

        boolean[] visited = new boolean[N];
        int[] parent = new int[N];
        Arrays.fill(parent, -1);

        List<Integer>[] adjList = new ArrayList[N];
        for (int i = 0; i < N; i++) {
            adjList[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            adjList[edge[0] - 1].add(edge[1] - 1);
            adjList[edge[1] - 1].add(edge[0] - 1);
        }

        DFS(0, visited, adjList, parent);

        Map<Integer, Integer> cycleNodes = new HashMap<>();
        int node = cycleStart;
        // Start from the cycleStart node and backtrack to get all the nodes in
        // the cycle. Mark them all in the map.
        do {
            cycleNodes.put(node, 1);
            node = parent[node];
        } while (node != cycleStart);

        // If both nodes of the edge were marked as cycle nodes then this edge
        // can be removed.
        for (int i = edges.length - 1; i >= 0; i--) {
            if (
                cycleNodes.containsKey(edges[i][0] - 1) &&
                cycleNodes.containsKey(edges[i][1] - 1)
            ) {
                return edges[i];
            }
        }

        return new int[] {}; // This line should theoretically never be reached
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0684_RedundantConnection_Approach3.java`](./Solution0684_RedundantConnection_Approach3.java)

```java
import java.util.*;

public class Solution0684_RedundantConnection_Approach3 {

    class DSU {

        private int N;
        private int[] size;
        private int[] representative;

        // Initialize DSU class, size of each component will be one and each node
        // will be representative of it's own.
        public DSU(int N) {
            this.N = N;
            size = new int[N];
            representative = new int[N];

            for (int node = 0; node < N; node++) {
                size[node] = 1;
                representative[node] = node;
            }
        }

        // Returns the ultimate representative of the node.
        public int find(int node) {
            if (representative[node] == node) {
                return node;
            }

            return representative[node] = find(representative[node]);
        }

        // Returns true if node nodeOne and nodeTwo belong to different component and update the
        // representatives accordingly, otherwise returns false.
        public boolean doUnion(int nodeOne, int nodeTwo) {
            nodeOne = find(nodeOne);
            nodeTwo = find(nodeTwo);

            if (nodeOne == nodeTwo) {
                return false;
            } else {
                if (size[nodeOne] > size[nodeTwo]) {
                    representative[nodeTwo] = nodeOne;
                    size[nodeOne] += size[nodeTwo];
                } else {
                    representative[nodeOne] = nodeTwo;
                    size[nodeTwo] += size[nodeOne];
                }
                return true;
            }
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        int N = edges.length;

        DSU dsu = new DSU(N);
        for (int[] edge : edges) {
            // If union returns false, we know the nodes are already connected
            // and hence we can return this edge.
            if (!dsu.doUnion(edge[0] - 1, edge[1] - 1)) {
                return edge;
            }
        }

        return new int[] {}; // This line should theoretically never be reached
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0684_RedundantConnection_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0684_redundant_connection/java/Solution0684_RedundantConnection_Approach1Test.java)
- [`Solution0684_RedundantConnection_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0684_redundant_connection/java/Solution0684_RedundantConnection_Approach2Test.java)
- [`Solution0684_RedundantConnection_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0684_redundant_connection/java/Solution0684_RedundantConnection_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
