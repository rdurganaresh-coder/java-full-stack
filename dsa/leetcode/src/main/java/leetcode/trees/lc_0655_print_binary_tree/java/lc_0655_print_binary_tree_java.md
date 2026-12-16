<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #655 — Print Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#655** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0655_PrintBinaryTree.java`](./Solution0655_PrintBinaryTree.java) | [Open Problem](https://leetcode.com/problems/print-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, construct a **0-indexed** `m x n` string matrix `res` that represents a **formatted layout** of the tree. The formatted layout matrix should be constructed using the following rules:

  * The **height** of the tree is `height` and the number of rows `m` should be equal to `height + 1`.
  * The number of columns `n` should be equal to `2^height+1 - 1`.
  * Place the **root node** in the **middle** of the **top row** (more formally, at location `res[0][(n-1)/2]`).
  * For each node that has been placed in the matrix at position `res[r][c]`, place its **left child** at `res[r+1][c-2^height-r-1]` and its **right child** at `res[r+1][c+2^height-r-1]`.
  * Continue this process until all the nodes in the tree have been placed.
  * Any empty cells should contain the empty string `""`.



Return _the constructed matrix_`res`.

**Example 1:**

![](./images/lc_0655_print_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,2]
    **Output:** 
    [["","1",""],
     ["2","",""]]
    

**Example 2:**

![](./images/lc_0655_print_binary_tree_img2.jpg)
    
    
    **Input:** root = [1,2,3,null,4]
    **Output:** 
    [["","","","1","","",""],
     ["","2","","","","3",""],
     ["","","4","","","",""]]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 2^10]`.
  * `-99 <= Node.val <= 99`
  * The depth of the tree will be in the range `[1, 10]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0655_PrintBinaryTree.java`](./Solution0655_PrintBinaryTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Print Binary Tree in 2D Grid 📊🌳**

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to visually represent a binary tree in a 2D grid such that each node is centered between its children. This is a formatting problem that requires calculating the tree height and the corresponding width of the output grid. Once we determine the structure of the grid, we recursively fill the values.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Height Calculation**: First, we determine the height `h` of the binary tree. This will give us the number of rows in the output grid.
2. **Width Determination**: The number of columns will be `2^h - 1`, ensuring that there's enough space to place all nodes properly.
3. **Grid Initialization**: We initialize a 2D list (List of Lists of Strings) with empty strings.
4. **Recursive Placement**: Using a helper function, we place each node in the middle of its subtree span. This is done recursively for both the left and right children.

**Complexity**

- Time complexity:
  $$O(n \cdot \log n)$$
  where \(n\) is the number of nodes. Most time is spent on populating the grid, but since the tree is traversed once, and each node is positioned in constant time, it remains linear. The actual complexity depends on height calculations and grid creation.

- Space complexity:
  $$O(2^h)$$
  due to the size of the 2D grid needed to store the result, which is proportional to the maximum width (which is exponential in height `h`).

_Explanation source: [original post](https://leetcode.com/problems/print-binary-tree/solutions/6895730/)_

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
public class Solution0655_PrintBinaryTree {
    public List<List<String>> printTree(TreeNode root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0655_PrintBinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0655_print_binary_tree/java/Solution0655_PrintBinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
