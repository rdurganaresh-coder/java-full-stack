<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3108 — Minimum Cost Walk in Weighted Graph

### *Bit Manipulation & Math · Array, Bit Manipulation, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3108** | 🔴 Hard | Array, Bit Manipulation, Union-Find, Graph Theory | [`Solution3108_MinimumCostWalkInWeightedGraph_Approach1.java`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach1.java) · [`Solution3108_MinimumCostWalkInWeightedGraph_Approach2.java`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach2.java) · [`Solution3108_MinimumCostWalkInWeightedGraph_Approach3.java`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-walk-in-weighted-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected weighted graph with `n` vertices labeled from `0` to `n - 1`.

You are given the integer `n` and an array `edges`, where `edges[i] = [u_i, v_i, w_i]` indicates that there is an edge between vertices `u_i` and `v_i` with a weight of `w_i`.

A walk on a graph is a sequence of vertices and edges. The walk starts and ends with a vertex, and each edge connects the vertex that comes before it and the vertex that comes after it. It's important to note that a walk may visit the same edge or vertex more than once.

The **cost** of a walk starting at node `u` and ending at node `v` is defined as the bitwise `AND` of the weights of the edges traversed during the walk. In other words, if the sequence of edge weights encountered during the walk is `w_0, w_1, w_2, ..., w_k`, then the cost is calculated as `w_0 & w_1 & w_2 & ... & w_k`, where `&` denotes the bitwise `AND` operator.

You are also given a 2D array `query`, where `query[i] = [s_i, t_i]`. For each query, you need to find the minimum cost of the walk starting at vertex `s_i` and ending at vertex `t_i`. If there exists no such walk, the answer is `-1`.

Return _the array_`answer` _, where_`answer[i]`_denotes the**minimum** cost of a walk for query _`i`.

**Example 1:**

**Input:** n = 5, edges = [[0,1,7],[1,3,7],[1,2,1]], query = [[0,3],[3,4]]

**Output:** [1,-1]

**Explanation:**

![](./images/lc_3108_minimum_cost_walk_in_weighted_graph_img1.png)

To achieve the cost of 1 in the first query, we need to move on the following edges: `0->1` (weight 7), `1->2` (weight 1), `2->1` (weight 1), `1->3` (weight 7).

In the second query, there is no walk between nodes 3 and 4, so the answer is -1.

**Example 2:**

**Input:** n = 3, edges = [[0,2,7],[0,1,15],[1,2,6],[1,2,1]], query = [[1,2]]

**Output:** [0]

**Explanation:**

![](./images/lc_3108_minimum_cost_walk_in_weighted_graph_img2.png)

To achieve the cost of 0 in the first query, we need to move on the following edges: `1->2` (weight 1), `2->1` (weight 6), `1->2` (weight 1).

**Constraints:**

  * `2 <= n <= 10^5`
  * `0 <= edges.length <= 10^5`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i <= n - 1`
  * `u_i != v_i`
  * `0 <= w_i <= 10^5`
  * `1 <= query.length <= 10^5`
  * `query[i].length == 2`
  * `0 <= s_i, t_i <= n - 1`
  * `s_i != t_i`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3108_MinimumCostWalkInWeightedGraph_Approach1.java`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

The problem asks us to find the minimum cost walk between nodes for multiple queries, where cost is defined as the bitwise AND of all edge weights in the walk. The key insight is that **for any connected component, the minimum cost between any two nodes will be the bitwise AND of all edges that might be included in any possible walk.**

**Approach**

We use a modified `Union-Find` data structure that not only tracks connectivity between nodes but also maintains the minimum possible bitwise AND value for each connected component.
1. Initialize each node as its own component with an AND value of -1 (all bits set to 1 in binary).
2. Process each edge by:
    - Finding the root nodes of the components containing the edge's endpoints
    - Updating the target component's AND value with the edge weight
    - If the endpoints are in different components, merge them and combine their AND values
3. For each query (s, t):
    - If s and t are the same node, return 0
    - If s and t are not in the same component, return -1
    - Otherwise, return the AND value of their component

