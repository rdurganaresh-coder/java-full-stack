<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2509 — Cycle Length Queries in a Tree

### *Trees & Tries · Array, Tree, Binary Tree, Binary Lifting, Lowest Common Ancestor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2509** | 🔴 Hard | Array, Tree, Binary Tree, Binary Lifting, Lowest Common Ancestor | [`Solution2509_CycleLengthQueriesInATree.java`](./Solution2509_CycleLengthQueriesInATree.java) | [Open Problem](https://leetcode.com/problems/cycle-length-queries-in-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`. There is a **complete binary tree** with `2^n - 1` nodes. The root of that tree is the node with the value `1`, and every node with a value `val` in the range `[1, 2^n - 1 - 1]` has two children where:

  * The left node has the value `2 * val`, and
  * The right node has the value `2 * val + 1`.



You are also given a 2D integer array `queries` of length `m`, where `queries[i] = [a_i, b_i]`. For each query, solve the following problem:

  1. Add an edge between the nodes with values `a_i` and `b_i`.
  2. Find the length of the cycle in the graph.
  3. Remove the added edge between nodes with values `a_i` and `b_i`.



**Note** that:

  * A **cycle** is a path that starts and ends at the same node, and each edge in the path is visited only once.
  * The length of a cycle is the number of edges visited in the cycle.
  * There could be multiple edges between two nodes in the tree after adding the edge of the query.



Return _an array_`answer` _of length_`m` _where_ `answer[i]` _is the answer to the_ `i^th` _query._

**Example 1:**

![](./images/lc_2509_cycle_length_queries_in_a_tree_img1.png)
    
    
    **Input:** n = 3, queries = [[5,3],[4,7],[2,3]]
    **Output:** [4,5,3]
    **Explanation:** The diagrams above show the tree of 2^3 - 1 nodes. Nodes colored in red describe the nodes in the cycle after adding the edge.
    - After adding the edge between nodes 3 and 5, the graph contains a cycle of nodes [5,2,1,3]. Thus answer to the first query is 4. We delete the added edge and process the next query.
    - After adding the edge between nodes 4 and 7, the graph contains a cycle of nodes [4,2,1,3,7]. Thus answer to the second query is 5. We delete the added edge and process the next query.
    - After adding the edge between nodes 2 and 3, the graph contains a cycle of nodes [2,1,3]. Thus answer to the third query is 3. We delete the added edge.
    

**Example 2:**

![](./images/lc_2509_cycle_length_queries_in_a_tree_img2.png)
    
    
    **Input:** n = 2, queries = [[1,2]]
    **Output:** [2]
    **Explanation:** The diagram above shows the tree of 2^2 - 1 nodes. Nodes colored in red describe the nodes in the cycle after adding the edge.
    - After adding the edge between nodes 1 and 2, the graph contains a cycle of nodes [2,1]. Thus answer for the first query is 2. We delete the added edge.
    

**Constraints:**

  * `2 <= n <= 30`
  * `m == queries.length`
  * `1 <= m <= 10^5`
  * `queries[i].length == 2`
  * `1 <= a_i, b_i <= 2^n - 1`
  * `a_i != b_i`

---

## ☕ Java Solutions

### 💡 Approach 1: Cycle Length Queries in a Tree (2509Q) — [`Solution2509_CycleLengthQueriesInATree.java`](./Solution2509_CycleLengthQueriesInATree.java)

#### 📝 Explanation

**Intuition**

- A complete binary tree can be seen as a heap-like structure where each node `v` has its parent at `v // 2`.

- When we add an extra edge between two nodes `a` and `b`, the only possible cycle formed is the path from `a → LCA(a, b) → b` plus the direct edge `(a, b)`.

- Therefore, the cycle length is simply the distance from `a` to `b` in the tree plus one.

---

**Approach**

1. For each query `(a, b)`:

   * Initialize cycle length `t = 1` (counting the added edge).
   * While `a != b`:

     * Move the larger of `a` or `b` up to its parent (`a //= 2` or `b //= 2`).
     * Increment `t`.
   * Append `t` to the result.
2. Return the result array.

**Why this works:**
The loop finds the lowest common ancestor (LCA) by moving up both nodes until they meet. Each step contributes one edge to the cycle length.

---

**Complexity**

* **Time Complexity:** `O(m * log n)`
  Each query takes at most `O(log n)` steps (tree height).
* **Space Complexity:** `O(1)` apart from the output.

---

**Programming Languages**

---

**Result**

This solution efficiently finds the cycle length for each query using parent traversal in a complete binary tree accordingly.

---

_Explanation source: [original post](https://leetcode.com/problems/cycle-length-queries-in-a-tree/solutions/7118068/)_

```java
import java.util.*;

public class Solution2509_CycleLengthQueriesInATree {
    public int[] cycleLengthQueries(int n, int[][] queries) {
        int m = queries.length;
        int[] result = new int[m];
        
        for (int i = 0; i < m; i++) {
            int a = queries[i][0], b = queries[i][1];
            int t = 1; // extra edge
            while (a != b) {
                if (a > b) {
                    a /= 2;
                } else {
                    b /= 2;
                }
                t++;
            }
            result[i] = t;
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2509_CycleLengthQueriesInATreeTest.java`](../../../../../../test/java/leetcode/trees/lc_2509_cycle_length_queries_in_a_tree/java/Solution2509_CycleLengthQueriesInATreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
