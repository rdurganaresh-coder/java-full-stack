<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1519 — Number of Nodes in the Sub-Tree With the Same Label

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Counting, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1519** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, Counting, DP on Trees | [`Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabel.java`](./Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabel.java) | [Open Problem](https://leetcode.com/problems/number-of-nodes-in-the-sub-tree-with-the-same-label/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a tree (i.e. a connected, undirected graph that has no cycles) consisting of `n` nodes numbered from `0` to `n - 1` and exactly `n - 1` `edges`. The **root** of the tree is the node `0`, and each node of the tree has **a label** which is a lower-case character given in the string `labels` (i.e. The node with the number `i` has the label `labels[i]`).

The `edges` array is given on the form `edges[i] = [a_i, b_i]`, which means there is an edge between nodes `a_i` and `b_i` in the tree.

Return _an array of size`n`_ where `ans[i]` is the number of nodes in the subtree of the `i^th` node which have the same label as node `i`.

A subtree of a tree `T` is the tree consisting of a node in `T` and all of its descendant nodes.

**Example 1:**

![](./images/lc_1519_number_of_nodes_in_the_sub_tree_with_the_same_label_img1.jpg)
    
    
    **Input:** n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], labels = "abaedcd"
    **Output:** [2,1,1,1,1,1,1]
    **Explanation:** Node 0 has label 'a' and its sub-tree has node 2 with label 'a' as well, thus the answer is 2. Notice that any node is part of its sub-tree.
    Node 1 has a label 'b'. The sub-tree of node 1 contains nodes 1,4 and 5, as nodes 4 and 5 have different labels than node 1, the answer is just 1 (the node itself).
    

**Example 2:**

![](./images/lc_1519_number_of_nodes_in_the_sub_tree_with_the_same_label_img2.jpg)
    
    
    **Input:** n = 4, edges = [[0,1],[1,2],[0,3]], labels = "bbbb"
    **Output:** [4,2,1,1]
    **Explanation:** The sub-tree of node 2 contains only node 2, so the answer is 1.
    The sub-tree of node 3 contains only node 3, so the answer is 1.
    The sub-tree of node 1 contains nodes 1 and 2, both have label 'b', thus the answer is 2.
    The sub-tree of node 0 contains nodes 0, 1, 2 and 3, all with label 'b', thus the answer is 4.
    

**Example 3:**

![](./images/lc_1519_number_of_nodes_in_the_sub_tree_with_the_same_label_img3.jpg)
    
    
    **Input:** n = 5, edges = [[0,1],[0,2],[1,3],[0,4]], labels = "aabab"
    **Output:** [3,2,1,1,1]
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `labels.length == n`
  * `labels` is consisting of only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabel.java`](./Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabel.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The problem does NOT specify it is binary tree or not, so I treat it as a general tree.
1. Build the graph of the tree;
2. Use a HashSet `seen` to avoid duplicate visits, `ans` is the result array, and `cnt[i]` is the total number of corresponding char;
3. Use DFS to traverse the tree and count each label and sum it in the return array; At the same time update the result: `ans` array.

----
Since it is a tree, we can avoid duplicate visiting by checking if  its neighbor is its parent; Therefore, the following code is simplified by removal of set `seen`. - credit to **@jaazzz**.

**Analysis:**

Time & space: `O(n)`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-nodes-in-the-sub-tree-with-the-same-label/solutions/743133/)_

```java
import java.util.*;

public class Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabel {
    public int[] countSubTrees(int n, int[][] edges, String labels) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabelTest.java`](../../../../../../test/java/leetcode/trees/lc_1519_number_of_nodes_in_the_sub_tree_with_the_same_label/java/Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabelTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