The beauty of this approach is that as we build the graph, we simultaneously calculate the minimum possible AND value for any potential walk between nodes in the same component.

**Complexity**

- Time complexity: `O(N + E + Q)`, where `E` is the number of edges and `Q` is the number of queries
    - Union-Find operations with path compression have nearly constant amortized time
    - We process each edge once and each query once

- Space complexity: `O(N)` for the parent array and the minimum path cost array

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-walk-in-weighted-graph/solutions/6557496/)_

```java
import java.util.*;

public class Solution3108_MinimumCostWalkInWeightedGraph_Approach1 {

    int[] parent;
    int[] depth;

    public int[] minimumCost(int n, int[][] edges, int[][] queries) {
        // Initialize the parent array with -1 as initially each node belongs to its own component
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = -1;

        depth = new int[n];

        // All values are initially set to the number with only 1s in its binary representation
        int[] componentCost = new int[n];
        for (int i = 0; i < n; i++) {
            componentCost[i] = Integer.MAX_VALUE;
        }

        // Construct the connected components of the graph
        for (int[] edge : edges) {
            union(edge[0], edge[1]);
        }

        // Calculate the cost of each component by performing bitwise AND of all edge weights in it
        for (int[] edge : edges) {
            int root = find(edge[0]);
            componentCost[root] &= edge[2];
        }

        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];

            // If the two nodes are in different connected components, return -1
            if (find(start) != find(end)) {
                answer[i] = -1;
            } else {
                // Find the root of the edge's component
                int root = find(start);
                // Return the precomputed cost of the component
                answer[i] = componentCost[root];
            }
        }
        return answer;
    }

    // Find function to return the root (representative) of a node's component
    private int find(int node) {
        // If the node is its own parent, it is the root of the component
        if (parent[node] == -1) return node;
        // Otherwise, recursively find the root and apply path compression
        return parent[node] = find(parent[node]);
    }

    // Union function to merge the components of two nodes
    private void union(int node1, int node2) {
        int root1 = find(node1);
        int root2 = find(node2);

        // If the two nodes are already in the same component, do nothing
        if (root1 == root2) return;

        // Union by depth: ensure the root of the deeper tree becomes the parent
        if (depth[root1] < depth[root2]) {
            int temp = root1;
            root1 = root2;
            root2 = temp;
        }

        // Merge the two components by making root1 the parent of root2
        parent[root2] = root1;

        // If both components had the same depth, increase the depth of the new root
        if (depth[root1] == depth[root2]) {
            depth[root1]++;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3108_MinimumCostWalkInWeightedGraph_Approach2.java`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach2.java)

```java
import java.util.*;

public class Solution3108_MinimumCostWalkInWeightedGraph_Approach2 {

    public int[] minimumCost(int n, int[][] edges, int[][] queries) {
        // Create the adjacency list of the graph
        List<List<int[]>> adjList = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>(2));
        }
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(new int[] { edge[1], edge[2] });
            adjList.get(edge[1]).add(new int[] { edge[0], edge[2] });
        }

        boolean[] visited = new boolean[n];

        // Array to store the component ID of each node
        int[] components = new int[n];
        List<Integer> componentCost = new ArrayList<>(n);

        int componentId = 0;

        // Perform BFS for each unvisited node to identify components and calculate their costs
        for (int node = 0; node < n; node++) {
            // If the node hasn't been visited, it's a new component
            if (!visited[node]) {
                // Get the component cost and mark all nodes in the component
                componentCost.add(
                    getComponentCost(
                        node,
                        adjList,
                        visited,
                        components,
                        componentId
                    )
                );
                // Increment the component ID for the next component
                componentId++;
            }
        }

        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];

            if (components[start] == components[end]) {
                // If they are in the same component, return the precomputed cost for the component
                answer[i] = componentCost.get(components[start]);
            } else {
                // If they are in different components, return -1
                answer[i] = -1;
            }
        }

        return answer;
    }

    // Helper function to calculate the cost of a component using BFS
    private int getComponentCost(
        int source,
        List<List<int[]>> adjList,
        boolean[] visited,
        int[] components,
        int componentId
    ) {
        Queue<Integer> nodesQueue = new LinkedList<>();

        // Initialize the component cost to the number that has only 1s in its binary representation
        int componentCost = Integer.MAX_VALUE;

        nodesQueue.offer(source);
        visited[source] = true;

        // Perform BFS to explore the component and calculate the cost
        while (!nodesQueue.isEmpty()) {
            int node = nodesQueue.poll();

            // Mark the node as part of the current component
            components[node] = componentId;

            // Explore all neighbors of the current node
            for (int[] neighbor : adjList.get(node)) {
                int weight = neighbor[1];
                // Update the component cost by performing a bitwise AND of the edge weights
                componentCost &= weight;

                // If the neighbor hasn't been visited, mark it as visited and add it to the queue
                if (visited[neighbor[0]]) continue;
                visited[neighbor[0]] = true;
                nodesQueue.offer(neighbor[0]);
            }
        }

        return componentCost;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3108_MinimumCostWalkInWeightedGraph_Approach3.java`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach3.java)

