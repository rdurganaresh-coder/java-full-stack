<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2204 — Distance to a Cycle in Undirected Graph

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2204** | 🔴 Hard | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort | [`Solution2204_DistanceToACycleInUndirectedGraph_Approach1.java`](./Solution2204_DistanceToACycleInUndirectedGraph_Approach1.java) · [`Solution2204_DistanceToACycleInUndirectedGraph_Approach2.java`](./Solution2204_DistanceToACycleInUndirectedGraph_Approach2.java) | [Open Problem](https://leetcode.com/problems/distance-to-a-cycle-in-undirected-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/distance-to-a-cycle-in-undirected-graph/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2204_DistanceToACycleInUndirectedGraph_Approach1.java`](./Solution2204_DistanceToACycleInUndirectedGraph_Approach1.java)

```java
import java.util.*;

public class Solution2204_DistanceToACycleInUndirectedGraph_Approach1 {

    // DFS to detect cycle nodes and mark them in `isInCycle`
    public boolean detectCycleNodes(
        int currentNode,
        List<List<Integer>> adjacencyList,
        boolean[] isInCycle,
        boolean[] visited,
        int[] parent
    ) {
        visited[currentNode] = true; // Mark current node as visited
        for (int neighbor : adjacencyList.get(currentNode)) {
            if (!visited[neighbor]) {
                parent[neighbor] = currentNode; // Set parent for backtracking
                if (
                    detectCycleNodes(
                        neighbor,
                        adjacencyList,
                        isInCycle,
                        visited,
                        parent
                    )
                ) return true; // Return true if cycle detected
            } else if (parent[currentNode] != neighbor) { // Cycle detected
                isInCycle[neighbor] = true; // Mark the start of the cycle
                int tempNode = currentNode;
                // Backtrack to mark all nodes in the cycle
                while (tempNode != neighbor) {
                    isInCycle[tempNode] = true;
                    tempNode = parent[tempNode];
                }
                return true;
            }
        }
        return false; // No cycle found in this path
    }

    // DFS to calculate distances from cycle nodes
    public void calculateDistances(
        int currentNode,
        int currentDistance,
        List<List<Integer>> adjacencyList,
        int[] distances,
        boolean[] visited,
        boolean[] isInCycle
    ) {
        distances[currentNode] = currentDistance; // Set distance for current node
        visited[currentNode] = true; // Mark node as visited
        for (int neighbor : adjacencyList.get(currentNode)) {
            if (visited[neighbor]) continue; // Skip if already visited
            int newDistance = isInCycle[neighbor] ? 0 : currentDistance + 1; // Reset if on cycle
            calculateDistances(
                neighbor,
                newDistance,
                adjacencyList,
                distances,
                visited,
                isInCycle
            );
        }
    }

    public int[] distanceToCycle(int n, int[][] edges) {
        boolean[] isInCycle = new boolean[n];
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];
        int[] distances = new int[n];
        List<List<Integer>> adjacencyList = new ArrayList<>();

        // Initialize adjacency list
        for (int i = 0; i < n; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        // Build adjacency list for the graph
        for (int[] edge : edges) {
            adjacencyList.get(edge[0]).add(edge[1]);
            adjacencyList.get(edge[1]).add(edge[0]);
        }

        // Detect and mark cycle nodes
        detectCycleNodes(0, adjacencyList, isInCycle, visited, parent);

        // Reset visited array before distance calculation
        Arrays.fill(visited, false);

        // Calculate distances starting from any cycle node
        for (int i = 0; i < n; i++) {
            if (isInCycle[i]) {
                calculateDistances(
                    i,
                    0,
                    adjacencyList,
                    distances,
                    visited,
                    isInCycle
                );
                break; // Only need to start from one cycle node
            }
        }
        return distances;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2204_DistanceToACycleInUndirectedGraph_Approach2.java`](./Solution2204_DistanceToACycleInUndirectedGraph_Approach2.java)

```java
import java.util.*;

public class Solution2204_DistanceToACycleInUndirectedGraph_Approach2 {

    public int[] distanceToCycle(int n, int[][] edges) {
        boolean[] isInCycle = new boolean[n];
        Arrays.fill(isInCycle, true); // 'isInCycle' is initially true for all nodes
        boolean[] visited = new boolean[n];
        int[] degree = new int[n];
        int[] distances = new int[n];
        List<List<Integer>> adjacencyList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        // Build the adjacency list and calculate node degrees
        for (int[] edge : edges) {
            adjacencyList.get(edge[0]).add(edge[1]);
            adjacencyList.get(edge[1]).add(edge[0]);
            degree[edge[0]]++;
            degree[edge[1]]++;
        }

        Queue<Integer> nodeQueue = new LinkedList<>();

        // Start by adding all leaf nodes (degree 1) to the queue
        for (int i = 0; i < n; i++) {
            if (degree[i] == 1) {
                nodeQueue.add(i);
            }
        }

        // Perform BFS to remove nodes with degree 1, progressively reducing the graph
        while (!nodeQueue.isEmpty()) {
            int currentNode = nodeQueue.poll();
            isInCycle[currentNode] = false; // Mark the node as not in the cycle

            // Update the degree of neighbors and add them to the queue if their degree becomes 1
            for (int neighbor : adjacencyList.get(currentNode)) {
                degree[neighbor]--;
                if (degree[neighbor] == 1) {
                    nodeQueue.add(neighbor);
                }
            }
        }

        // Add all cycle nodes to the queue and mark them as visited
        for (int currentNode = 0; currentNode < n; currentNode++) {
            if (isInCycle[currentNode]) {
                nodeQueue.add(currentNode);
                visited[currentNode] = true;
            }
        }

        // BFS to calculate distances from cycle nodes
        int currentDistance = 0;
        while (!nodeQueue.isEmpty()) {
            int queueSize = nodeQueue.size(); // Track number of nodes to process at this distance level
            for (int i = 0; i < queueSize; i++) {
                int currentNode = nodeQueue.poll();
                distances[currentNode] = currentDistance; // Set the distance for the current node

                // Add unvisited neighbors to the queue
                for (int neighbor : adjacencyList.get(currentNode)) {
                    if (visited[neighbor]) continue;
                    nodeQueue.add(neighbor);
                    visited[neighbor] = true;
                }
            }
            currentDistance++; // Increment distance after processing all nodes at the current level
        }

        return distances;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2204_DistanceToACycleInUndirectedGraph_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2204_distance_to_a_cycle_in_undirected_graph/java/Solution2204_DistanceToACycleInUndirectedGraph_Approach1Test.java)
- [`Solution2204_DistanceToACycleInUndirectedGraph_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2204_distance_to_a_cycle_in_undirected_graph/java/Solution2204_DistanceToACycleInUndirectedGraph_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
