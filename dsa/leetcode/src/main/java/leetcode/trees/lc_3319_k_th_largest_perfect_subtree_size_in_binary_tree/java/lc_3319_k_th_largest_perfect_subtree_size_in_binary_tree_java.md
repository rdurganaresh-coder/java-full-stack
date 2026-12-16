<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3319 — K-th Largest Perfect Subtree Size in Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Sorting, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3319** | 🟡 Medium | Tree, Depth-First Search, Sorting, Binary Tree | [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree.java`](./Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree.java) | [Open Problem](https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a **binary tree** and an integer `k`.

Return an integer denoting the size of the `k^th` **largest __ perfect binary** __ subtree, or `-1` if it doesn't exist.

A **perfect binary tree** is a tree where all leaves are on the same level, and every parent has two children.

**Example 1:**

**Input:** root = [5,3,6,5,2,5,7,1,8,null,null,6,8], k = 2

**Output:** 3

**Explanation:**

![](./images/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree_img1.png)

The roots of the perfect binary subtrees are highlighted in black. Their sizes, in non-increasing order are `[3, 3, 1, 1, 1, 1, 1, 1]`.  
The `2^nd` largest size is 3.

**Example 2:**

**Input:** root = [1,2,3,4,5,6,7], k = 1

**Output:** 7

**Explanation:**

![](./images/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree_img2.png)

The sizes of the perfect binary subtrees in non-increasing order are `[7, 3, 3, 1, 1, 1, 1]`. The size of the largest perfect binary subtree is 7.

**Example 3:**

**Input:** root = [1,2,3,null,4], k = 3

**Output:** -1

**Explanation:**

![](./images/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree_img3.png)

The sizes of the perfect binary subtrees in non-increasing order are `[1, 1]`. There are fewer than 3 perfect binary subtrees.

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 2000]`.
  * `1 <= Node.val <= 2000`
  * `1 <= k <= 1024`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree.java`](./Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

**Base Case**

1. If the root is NULL, it returns {true, 0}. This indicates that an empty subtree is considered perfect and its size is 0.
**Recursive Calls**

The function recursively checks the left and right subtrees by calling make_tree(root->left) and make_tree(root->right), storing the results in l and r.
**Check for Perfect Subtree**

If both left (l.first) and right (r.first) subtrees are perfect (true) and their sizes (l.second and r.second) are equal, it confirms that the current subtree rooted at root is also perfect.
**Calculate Subtree Size**

The size of this perfect subtree is calculated as l.second + r.second + 1 (1 for the root, and the sum of left and right subtree sizes).
**Store the Result**

The size s is added to the ans vector to track all perfect subtree sizes.
**Return**

The function returns {true, s}, indicating that this subtree is perfect and its size is s.
If the subtree is not perfect, it returns {false, 0}.

**Complexity**

- Time complexity:
O(Nlogn)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/solutions/5905494/)_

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
public class Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree {
    public int kthLargestPerfectSubtree(TreeNode root, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree/java/Solution3319_KThLargestPerfectSubtreeSizeInBinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
