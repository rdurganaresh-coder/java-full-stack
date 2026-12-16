<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2065 — Maximum Path Quality of a Graph

### *Backtracking · Array, Backtracking, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2065** | 🔴 Hard | Array, Backtracking, Graph Theory | [`Solution2065_MaximumPathQualityOfAGraph_Approach1.java`](./Solution2065_MaximumPathQualityOfAGraph_Approach1.java) · [`Solution2065_MaximumPathQualityOfAGraph_Approach2.java`](./Solution2065_MaximumPathQualityOfAGraph_Approach2.java) · [`Solution2065_MaximumPathQualityOfAGraph_Approach3.java`](./Solution2065_MaximumPathQualityOfAGraph_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-path-quality-of-a-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an **undirected** graph with `n` nodes numbered from `0` to `n - 1` (**inclusive**). You are given a **0-indexed** integer array `values` where `values[i]` is the **value** of the `i^th` node. You are also given a **0-indexed** 2D integer array `edges`, where each `edges[j] = [u_j, v_j, time_j]` indicates that there is an undirected edge between the nodes `u_j` and `v_j`,_ and it takes `time_j` seconds to travel between the two nodes. Finally, you are given an integer `maxTime`.

A **valid** **path** in the graph is any path that starts at node `0`, ends at node `0`, and takes **at most** `maxTime` seconds to complete. You may visit the same node multiple times. The **quality** of a valid path is the **sum** of the values of the **unique nodes** visited in the path (each node's value is added **at most once** to the sum).

Return _the**maximum** quality of a valid path_.

**Note:** There are **at most four** edges connected to each node.

**Example 1:**

![](./images/lc_2065_maximum_path_quality_of_a_graph_img1.png)
    
    
    **Input:** values = [0,32,10,43], edges = [[0,1,10],[1,2,15],[0,3,10]], maxTime = 49
    **Output:** 75
    **Explanation:**
    One possible path is 0 -> 1 -> 0 -> 3 -> 0. The total time taken is 10 + 10 + 10 + 10 = 40 <= 49.
    The nodes visited are 0, 1, and 3, giving a maximal path quality of 0 + 32 + 43 = 75.
    

**Example 2:**

![](./images/lc_2065_maximum_path_quality_of_a_graph_img2.png)
    
    
    **Input:** values = [5,10,15,20], edges = [[0,1,10],[1,2,10],[0,3,10]], maxTime = 30
    **Output:** 25
    **Explanation:**
    One possible path is 0 -> 3 -> 0. The total time taken is 10 + 10 = 20 <= 30.
    The nodes visited are 0 and 3, giving a maximal path quality of 5 + 20 = 25.
    

**Example 3:**

![](./images/lc_2065_maximum_path_quality_of_a_graph_img3.png)
    
    
    **Input:** values = [1,2,3,4], edges = [[0,1,10],[1,2,11],[2,3,12],[1,3,13]], maxTime = 50
    **Output:** 7
    **Explanation:**
    One possible path is 0 -> 1 -> 3 -> 1 -> 0. The total time taken is 10 + 13 + 13 + 10 = 46 <= 50.
    The nodes visited are 0, 1, and 3, giving a maximal path quality of 1 + 2 + 4 = 7.
    

**Constraints:**

  * `n == values.length`
  * `1 <= n <= 1000`
  * `0 <= values[i] <= 10^8`
  * `0 <= edges.length <= 2000`
  * `edges[j].length == 3 `
  * `0 <= u_j < v_j <= n - 1`
  * `10 <= time_j, maxTime <= 100`
  * All the pairs `[u_j, v_j]` are **unique**.
  * There are **at most four** edges connected to each node.
  * The graph may not be connected.

---

## ☕ Java Solutions

### 💡 Approach 1: easy and simple solution  — [`Solution2065_MaximumPathQualityOfAGraph_Approach1.java`](./Solution2065_MaximumPathQualityOfAGraph_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-path-quality-of-a-graph/solutions/8109056/)_

```java
import java.util.*;

public class Solution2065_MaximumPathQualityOfAGraph_Approach1 {

    int max = 0;
    public int maximalPathQuality(int[] Values, int[][] edges, int maXTime) {
        int n = Values.length;

        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();

        for (int[] e : edges) {
            graph[e[0]].add(new int[]{e[1], e[2]});
            graph[e[1]].add(new int[]{e[0], e[2]});
        }

        int[] freq = new int[n];
        dfs(0, maXTime, 0, Values, graph, freq);

        return max;
    }

    private void dfs(int node, int time, int score, int[] values,
                     List<int[]>[] graph, int[] freq) {

        if (freq[node] == 0) {
            score += values[node];
        }

        freq[node]++;

        if (node == 0) {
            max = Math.max(max, score);
        }

        for (int[] nei : graph[node]) {
            int next = nei[0];
            int cost = nei[1];

            if (time >= cost) {
                dfs(next, time - cost, score, values, graph, freq);
            }
        }

        freq[node]--;
    }
}
<!--PLEASE UPVOTE IF U LIKE THE SOLUTION  -->
```

### 💡 Approach 2: 26/9/26 - Recursion + Backtracking — [`Solution2065_MaximumPathQualityOfAGraph_Approach2.java`](./Solution2065_MaximumPathQualityOfAGraph_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-path-quality-of-a-graph/solutions/8541366/)_

```java
import java.util.*;

// visited[] represents the nodes visited in the CURRENT path.

// Start with node 0 already visited because the path starts at node 0
// and its value must be included in the initial quality.

// At every node, try going through each adjacent edge.

// If the next node has NOT been visited:
// - Mark it as visited.
// - Add its value to the current quality.

// If it has already been visited:
// - Do not add its value again.

// Continue DFS with the remaining time.

// Whenever we reach node 0, we have a valid path because the path
// started at 0 and has now returned to 0.
// Update the maximum answer here.

// After exploring a neighbor, backtrack.

// If we had marked that neighbor as visited:
// - Remove its value from the current quality.
// - Mark it as unvisited.

// This allows the same node to be counted once in one path,
// while allowing it to be counted again when exploring another path.

// We don't need DP because the visited set is part of the actual state.
// A state would effectively be:
//
// (current node, remaining time, visited nodes)

// The constraints make DFS + backtracking feasible because every edge
// has positive travel time, so the number of edges in a path is bounded
// by maxTime, and every node has at most 4 neighbors.

// Space complexity is O(n) for visited[] plus the recursion stack.
public class Solution2065_MaximumPathQualityOfAGraph_Approach2 {
    List<int[]> adj[];
    boolean visited[];
    int ans = 0;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        int n = values.length;

        adj = new ArrayList[n];
        visited = new boolean[n];

        for (int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();

        for (int e[] : edges) {
            int u = e[0];
            int v = e[1];
            int t = e[2];

            adj[u].add(new int[]{v, t});
            adj[v].add(new int[]{u, t});
        }

        visited[0] = true;

        dfs(values, 0, maxTime, values[0]);

        return ans;
    }

    private void dfs(int values[], int u, int timeLeft, int quality) {

        if (u == 0)
            ans = Math.max(ans, quality);

        for (int[] edge : adj[u]) {

            int v = edge[0];
            int travelTime = edge[1];

            if (travelTime > timeLeft)
                continue;

            boolean firstVisit = !visited[v];

            if (firstVisit) {
                visited[v] = true;
                quality += values[v];
            }

            dfs(values, v, timeLeft - travelTime, quality);

            if (firstVisit) {
                quality -= values[v];
                visited[v] = false;
            }
        }
    }
}
```

### 💡 Approach 3: Maximum Path Quality of a Graph — [`Solution2065_MaximumPathQualityOfAGraph_Approach3.java`](./Solution2065_MaximumPathQualityOfAGraph_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-path-quality-of-a-graph/solutions/8449144/)_

```java
import java.util.*;

public class Solution2065_MaximumPathQualityOfAGraph_Approach3 {
    int maxQuality = 0;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        int n = values.length;

        // Build graph
        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();

        for (int[] e : edges) {
            graph[e[0]].add(new int[]{e[1], e[2]});
            graph[e[1]].add(new int[]{e[0], e[2]});
        }

        int[] visited = new int[n];

        dfs(0, 0, 0, values, graph, visited, maxTime);

        return maxQuality;
    }

    private void dfs(int node, int time, int score, int[] values,
                     List<int[]>[] graph, int[] visited, int maxTime) {

        if (time > maxTime) return;

        // If first time visiting node → add value
        if (visited[node] == 0) {
            score += values[node];
        }

        visited[node]++;

        // If back at node 0 → update answer
        if (node == 0) {
            maxQuality = Math.max(maxQuality, score);
        }

        // Explore neighbors
        for (int[] nei : graph[node]) {
            int next = nei[0];
            int t = nei[1];

            dfs(next, time + t, score, values, graph, visited, maxTime);
        }

        // Backtrack
        visited[node]--;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2065_MaximumPathQualityOfAGraph_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2065_maximum_path_quality_of_a_graph/java/Solution2065_MaximumPathQualityOfAGraph_Approach1Test.java)
- [`Solution2065_MaximumPathQualityOfAGraph_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2065_maximum_path_quality_of_a_graph/java/Solution2065_MaximumPathQualityOfAGraph_Approach2Test.java)
- [`Solution2065_MaximumPathQualityOfAGraph_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2065_maximum_path_quality_of_a_graph/java/Solution2065_MaximumPathQualityOfAGraph_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