```java
import java.util.*;

public class Solution3108_MinimumCostWalkInWeightedGraph_Approach3 {

    public int[] minimumCost(int n, int[][] edges, int[][] queries) {
        // Create the adjacency list of the graph
        List<List<int[]>> adjList = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>(2));
        }
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(new int[] { edge[1], edge[2] });
            adjList.get(edge[1]).add(new int[] { edge[0], edge[2] });
        }

        boolean[] visited = new boolean[n];

        // Array to store the component ID of each node
        int[] components = new int[n];
        List<Integer> componentCost = new ArrayList<>(n);

        int componentId = 0;

        // Perform DFS for each unvisited node to identify components and calculate their costs
        for (int node = 0; node < n; node++) {
            // If the node hasn't been visited, it's a new component
            if (!visited[node]) {
                // Get the component cost and mark all nodes in the component
                componentCost.add(
                    getComponentCost(
                        node,
                        adjList,
                        visited,
                        components,
                        componentId
                    )
                );
                // Increment the component ID for the next component
                componentId++;
            }
        }

        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];

            if (components[start] == components[end]) {
                // If they are in the same component, return the precomputed cost for the component
                answer[i] = componentCost.get(components[start]);
            } else {
                // If they are in different components, return -1
                answer[i] = -1;
            }
        }

        return answer;
    }

    // Helper function to calculate the cost of a component using BFS
    private int getComponentCost(
        int node,
        List<List<int[]>> adjList,
        boolean[] visited,
        int[] components,
        int componentId
    ) {
        // Initialize the cost to the number that has only 1s in its
        // binary representation
        int currentCost = Integer.MAX_VALUE;

        // Mark the node as part of the current component
        components[node] = componentId;
        visited[node] = true;

        // Explore all neighbors of the current node
        for (int[] neighbor : adjList.get(node)) {
            int weight = neighbor[1];

            // Update the cost by performing a bitwise AND of the edge
            // weights
            currentCost &= weight;

            if (!visited[neighbor[0]]) {
                // Recursively calculate the cost of the rest of the component
                // and accumulate it into currentCost
                currentCost &= getComponentCost(
                    neighbor[0],
                    adjList,
                    visited,
                    components,
                    componentId
                );
            }
        }

        return currentCost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3108_MinimumCostWalkInWeightedGraph_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3108_minimum_cost_walk_in_weighted_graph/java/Solution3108_MinimumCostWalkInWeightedGraph_Approach1Test.java)
- [`Solution3108_MinimumCostWalkInWeightedGraph_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3108_minimum_cost_walk_in_weighted_graph/java/Solution3108_MinimumCostWalkInWeightedGraph_Approach2Test.java)
- [`Solution3108_MinimumCostWalkInWeightedGraph_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3108_minimum_cost_walk_in_weighted_graph/java/Solution3108_MinimumCostWalkInWeightedGraph_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
