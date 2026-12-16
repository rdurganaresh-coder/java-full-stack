<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3373 — Maximize the Number of Target Nodes After Connecting Trees II

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3373** | 🔴 Hard | Tree, Depth-First Search, Breadth-First Search | [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1.java`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1.java) · [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2.java`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2.java) · [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3.java`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exist two **undirected** trees with `n` and `m` nodes, labeled from `[0, n - 1]` and `[0, m - 1]`, respectively.

You are given two 2D integer arrays `edges1` and `edges2` of lengths `n - 1` and `m - 1`, respectively, where `edges1[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the first tree and `edges2[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the second tree.

Node `u` is **target** to node `v` if the number of edges on the path from `u` to `v` is even. **Note** that a node is _always_ **target** to itself.

Return an array of `n` integers `answer`, where `answer[i]` is the **maximum** possible number of nodes that are **target** to node `i` of the first tree if you had to connect one node from the first tree to another node in the second tree.

**Note** that queries are independent from each other. That is, for every query you will remove the added edge before proceeding to the next query.

**Example 1:**

**Input:** edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]]

**Output:** [8,7,7,8,8]

**Explanation:**

  * For `i = 0`, connect node 0 from the first tree to node 0 from the second tree.
  * For `i = 1`, connect node 1 from the first tree to node 4 from the second tree.
  * For `i = 2`, connect node 2 from the first tree to node 7 from the second tree.
  * For `i = 3`, connect node 3 from the first tree to node 0 from the second tree.
  * For `i = 4`, connect node 4 from the first tree to node 4 from the second tree.

![](./images/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii_img1.png)

**Example 2:**

**Input:** edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]]

**Output:** [3,6,6,6,6]

**Explanation:**

For every `i`, connect node `i` of the first tree with any node of the second tree.

![](./images/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii_img2.png)

**Constraints:**

  * `2 <= n, m <= 10^5`
  * `edges1.length == n - 1`
  * `edges2.length == m - 1`
  * `edges1[i].length == edges2[i].length == 2`
  * `edges1[i] = [a_i, b_i]`
  * `0 <= a_i, b_i < n`
  * `edges2[i] = [u_i, v_i]`
  * `0 <= u_i, v_i < m`
  * The input is generated such that `edges1` and `edges2` represent valid trees.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1.java`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1.java)

```java
import java.util.*;

public class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1 {

    public int[] maxTargetNodes(int[][] edges1, int[][] edges2) {
        int n = edges1.length + 1, m = edges2.length + 1;
        int[] color1 = new int[n];
        int[] color2 = new int[m];
        int[] count1 = build(edges1, color1);
        int[] count2 = build(edges2, color2);
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = count1[color1[i]] + Math.max(count2[0], count2[1]);
        }
        return res;
    }

    private int[] build(int[][] edges, int[] color) {
        int n = edges.length + 1;
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            children.get(edge[0]).add(edge[1]);
            children.get(edge[1]).add(edge[0]);
        }
        int res = dfs(0, -1, 0, children, color);
        return new int[] { res, n - res };
    }

    private int dfs(
        int node,
        int parent,
        int depth,
        List<List<Integer>> children,
        int[] color
    ) {
        int res = 1 - (depth % 2);
        color[node] = depth % 2;
        for (int child : children.get(node)) {
            if (child == parent) {
                continue;
            }
            res += dfs(child, node, depth + 1, children, color);
        }
        return res;
    }
}
```

### 💡 Approach 2: Bipartite Coloring + DFS |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2.java`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2.java)

#### 📝 Explanation

**💡 Insights**

- This approach is mainly the follow up for the first part of this problem which was solved using dfs only.
- Kindly first check out the [solution for the first problem](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/solutions/6788282/using-dfs-with-images-example-walkthrough-c-python-java/) / try that problem before reading or going through this one.
---
**🚀 Using DFS + Bipartite Coloring**

- Here is a simple **4 Step Approach** using DFS,
**1️⃣ Step 1 → Build The Graph**

- We firstly build a graph from the **edges1** and **edges2** provided in the input.

---
**2️⃣ Step 2 → DFS to Color Nodes**

- Now we colour the nodes in two colours, **even layer** and **odd layer**.
- We use two tracking variables as well to keep a track of the number of nodes coloured with even layer & odd layer.
- Here use `color[v] = color[u] ^ 1`, we just traverse and keep flipping the colour we're assigning to each node as we move.

---
**3️⃣ Step 3 → Coloring Tree A**

- Now we start the dfs we just wrote above to color trees A and B and get our even / odds count.

---
**4️⃣ Step 4 → Choosing Best From Tree B**

- Whatever color in B is the largest, we simply decide to join that with A.

---
**5️⃣ Step 5 → Forming The Result**

- Now each node in `A` which have the same color will have `evenA` asigned to them, else `oddA`. Summed up with the **maximum even distance** group in `B`.

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/solutions/6789295/)_

