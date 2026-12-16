<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2737 — Find the Closest Marked Node

### *Graphs & Shortest Path · Array, Graph Theory, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2737** | 🟡 Medium | Array, Graph Theory, Heap (Priority Queue), Shortest Path | [`Solution2737_FindTheClosestMarkedNode_Approach1.java`](./Solution2737_FindTheClosestMarkedNode_Approach1.java) · [`Solution2737_FindTheClosestMarkedNode_Approach2.java`](./Solution2737_FindTheClosestMarkedNode_Approach2.java) · [`Solution2737_FindTheClosestMarkedNode_Approach3.java`](./Solution2737_FindTheClosestMarkedNode_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-closest-marked-node/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/find-the-closest-marked-node/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2737_FindTheClosestMarkedNode_Approach1.java`](./Solution2737_FindTheClosestMarkedNode_Approach1.java)

```java
import java.util.*;

public class Solution2737_FindTheClosestMarkedNode_Approach1 {

    public int minimumDistance(
        int n,
        List<List<Integer>> edges,
        int s,
        int[] marked
    ) {
        // Convert marked array to set for O(1) lookups
        Set<Integer> markSet = new HashSet<>();
        for (int node : marked) {
            markSet.add(node);
        }

        // Build adjacency list representation of the graph
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> edge : edges) {
            adj.get(edge.get(0)).add(new int[] { edge.get(1), edge.get(2) });
        }

        // Initialize distance array with infinity values
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;

        // Min heap prioritized by distance
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );
        minHeap.offer(new int[] { 0, s });

        // Dijkstra's algorithm
        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int node = current[1];
            int distance = current[0];

            // Found a marked node, return its distance
            if (markSet.contains(node)) {
                return dist[node];
            }

            // Explore neighbors
            for (int[] edge : adj.get(node)) {
                int nextNode = edge[0];
                int weight = edge[1];
                int newDist = distance + weight;

                // If we found a shorter path, update and add to the priority queue
                if (newDist < dist[nextNode]) {
                    dist[nextNode] = newDist;
                    minHeap.offer(new int[] { newDist, nextNode });
                }
            }
        }

        // No path found to any marked node
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2737_FindTheClosestMarkedNode_Approach2.java`](./Solution2737_FindTheClosestMarkedNode_Approach2.java)

```java
import java.util.*;

public class Solution2737_FindTheClosestMarkedNode_Approach2 {

    public int minimumDistance(
        int n,
        List<List<Integer>> edges,
        int s,
        int[] marked
    ) {
        // Initialize distances array with maximum values
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;

        // Bellman-Ford algorithm: relax edges n-1 times
        for (int iter = 0; iter < n - 1; iter++) {
            for (List<Integer> edge : edges) {
                int from = edge.get(0);
                int to = edge.get(1);
                int weight = edge.get(2);

                // Relaxation step: if we can improve the path to 'to' via 'from'
                if (
                    dist[from] != Integer.MAX_VALUE &&
                    dist[from] + weight < dist[to]
                ) {
                    dist[to] = dist[from] + weight;
                }
            }
        }

        // Find minimum distance to any marked node
        int minDist = Integer.MAX_VALUE;
        for (int node : marked) {
            if (dist[node] < minDist) {
                minDist = dist[node];
            }
        }

        // Return -1 if no path exists, otherwise return the minimum distance
        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2737_FindTheClosestMarkedNode_Approach3.java`](./Solution2737_FindTheClosestMarkedNode_Approach3.java)

```java
import java.util.*;

public class Solution2737_FindTheClosestMarkedNode_Approach3 {

    public int minimumDistance(
        int n,
        List<List<Integer>> edges,
        int s,
        int[] marked
    ) {
        // Adjacency list representation
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Build the graph
        for (List<Integer> edge : edges) {
            int from = edge.get(0);
            int to = edge.get(1);
            int weight = edge.get(2);
            graph.get(from).add(new int[] { to, weight });
        }

        // Distance array
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(s);

        // Track nodes in queue
        boolean[] inQueue = new boolean[n];
        inQueue[s] = true;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            inQueue[current] = false;

            // Explore neighbors
            for (int[] next : graph.get(current)) {
                int nextNode = next[0];
                int weight = next[1];

                // Relaxation step
                if (dist[nextNode] > dist[current] + weight) {
                    dist[nextNode] = dist[current] + weight;

                    // Add to queue if not already in queue
                    if (!inQueue[nextNode]) {
                        queue.offer(nextNode);
                        inQueue[nextNode] = true;
                    }
                }
            }
        }

        // Find minimum distance to any marked node
        int minDist = Integer.MAX_VALUE;
        for (int node : marked) {
            minDist = Math.min(minDist, dist[node]);
        }

        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2737_FindTheClosestMarkedNode_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2737_find_the_closest_marked_node/java/Solution2737_FindTheClosestMarkedNode_Approach1Test.java)
- [`Solution2737_FindTheClosestMarkedNode_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2737_find_the_closest_marked_node/java/Solution2737_FindTheClosestMarkedNode_Approach2Test.java)
- [`Solution2737_FindTheClosestMarkedNode_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2737_find_the_closest_marked_node/java/Solution2737_FindTheClosestMarkedNode_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
