<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #897 — Increasing Order Search Tree

### *Trees & Tries · Stack, Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#897** | 🟢 Easy | Stack, Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution0897_IncreasingOrderSearchTree.java`](./Solution0897_IncreasingOrderSearchTree.java) | [Open Problem](https://leetcode.com/problems/increasing-order-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary search tree, rearrange the tree in **in-order** so that the leftmost node in the tree is now the root of the tree, and every node has no left child and only one right child.

**Example 1:**

![](./images/lc_0897_increasing_order_search_tree_img1.jpg)
    
    
    **Input:** root = [5,3,6,2,4,null,8,1,null,null,null,7,9]
    **Output:** [1,null,2,null,3,null,4,null,5,null,6,null,7,null,8,null,9]
    

**Example 2:**

![](./images/lc_0897_increasing_order_search_tree_img2.jpg)
    
    
    **Input:** root = [5,1,7]
    **Output:** [1,null,5,null,7]
    

**Constraints:**

  * The number of nodes in the given tree will be in the range `[1, 100]`.
  * `0 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0897_IncreasingOrderSearchTree.java`](./Solution0897_IncreasingOrderSearchTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

* **BELOW IS A NAIVE APPROACH**

* **OPTIMIZED APPROACH**

 private

_Explanation source: [original post](https://leetcode.com/problems/increasing-order-search-tree/solutions/1956051/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution0897_IncreasingOrderSearchTree {
    public TreeNode increasingBST(TreeNode root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0897_IncreasingOrderSearchTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0897_increasing_order_search_tree/java/Solution0897_IncreasingOrderSearchTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