```java
import java.util.*;

public class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2 {
    List<List<Integer>> buildList(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        return adj;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3.java`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3.java)

#### 📝 Explanation

---

**Intuition**

The problem involves two undirected trees. For each node in the first tree (`tree1`), we want to determine the maximum number of nodes in total that can be reached by connecting it to any node in the second tree (`tree2`), with the constraint that the path length between the source and any target node must be even. Since a tree is a bipartite graph, we can leverage its bipartite coloring property—every node can be colored with one of two colors such that adjacent nodes have different colors. Two nodes in a bipartite graph are connected by an even-length path if they are in the same partition. Therefore, the idea is to use bipartite coloring to determine how many same-color nodes exist in both trees and calculate potential maximum reach accordingly.

**Approach**

1. **Build Adjacency Lists**: Construct the adjacency list representations of both trees from their edge lists.
2. **Bipartite Coloring via BFS**: Perform a BFS-based coloring (0 and 1) for both trees. During this, count how many nodes belong to each color class (even and odd).

   * Let `evenA` and `oddA` represent the counts for `tree1`.
   * Let `evenB` and `oddB` represent the counts for `tree2`.
3. **Determine Best Match**: For each node in `tree1`, its color determines whether it can pair with `evenB` or `oddB` in `tree2` to form even-length paths. However, to maximize the count, always add the larger group (`max(evenB, oddB)`), since the problem allows connecting any node in `tree1` to any node in `tree2`.
4. **Combine Counts**: For each node `i` in `tree1`, the maximum number of nodes it can reach on even-length paths is the number of nodes in `tree1` with the same color (i.e., same parity distance from root) plus the maximum between `evenB` and `oddB` in `tree2`.

**Complexity**

* **Time complexity**:

  * Building adjacency lists: $O(n + m)$ where $n$ and $m$ are the number of nodes in `tree1` and `tree2`, respectively.
  * BFS coloring both trees: $O(n + m)$
  * Final result computation: $O(n)$
  * **Total**: $O(n + m)$

* **Space complexity**:

  * Adjacency lists: $O(n + m)$
  * Color arrays: $O(n + m)$
  * Queue space during BFS: $O(n + m)$
  * Result list: $O(n)$
  * **Total**: $O(n + m)$

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/solutions/6791787/)_

```java
import java.util.*;

public class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3 {
    int evenA = 0, oddA = 0, evenB = 0, oddB = 0;

    private List<List<Integer>> buildList(List<List<Integer>> edges) {
        int n = edges.size() + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : edges) {
            adj.get(e.get(0)).add(e.get(1));
            adj.get(e.get(1)).add(e.get(0));
        }
        return adj;
    }

    private void bfsColor(List<List<Integer>> adj, int[] color, boolean isA) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        color[0] = 0;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            if (color[u] == 0) {
                if (isA) evenA++;
                else evenB++;
            } else {
                if (isA) oddA++;
                else oddB++;
            }

            for (int v : adj.get(u)) {
                if (color[v] == -1) {
                    color[v] = color[u] ^ 1;
                    queue.add(v);
                }
            }
        }
    }

    public List<Integer> maxTargetNodes(List<List<Integer>> edges1, List<List<Integer>> edges2) {
        List<List<Integer>> adjA = buildList(edges1);
        List<List<Integer>> adjB = buildList(edges2);
        int n = adjA.size(), m = adjB.size();
        int[] colorA = new int[n];
        int[] colorB = new int[m];
        Arrays.fill(colorA, -1);
        Arrays.fill(colorB, -1);

        evenA = oddA = evenB = oddB = 0;
        bfsColor(adjA, colorA, true);
        bfsColor(adjB, colorB, false);

        int maxiB = Math.max(evenB, oddB);
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            res.add((colorA[i] == 0 ? evenA : oddA) + maxiB);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii/java/Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1Test.java)
- [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii/java/Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2Test.java)
- [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii/java/Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
