<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3372 — Maximize the Number of Target Nodes After Connecting Trees I

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3372** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search | [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1.java`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1.java) · [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2.java`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2.java) · [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3.java`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exist two **undirected** trees with `n` and `m` nodes, with **distinct** labels in ranges `[0, n - 1]` and `[0, m - 1]`, respectively.

You are given two 2D integer arrays `edges1` and `edges2` of lengths `n - 1` and `m - 1`, respectively, where `edges1[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the first tree and `edges2[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the second tree. You are also given an integer `k`.

Node `u` is **target** to node `v` if the number of edges on the path from `u` to `v` is less than or equal to `k`. **Note** that a node is _always_ **target** to itself.

Return an array of `n` integers `answer`, where `answer[i]` is the **maximum** possible number of nodes **target** to node `i` of the first tree if you have to connect one node from the first tree to another node in the second tree.

**Note** that queries are independent from each other. That is, for every query you will remove the added edge before proceeding to the next query.

**Example 1:**

**Input:** edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]], k = 2

**Output:** [9,7,9,8,8]

**Explanation:**

  * For `i = 0`, connect node 0 from the first tree to node 0 from the second tree.
  * For `i = 1`, connect node 1 from the first tree to node 0 from the second tree.
  * For `i = 2`, connect node 2 from the first tree to node 4 from the second tree.
  * For `i = 3`, connect node 3 from the first tree to node 4 from the second tree.
  * For `i = 4`, connect node 4 from the first tree to node 4 from the second tree.

![](./images/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i_img1.png)

**Example 2:**

**Input:** edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]], k = 1

**Output:** [6,3,3,3,3]

**Explanation:**

For every `i`, connect node `i` of the first tree with any node of the second tree.

![](./images/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i_img2.png)

**Constraints:**

  * `2 <= n, m <= 1000`
  * `edges1.length == n - 1`
  * `edges2.length == m - 1`
  * `edges1[i].length == edges2[i].length == 2`
  * `edges1[i] = [a_i, b_i]`
  * `0 <= a_i, b_i < n`
  * `edges2[i] = [u_i, v_i]`
  * `0 <= u_i, v_i < m`
  * The input is generated such that `edges1` and `edges2` represent valid trees.
  * `0 <= k <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1.java`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1.java)

```java
import java.util.*;

public class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1 {

    public int[] maxTargetNodes(int[][] edges1, int[][] edges2, int k) {
        int n = edges1.length + 1, m = edges2.length + 1;
        int[] count1 = build(edges1, k);
        int[] count2 = build(edges2, k - 1);
        int maxCount2 = 0;
        for (int c : count2) {
            if (c > maxCount2) {
                maxCount2 = c;
            }
        }
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = count1[i] + maxCount2;
        }
        return res;
    }

    private int[] build(int[][] edges, int k) {
        int n = edges.length + 1;
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            children.get(edge[0]).add(edge[1]);
            children.get(edge[1]).add(edge[0]);
        }
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = dfs(i, -1, children, k);
        }
        return res;
    }

    private int dfs(int node, int parent, List<List<Integer>> children, int k) {
        if (k < 0) {
            return 0;
        }
        int res = 1;
        for (int child : children.get(node)) {
            if (child == parent) {
                continue;
            }
            res += dfs(child, node, children, k - 1);
        }
        return res;
    }
}
```

### 💡 Approach 2: Using DFS |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2.java`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- We have two trees (with no cycles, exactly one path between any two nodes) :
- **Tree A** has `n` nodes labeled `0…n - 1`
- **Tree B** has `m` nodes labeled `0…m - 1`
- We’re allowed to add **one extra edge** connecting one node in `A` to one node in `B`.
- After adding that edge, for each node `i` in `A`, we count all nodes (in both `A` and `B`) that are at most `k` steps away from `i` (moving along the edges given).
- We want, for each `i`, the best possible count we can get by choosing where we should connect with `B`.
---
**💡 Using DFS**

- Here is a simple **4 Step Approach** using DFS,
**1️⃣ Step 1 → Build The Graph**

- We firstly build a graph from the **edges1** and **edges2** provided in the input.

---
**2️⃣ Step 2 → DFS**

- We can explore all the paths out to depth `k` using dfs.
- This helps us track how many nodes we can reach from `u` <= `k` steps.
- **Base Case :** `k < 0` , this means that we've reached too far and should stop now.
- We start `count` at 1 in the dfs to include the current / starting node which we use for the dfs.
- We recurse to the next by dfs using `k - 1`, which shows that 1 step has been used.

---
**3️⃣ Step 3 → Finding the best `k - 1` size in `adj2`**

- We now loop over every node in `adj2` and call `dfs(...., k - 1)`.
- We use `k - 1` as in the final answer we had always added one extra step in graph A (`adj1`) so we've decided to remove one step from the graph B (`adj2`)
- And we store the maximum size in a variable `maxiB`

