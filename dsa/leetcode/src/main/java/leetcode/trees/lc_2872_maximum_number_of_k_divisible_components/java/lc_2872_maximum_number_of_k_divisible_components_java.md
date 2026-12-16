<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2872 — Maximum Number of K-Divisible Components

### *Trees & Tries · Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2872** | 🔴 Hard | Tree, Depth-First Search | [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach1.java`](./Solution2872_MaximumNumberOfKDivisibleComponents_Approach1.java) · [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach2.java`](./Solution2872_MaximumNumberOfKDivisibleComponents_Approach2.java) · [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach3.java`](./Solution2872_MaximumNumberOfKDivisibleComponents_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-k-divisible-components/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

You are also given a **0-indexed** integer array `values` of length `n`, where `values[i]` is the **value** associated with the `i^th` node, and an integer `k`.

A **valid split** of the tree is obtained by removing any set of edges, possibly empty, from the tree such that the resulting components all have values that are divisible by `k`, where the **value of a connected component** is the sum of the values of its nodes.

Return _the**maximum number of components** in any valid split_.

**Example 1:**

![](./images/lc_2872_maximum_number_of_k_divisible_components_img1.jpg)
    
    
    **Input:** n = 5, edges = [[0,2],[1,2],[1,3],[2,4]], values = [1,8,1,4,4], k = 6
    **Output:** 2
    **Explanation:** We remove the edge connecting node 1 with 2. The resulting split is valid because:
    - The value of the component containing nodes 1 and 3 is values[1] + values[3] = 12.
    - The value of the component containing nodes 0, 2, and 4 is values[0] + values[2] + values[4] = 6.
    It can be shown that no other valid split has more than 2 connected components.

**Example 2:**

![](./images/lc_2872_maximum_number_of_k_divisible_components_img2.jpg)
    
    
    **Input:** n = 7, edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]], values = [3,0,6,1,5,2,1], k = 3
    **Output:** 3
    **Explanation:** We remove the edge connecting node 0 with 2, and the edge connecting node 0 with 1. The resulting split is valid because:
    - The value of the component containing node 0 is values[0] = 3.
    - The value of the component containing nodes 2, 5, and 6 is values[2] + values[5] + values[6] = 9.
    - The value of the component containing nodes 1, 3, and 4 is values[1] + values[3] + values[4] = 6.
    It can be shown that no other valid split has more than 3 connected components.
    

**Constraints:**

  * `1 <= n <= 3 * 10^4`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `values.length == n`
  * `0 <= values[i] <= 10^9`
  * `1 <= k <= 10^9`
  * Sum of `values` is divisible by `k`.
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach1.java`](./Solution2872_MaximumNumberOfKDivisibleComponents_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Let\'s understand the problem first**

- Nodes represent undirected (tree)
- To return max no of components divisible by k

**Now how can we form a component whose sum is divisible by k?**

> Isn\'t this similar to finding a sub-tree whose sum equals to target?

> Traverse the whole tree and when you reach leaf nodes start returning values and as you come up in recursion stack check the condition whether the current sum % k == 0.

**Now other problem comes to be how to give max no. of components?**

> First thought : dp? Like we can try all the possible combinations of components whether to choose this component or will it connect with other component and give us better solution? or (if i choose this component will the remaining tree be valid)?

> Dp covers all the cases and after memoization it can give you n^2 solution too.

**Can we do this greedily? (I always pop this q in my mind)**

> To think of greedily try to solve the cases of dp whether they are true for all?

> Like choosing the component that is divisble by k will leave the remaining tree valid?

> ##### From the above code block we get 2 observations:
> - ###### The remaining tree will be valid even if remove the divisible component
> - We can remove as many components of tree divisible by k as the remaining tree will always be divisible by k (by above obs.).

> Hence there is no need for "not choosing condition" and we can convert this to greedy solution in whicih we will choose the component as soon as we find one and remove from the current tree while increasing our component count.

**Approach**

<!-- Describe your approach to solving the problem. -->
**As the problem says we have an undirected tree which means**

> We have a single component graph

> Each edge is connected to other edge (some directly some indirectly as edges are undirected)

> ##### Hence above points make this a normal dfs:
> - ###### we won\'t need to run loop over each vertice and do dfs as it is a single component and,
> - each edge is connected to other edge hence doesn\'t matter who source is we can start from anywhere and traverse the whole tree.
**PseudoCode**

**Complexity**

- Time complexity: O(V)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(V)

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Improved Space complexity Code**

> As the nodes form a tree hence we just need to stop the nodes from going back to their parents and don\'t actually need a set for that just a condition will do.

**Please upvote if you like the post. \uD83D\uDE0A**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-k-divisible-components/solutions/4120009/)_

```java
import java.util.*;

public class Solution2872_MaximumNumberOfKDivisibleComponents_Approach1 {

    public int maxKDivisibleComponents(
        int n,
        int[][] edges,
        int[] values,
        int k
    ) {
        // Step 1: Create adjacency list from edges
        List<Integer>[] adjList = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adjList[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            int node1 = edge[0];
            int node2 = edge[1];
            adjList[node1].add(node2);
            adjList[node2].add(node1);
        }

        // Step 2: Initialize component count
        int[] componentCount = new int[1]; // Use array to pass by reference

        // Step 3: Start DFS traversal from node 0
        dfs(0, -1, adjList, values, k, componentCount);

        // Step 4: Return the total number of components
        return componentCount[0];
    }

