<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1483 — Kth Ancestor of a Tree Node

### *Trees & Tries · Binary Search, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search, Breadth-First Search, Design, Binary Lifting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1483** | 🔴 Hard | Binary Search, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search, Breadth-First Search, Design, Binary Lifting | [`Solution1483_KthAncestorOfATreeNode.java`](./Solution1483_KthAncestorOfATreeNode.java) | [Open Problem](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a tree with `n` nodes numbered from `0` to `n - 1` in the form of a parent array `parent` where `parent[i]` is the parent of `i^th` node. The root of the tree is node `0`. Find the `k^th` ancestor of a given node.

The `k^th` ancestor of a tree node is the `k^th` node in the path from that node to the root node.

Implement the `TreeAncestor` class:

  * `TreeAncestor(int n, int[] parent)` Initializes the object with the number of nodes in the tree and the parent array.
  * `int getKthAncestor(int node, int k)` return the `k^th` ancestor of the given node `node`. If there is no such ancestor, return `-1`.



**Example 1:**

![](./images/lc_1483_kth_ancestor_of_a_tree_node_img1.png)
    
    
    **Input**
    ["TreeAncestor", "getKthAncestor", "getKthAncestor", "getKthAncestor"]
    [[7, [-1, 0, 0, 1, 1, 2, 2]], [3, 1], [5, 2], [6, 3]]
    **Output**
    [null, 1, 0, -1]
    
    **Explanation**
    TreeAncestor treeAncestor = new TreeAncestor(7, [-1, 0, 0, 1, 1, 2, 2]);
    treeAncestor.getKthAncestor(3, 1); // returns 1 which is the parent of 3
    treeAncestor.getKthAncestor(5, 2); // returns 0 which is the grandparent of 5
    treeAncestor.getKthAncestor(6, 3); // returns -1 because there is no such ancestor

**Constraints:**

  * `1 <= k <= n <= 5 * 10^4`
  * `parent.length == n`
  * `parent[0] == -1`
  * `0 <= parent[i] < n` for all `0 < i < n`
  * `0 <= node < n`
  * There will be at most `5 * 10^4` queries.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple 2D DP (Binary Lifting) | Intuition & Visual Tracer | Clean & Easy | Binary Lifting | DP — [`Solution1483_KthAncestorOfATreeNode.java`](./Solution1483_KthAncestorOfATreeNode.java)

#### 📝 Explanation

**Intuition**

If you climb a ladder one rung at a time, it takes too long to reach the top. If you could build an elevator that jumps by doubling its height each time $$(1, 2, 4, 8, 16 levels)$$, you can reach any floor incredibly fast.
1. The Representation: Any integer distance $$k$$ can be broken down into a unique sum of powers of 2 $$(e.g: 13 = 8 + 4 + 1 )$$.
2. The DP Transition: A jump of size $$2^{i}$$ is just two consecutive jumps of size $$2^{i-1}$$. To jump 8 steps up, you jump 4 steps up to find an intermediary ancestor, and then jump 4 more steps up from there.
3. The Query Execution: Instead of running a linear loop, you check the largest possible binary jump size. If $$k$$ is larger than that jump, you take it, deduct that distance from $$k$$, and repeat the process on the remaining distance.

**Approach**

Core Concept: **Binary Lifting** (Dynamic Programming on Trees)
Design Pattern: **Precomputation with Tabulation**

parent array: [-1, 0, 1, 2, 2, 3]  (n = 6 nodes)
maxRow = log2(6) + 1 = 3 rows (Row 0 = 2^0=1 step, Row 1 = 2^1=2 steps, Row 2 = 2^2=4 steps)

**Complexity**

- Time complexity:
- Constructor (TreeAncestor): $$O(N log N)$$
  - You fill a 2D matrix of size $$maxRow \times\ N$$.
  - Since maxRow is bounded by a constant integer $$(\approx 20)$$, the grid initialization scales directly with the number of nodes$$ (N)$$.
- Query (getKthAncestor): $$O(\log K)$$
  - Instead of looping $$K$$ times, you only check each power level once.
  - For $$K = 50,000$$, the loop runs a maximum of around $$16  $$ times, changing an $$O(K)$$ linear scan into a highly efficient logarithmic lookup.

- Space complexity:
Total Space: $$O(N \log N)$$ Required to allocate and maintain the $$dp[maxRow][n]$$ memory matrix to keep track of the precalculated jumping routes.

_Explanation source: [original post](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/solutions/8308312/)_

```java
import java.util.*;

public class Solution1483_KthAncestorOfATreeNode {
    class TreeAncestor {
        int[][] dp;
        int maxRow;
        
        public TreeAncestor(int n, int[] parent) {
            maxRow = (int)(Math.log(n)/Math.log(2))+1;
            dp = new int[maxRow][n];
            dp[0] = parent;
            for(int i=1; i<maxRow ;i++){
                for(int j=0;j<n;j++){
                    int pre = dp[i-1][j];
                    dp[i][j] = pre==-1 ? -1 : dp[i-1][pre];
                }
            }
        }
        
        public int getKthAncestor(int node, int k) {
            int maxRow = this.maxRow;
            while(k>0 && node>-1){
                if(k >= 1<<maxRow){
                    node = dp[maxRow][node];
                    k-= 1<<maxRow;
                }else{
                    maxRow--;
                }
            }
            return node;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1483_KthAncestorOfATreeNodeTest.java`](../../../../../../test/java/leetcode/trees/lc_1483_kth_ancestor_of_a_tree_node/java/Solution1483_KthAncestorOfATreeNodeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
