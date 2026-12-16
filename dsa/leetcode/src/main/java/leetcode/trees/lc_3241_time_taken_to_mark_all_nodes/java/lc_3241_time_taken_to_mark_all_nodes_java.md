<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3241 — Time Taken to Mark All Nodes

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Graph Theory, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3241** | 🔴 Hard | Dynamic Programming, Tree, Depth-First Search, Graph Theory, DP on Trees | [`Solution3241_TimeTakenToMarkAllNodes_Approach1.java`](./Solution3241_TimeTakenToMarkAllNodes_Approach1.java) · [`Solution3241_TimeTakenToMarkAllNodes_Approach2.java`](./Solution3241_TimeTakenToMarkAllNodes_Approach2.java) | [Open Problem](https://leetcode.com/problems/time-taken-to-mark-all-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an **undirected** tree with `n` nodes numbered `0` to `n - 1`. You are given a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the tree.

Initially, **all** nodes are **unmarked**. For each node `i`:

  * If `i` is odd, the node will get marked at time `x` if there is **at least** one node _adjacent_ to it which was marked at time `x - 1`.
  * If `i` is even, the node will get marked at time `x` if there is **at least** one node _adjacent_ to it which was marked at time `x - 2`.



Return an array `times` where `times[i]` is the time when all nodes get marked in the tree, if you mark node `i` at time `t = 0`.

**Note** that the answer for each `times[i]` is **independent** , i.e. when you mark node `i` all other nodes are _unmarked_.

**Example 1:**

**Input:** edges = [[0,1],[0,2]]

**Output:** [2,4,3]

**Explanation:**

![](./images/lc_3241_time_taken_to_mark_all_nodes_img1.png)

  * For `i = 0`: 
    * Node 1 is marked at `t = 1`, and Node 2 at `t = 2`.
  * For `i = 1`: 
    * Node 0 is marked at `t = 2`, and Node 2 at `t = 4`.
  * For `i = 2`: 
    * Node 0 is marked at `t = 2`, and Node 1 at `t = 3`.



**Example 2:**

**Input:** edges = [[0,1]]

**Output:** [1,2]

**Explanation:**

![](./images/lc_3241_time_taken_to_mark_all_nodes_img2.png)

  * For `i = 0`: 
    * Node 1 is marked at `t = 1`.
  * For `i = 1`: 
    * Node 0 is marked at `t = 2`.



**Example 3:**

**Input:** edges = [[2,4],[0,1],[2,3],[0,2]]

**Output:** [4,6,3,5,5]

**Explanation:**

![](./images/lc_3241_time_taken_to_mark_all_nodes_img3.png)

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= edges[i][0], edges[i][1] <= n - 1`
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: DP + Tree || 2 Times DFS || Java, Python, C++ || Farthest and Second Farthest || O(n) — [`Solution3241_TimeTakenToMarkAllNodes_Approach1.java`](./Solution3241_TimeTakenToMarkAllNodes_Approach1.java)

#### 📝 Explanation

**Problem Statement**

Given an undirected tree represented as an edge list, we need to determine the maximum time required to traverse from the root node to any other node in the tree, following specific traversal rules:

If a node has an even index, the traversal time to its child nodes increases by 2.

If a node has an odd index, the traversal time to its child nodes increases by 1.

The goal is to compute the time taken for each node to be reached from the root node.
**Example**

**Input:**

edges = [[0, 1], [1, 2], [1, 3], [3, 4], [3, 5]]

Tree Representation:

                                 0
                                 |
                                 1
                                / \
                                2  3
                                  / \
                                 4   5
**Output:**

[6, 4, 4, 2, 0, 0]

**Explanation:**

    Node 0 takes 6 time to reach (maximum from its children).

    Node 1 takes 4 time.

    Node 3 takes 2 time.

    Leaves (Nodes 4 and 5) take 0 time as they are endpoints.
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Since we are dealing with a tree, our objective is to determine the maximum depth while considering traversal time constraints based on even/odd node indices. We use depth-first search (DFS) to determine the longest path efficiently.

We store the path information because if we are calculating the time for a specific node, and that node belongs to the path, we must ignore that maximum path to avoid incorrect calculations.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Build the Tree:** Construct an adjacency list from the edge list.
2. **Depth-First Search (DFS)** - Compute Maximum Path:
    - Traverse the tree from any leaf node to compute the longest path.
    - Store the two longest paths for each node.
    - Use a DFS helper function to determine the longest traversal time.

3. **Propagate the Result:** Use another DFS to calculate the time taken for each node from the root, considering its parent’s maximum path.

**Complexity**

- Time complexity: **O(n)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    - Each edge is processed once, and since there are n-1 edges in a tree with n nodes, this takes O(n) time.
    - Bottom-Up DFS : This function performs a Depth-First Search (DFS) traversal of the tree. Since DFS visits each node once and explores all edges, the total time complexity is O(n).
    - Top-Down DFS : Similar to the bottom-up DFS, this function also traverses the tree exactly once. The total time complexity is O(n).

- Space complexity: **O(n)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- The adjacency list uses O(n) space since each node stores a list of its neighbors.
- The time array has dimensions n×3, which results in O(n) space.
- Recursive stack space - O(n)

_Explanation source: [original post](https://leetcode.com/problems/time-taken-to-mark-all-nodes/solutions/6611725/)_

```java
import java.util.*;

public class Solution3241_TimeTakenToMarkAllNodes_Approach1 {
    // Adjacency list to store the tree structure
    List<List<Integer>> adj;
    // 2D array to store marking time for each node
    int[][] time;
    // Variable to track whether the current node is odd
    boolean isOdd = false;

    public int[] timeTaken(int[][] edges) {
        int n = edges.length + 1; // Since there are (n-1) edges in a tree with n nodes
        adj = new ArrayList<>();
        time = new int[n][3]; // Stores {max time, second max time, child contributing to max}

        // Initialize adjacency list
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list from the given edges
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        // Step 1: Perform a bottom-up DFS to compute downward marking times
        computeDownwardMarkingTimes(0, -1);

        // Step 2: Perform a top-down DFS to compute final marking times
        int[] ans = new int[n];
        ans[0] = time[0][0]; // Root node marking time
        computeFinalMarkingTimes(0, -1, ans);

        return ans;
    }

    /**
     * First DFS (Bottom-Up)
     * Computes the marking time from child nodes to parent.
     * Stores the longest and second longest marking times for each node.
     */
    private int computeDownwardMarkingTimes(int node, int parent) {
        int[] temp = new int[3];
        temp[2] = -1; // Initialize to -1 (no child contributing yet)

        for (int neighbor : adj.get(node)) {
            if (neighbor == parent) continue; // Skip parent node to prevent cycles

            int newPath = computeDownwardMarkingTimes(neighbor, node) + (isOdd ? 1 : 2);

            // Update the longest and second longest marking times for the node
            if (temp[0] < newPath) {
                temp[1] = temp[0]; // Update second max time
                temp[0] = newPath; // Update max time
                temp[2] = neighbor; // Store the child contributing to max time
            } else if (temp[1] < newPath) {
                temp[1] = newPath; // Update second max time
            }
        }

        isOdd = node % 2 == 1; // Update odd/even status
        time[node] = temp;
        return Math.max(temp[0], temp[1]);
    }

    /**
     * Second DFS (Top-Down)
     * Adjusts marking times considering parent contributions.
     */
    private void computeFinalMarkingTimes(int node, int parent, int[] ans) {
        for (int neighbor : adj.get(node)) {
            if (neighbor == parent) continue; // Skip parent node

            // Compute marking time considering parent contribution
            int newPath;
            if (time[node][2] == neighbor) {
                newPath = time[node][1] + (node % 2 == 0 ? 2 : 1);
            } else {
                newPath = time[node][0] + (node % 2 == 0 ? 2 : 1);
            }

            ans[neighbor] = Math.max(time[neighbor][0], newPath);

            // Update the longest and second longest marking times for the node
            if (time[neighbor][0] < newPath) {
                time[neighbor][1] = time[neighbor][0]; // Update second max time
                time[neighbor][0] = newPath; // Update max time
                time[neighbor][2] = node; // Store the child contributing to max time
            } else if (time[neighbor][1] < newPath) {
                time[neighbor][1] = newPath; // Update second max time
            }

            // Recursive call for the child node
            computeFinalMarkingTimes(neighbor, node, ans);
        }
    }
}
```

### 💡 Approach 2: Graph - 100% — [`Solution3241_TimeTakenToMarkAllNodes_Approach2.java`](./Solution3241_TimeTakenToMarkAllNodes_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/time-taken-to-mark-all-nodes/solutions/8438847/)_

```java
import java.util.*;

public class Solution3241_TimeTakenToMarkAllNodes_Approach2 {
    public int[] timeTaken(int[][] edges) {
        int n = edges.length + 1;
        int[] head = new int[n];
        java.util.Arrays.fill(head, -1);

        int[] to = new int[2 * (n - 1)];
        int[] next = new int[2 * (n - 1)];
        int idx = 0;

        for (int[] e : edges) {
            to[idx] = e[1];
            next[idx] = head[e[0]];
            head[e[0]] = idx++;

            to[idx] = e[0];
            next[idx] = head[e[1]];
            head[e[1]] = idx++;
        }

        int[] down1 = new int[n];
        int[] down2 = new int[n];
        int[] up = new int[n];

        dfs1(0, -1, head, to, next, down1, down2);

        dfs2(0, -1, head, to, next, down1, down2, up);

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = Math.max(down1[i], up[i]);
        }
        return ans;
    }

    private void dfs1(int u, int p, int[] head, int[] to, int[] next, int[] down1, int[] down2) {
        for (int i = head[u]; i != -1; i = next[i]) {
            int v = to[i];
            if (v == p) continue;

            dfs1(v, u, head, to, next, down1, down2);

            int cost = down1[v] + ((v % 2 == 0) ? 2 : 1);

            if (cost > down1[u]) {
                down2[u] = down1[u];
                down1[u] = cost;
            } else if (cost > down2[u]) {
                down2[u] = cost;
            }
        }
    }

    private void dfs2(int u, int p, int[] head, int[] to, int[] next, int[] down1, int[] down2, int[] up) {
        for (int i = head[u]; i != -1; i = next[i]) {
            int v = to[i];
            if (v == p) continue;

            int cost = down1[v] + ((v % 2 == 0) ? 2 : 1);

            int best = (down1[u] == cost) ? down2[u] : down1[u];

            up[v] = Math.max(up[u], best) + ((u % 2 == 0) ? 2 : 1);

            dfs2(v, u, head, to, next, down1, down2, up);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3241_TimeTakenToMarkAllNodes_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3241_time_taken_to_mark_all_nodes/java/Solution3241_TimeTakenToMarkAllNodes_Approach1Test.java)
- [`Solution3241_TimeTakenToMarkAllNodes_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3241_time_taken_to_mark_all_nodes/java/Solution3241_TimeTakenToMarkAllNodes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