    private int dfs(
        int currentNode,
        int parentNode,
        List<Integer>[] adjList,
        int[] nodeValues,
        int k,
        int[] componentCount
    ) {
        // Step 1: Initialize sum for the current subtree
        int sum = 0;

        // Step 2: Traverse all neighbors
        for (int neighborNode : adjList[currentNode]) {
            if (neighborNode != parentNode) {
                // Recursive call to process the subtree rooted at the neighbor
                sum += dfs(
                    neighborNode,
                    currentNode,
                    adjList,
                    nodeValues,
                    k,
                    componentCount
                );
                sum %= k; // Ensure the sum stays within bounds
            }
        }

        // Step 3: Add the value of the current node to the sum
        sum += nodeValues[currentNode];
        sum %= k;

        // Step 4: Check if the sum is divisible by k
        if (sum == 0) {
            componentCount[0]++;
        }

        // Step 5: Return the computed sum for the current subtree
        return sum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach2.java`](./Solution2872_MaximumNumberOfKDivisibleComponents_Approach2.java)

```java
import java.util.*;

public class Solution2872_MaximumNumberOfKDivisibleComponents_Approach2 {

    public int maxKDivisibleComponents(
        int n,
        int[][] edges,
        int[] values,
        int k
    ) {
        // Base case: if there are less than 2 nodes, return 1
        if (n < 2) return 1;

        int componentCount = 0;
        Map<Integer, Set<Integer>> graph = new HashMap<>();

        // Step 1: Build the graph
        for (int[] edge : edges) {
            int node1 = edge[0], node2 = edge[1];
            graph.computeIfAbsent(node1, key -> new HashSet<>()).add(node2);
            graph.computeIfAbsent(node2, key -> new HashSet<>()).add(node1);
        }

        // Convert values to long to prevent overflow
        long[] longValues = new long[values.length];
        for (int i = 0; i < values.length; i++) {
            longValues[i] = values[i];
        }

        // Step 2: Initialize the BFS queue with leaf nodes
        // (nodes with only one connection)
        Queue<Integer> queue = new LinkedList<>();
        for (Map.Entry<Integer, Set<Integer>> entry : graph.entrySet()) {
            if (entry.getValue().size() == 1) {
                queue.add(entry.getKey());
            }
        }

        // Step 3: Process nodes in BFS order
        while (!queue.isEmpty()) {
            int currentNode = queue.poll();

            // Find the neighbor node
            int neighborNode = -1;
            if (
                !graph.get(currentNode).isEmpty()
            ) {
                neighborNode = graph.get(currentNode).iterator().next();
            }

            if (neighborNode >= 0) {
                // Remove the edge between current and neighbor
                graph.get(neighborNode).remove(currentNode);
                graph.get(currentNode).remove(neighborNode);
            }

            // Check divisibility of the current node's value
            if (longValues[currentNode] % k == 0) {
                componentCount++;
            } else if (neighborNode >= 0) {
                // Add current node's value to the neighbor
                longValues[neighborNode] += longValues[currentNode];
            }

            // If the neighbor becomes a leaf node, add it to the queue
            if (
                neighborNode >= 0 &&
                graph.get(neighborNode).size() == 1
            ) {
                queue.add(neighborNode);
            }
        }

        return componentCount;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach3.java`](./Solution2872_MaximumNumberOfKDivisibleComponents_Approach3.java)

```java
import java.util.*;

public class Solution2872_MaximumNumberOfKDivisibleComponents_Approach3 {

    public int maxKDivisibleComponents(
        int n,
        int[][] edges,
        int[] values,
        int k
    ) {
        if (n < 2) return 1; // Handle the base case where the graph has fewer than 2 nodes.

        int componentCount = 0;
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[n];

        // Build the graph and calculate in-degrees
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>()); // Initialize the adjacency list for each node.
        }
        for (int[] edge : edges) {
            int node1 = edge[0], node2 = edge[1];
            graph.get(node1).add(node2);
            graph.get(node2).add(node1);
            inDegree[node1]++;
            inDegree[node2]++;
        }

        // Convert values to long to prevent overflow
        long[] longValues = new long[n];
        for (int i = 0; i < n; i++) {
            longValues[i] = values[i];
        }

        // Initialize the queue with nodes having in-degree of 1 (leaf nodes)
        Queue<Integer> queue = new LinkedList<>();
        for (int node = 0; node < n; node++) {
            if (inDegree[node] == 1) {
                queue.offer(node);
            }
        }

        while (!queue.isEmpty()) {
            int currentNode = queue.poll();
            inDegree[currentNode]--;

            long addValue = 0;

            // Check if the current node's value is divisible by k
            if (longValues[currentNode] % k == 0) {
                componentCount++;
            } else {
                addValue = longValues[currentNode];
            }

            // Propagate the value to the neighbor nodes
            for (int neighborNode : graph.get(currentNode)) {
                if (inDegree[neighborNode] == 0) {
                    continue;
                }

                inDegree[neighborNode]--;
                longValues[neighborNode] += addValue;

                // If the neighbor node's in-degree becomes 1, add it to the queue
                if (inDegree[neighborNode] == 1) {
                    queue.offer(neighborNode);
                }
            }
        }

        return componentCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2872_maximum_number_of_k_divisible_components/java/Solution2872_MaximumNumberOfKDivisibleComponents_Approach1Test.java)
- [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2872_maximum_number_of_k_divisible_components/java/Solution2872_MaximumNumberOfKDivisibleComponents_Approach2Test.java)
- [`Solution2872_MaximumNumberOfKDivisibleComponents_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2872_maximum_number_of_k_divisible_components/java/Solution2872_MaximumNumberOfKDivisibleComponents_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
