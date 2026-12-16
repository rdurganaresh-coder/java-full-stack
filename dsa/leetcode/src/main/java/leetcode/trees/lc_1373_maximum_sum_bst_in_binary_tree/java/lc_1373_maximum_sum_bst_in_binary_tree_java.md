<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1373 — Maximum Sum BST in Binary Tree

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Binary Search Tree, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1373** | 🔴 Hard | Dynamic Programming, Tree, Depth-First Search, Binary Search Tree, Binary Tree, DP on Trees | [`Solution1373_MaximumSumBstInBinaryTree.java`](./Solution1373_MaximumSumBstInBinaryTree.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **binary tree** `root`, return _the maximum sum of all keys of**any** sub-tree which is also a Binary Search Tree (BST)_.

Assume a BST is defined as follows:

  * The left subtree of a node contains only nodes with keys **less than** the node's key.
  * The right subtree of a node contains only nodes with keys **greater than** the node's key.
  * Both the left and right subtrees must also be binary search trees.



**Example 1:**

![](./images/lc_1373_maximum_sum_bst_in_binary_tree_img1.png)
    
    
    **Input:** root = [1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]
    **Output:** 20
    **Explanation:** Maximum sum in a valid Binary search tree is obtained in root node with key equal to 3.
    

**Example 2:**

![](./images/lc_1373_maximum_sum_bst_in_binary_tree_img2.png)
    
    
    **Input:** root = [4,3,null,1,2]
    **Output:** 2
    **Explanation:** Maximum sum in a valid Binary search tree is obtained in a single root node with key equal to 2.
    

**Example 3:**
    
    
    **Input:** root = [-4,-2,-5]
    **Output:** 0
    **Explanation:** All values are negatives. Return an empty BST.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 4 * 10^4]`.
  * `-4 * 10^4 <= Node.val <= 4 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1373_MaximumSumBstInBinaryTree.java`](./Solution1373_MaximumSumBstInBinaryTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

At each node we want to know 2 things:
 - Is this node the root of a valid BST?
 - What is the sum of the subtree?

If we know these 2 pieces of information about each node, then finding the final solution is trivial.

The main idea of this problem is to start at the bottom (leaf) nodes and work our way up the tree, remembering the "2 things" about each node on the way up. To encapsulate the data nicely, we can define a custom data structure that adds relevant data we need to the given `TreeNode` class:

To obtain the final solution, we perform a post-order DFS and use the `NodeWrapper` for the left and right subtrees of each node to determine the original 2 pieces of information we need: is the current node a BST, and what is the sum of the subtree.

The final solution looks like this:

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/solutions/839174/)_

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
public class Solution1373_MaximumSumBstInBinaryTree {
    public int maxSumBST(TreeNode root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1373_MaximumSumBstInBinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_1373_maximum_sum_bst_in_binary_tree/java/Solution1373_MaximumSumBstInBinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