---
**4️⃣ Step 4 → Building the result**

- Lastly, for each node `i` in `adj1`,
- We count its own k - neighbourhood and add the `maxiB` we just found.
- We store all these values in the result array `res` and print it out at the end.

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/solutions/6788282/)_

```java
import java.util.*;

public class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2 {
    private List<List<Integer>> buildList(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        return adj;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3.java`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3.java)

#### 📝 Explanation

-----

---
---

**Intuition**

The problem involves two trees: `tree1` and `tree2`. For each node in `tree1`, we want to compute how many nodes are reachable within distance `k`. Additionally, for any node in `tree2`, we want to compute how many nodes are reachable within distance `k - 1`. The intuition is to take advantage of BFS to determine these reachable nodes because trees have no cycles and BFS will visit all nodes at each level exactly once. Since the two trees are independent, we can precompute their respective reachability values and then combine them efficiently.

**Approach**

1. **Parse the Graphs**: Construct adjacency lists for both trees from the edge lists. Determine the size of each graph based on the largest node index.
2. **BFS on Tree1**: For each node in `tree1`, perform a BFS up to depth `k` and count how many nodes can be reached. Store these counts in `path1[]`.
3. **BFS on Tree2**: For each node in `tree2`, perform a BFS up to depth `k-1` (since you can teleport into tree2 and then move `k-1` steps). Keep track of the maximum count obtained across all nodes.
4. **Combine Results**: Add the maximum number of reachable nodes in `tree2` to each entry in `path1[]`, representing the best case if teleporting is used optimally.
5. **Return `path1`**: Each value represents the maximum reachable nodes if starting from the corresponding node in `tree1`.

**Complexity**

* **Time complexity**:

  * Building adjacency lists: $O(E_1 + E_2)$ where $E_1$ and $E_2$ are the number of edges in `tree1` and `tree2`.
  * BFS from each node in `tree1`: $O(N \cdot (V_1 + E_1))$, where $N$ is the number of nodes in `tree1`, and $V_1$ is the average number of nodes visited within distance $k$.
  * BFS from each node in `tree2`: $O(M \cdot (V_2 + E_2))$, where $M$ is the number of nodes in `tree2`, and $V_2$ is the average number of nodes visited within distance $k - 1$.
  * Overall: The total time complexity is approximately
    $O(N \cdot \text{avgBFS}_k + M \cdot \text{avgBFS}_{k-1})$,
    where avgBFS is the average number of nodes reachable within `k` or `k-1` steps in each tree.

* **Space complexity**:

  * Adjacency lists: $O(N + E_1 + M + E_2)$
  * BFS visited sets and queues: Up to $O(N)$ and $O(M)$ in worst case
  * Result storage: $O(N)$
  * Overall: $O(N + M + E_1 + E_2)$

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/solutions/6788969/)_

```java
import java.util.*;

public class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3 {
    public List<Integer> maxTargetNodes(List<List<Integer>> edges1, List<List<Integer>> edges2, int k) {
        int n = 0;
        for (List<Integer> e : edges1) {
            n = Math.max(n, Math.max(e.get(0), e.get(1)));
        }
        n++;

        int m = 0;
        for (List<Integer> e : edges2) {
            m = Math.max(m, Math.max(e.get(0), e.get(1)));
        }
        m++;

        List<List<Integer>> adjList1 = new ArrayList<>();
        for (int i = 0; i < n; i++) adjList1.add(new ArrayList<>());

        List<List<Integer>> adjList2 = new ArrayList<>();
        for (int i = 0; i < m; i++) adjList2.add(new ArrayList<>());

        for (List<Integer> e : edges1) {
            adjList1.get(e.get(0)).add(e.get(1));
            adjList1.get(e.get(1)).add(e.get(0));
        }

        for (List<Integer> e : edges2) {
            adjList2.get(e.get(0)).add(e.get(1));
            adjList2.get(e.get(1)).add(e.get(0));
        }

        List<Integer> path1 = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            path1.add(bfs(i, adjList1, k));
        }

        int maxFound = 0;
        if (k > 0) {
            for (int i = 0; i < m; i++) {
                int count = bfs(i, adjList2, k - 1);
                maxFound = Math.max(maxFound, count);
            }
        }

        for (int i = 0; i < n; i++) {
            path1.set(i, path1.get(i) + maxFound);
        }

        return path1;
    }

    private int bfs(int start, List<List<Integer>> adjList, int k) {
        if (k == 0) return 1;

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited.add(start);

        int level = 0, nodesReached = 1;

        while (!q.isEmpty() && level < k) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int node = q.poll();
                for (int neighbor : adjList.get(node)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        q.add(neighbor);
                        nodesReached++;
                    }
                }
            }
            level++;
        }
        return nodesReached;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i/java/Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1Test.java)
- [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i/java/Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2Test.java)
- [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i/java/Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
