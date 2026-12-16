<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1026 — Maximum Difference Between Node and Ancestor

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1026** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution1026_MaximumDifferenceBetweenNodeAndAncestor.java`](./Solution1026_MaximumDifferenceBetweenNodeAndAncestor.java) | [Open Problem](https://leetcode.com/problems/maximum-difference-between-node-and-ancestor/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, find the maximum value `v` for which there exist **different** nodes `a` and `b` where `v = |a.val - b.val|` and `a` is an ancestor of `b`.

A node `a` is an ancestor of `b` if either: any child of `a` is equal to `b` or any child of `a` is an ancestor of `b`.

**Example 1:**

![](./images/lc_1026_maximum_difference_between_node_and_ancestor_img1.jpg)
    
    
    **Input:** root = [8,3,10,1,6,null,14,null,null,4,7,13]
    **Output:** 7
    **Explanation:** We have various ancestor-node differences, some of which are given below :
    |8 - 3| = 5
    |3 - 7| = 4
    |8 - 1| = 7
    |10 - 13| = 3
    Among all possible differences, the maximum value of 7 is obtained by |8 - 1| = 7.

**Example 2:**

![](./images/lc_1026_maximum_difference_between_node_and_ancestor_img2.jpg)
    
    
    **Input:** root = [1,null,2,null,0,3]
    **Output:** 3
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 5000]`.
  * `0 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1026_MaximumDifferenceBetweenNodeAndAncestor.java`](./Solution1026_MaximumDifferenceBetweenNodeAndAncestor.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to find the maximum difference between the values of any ancestor and descendant nodes in a binary tree. To achieve this, we need to track the minimum and maximum values encountered during the traversal.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize the minimum and maximum values to the root node\'s value.
2. Traverse the tree using a recursive approach.
3. Update the minimum and maximum values encountered during the traversal.
4. At each node, calculate the difference between the current node\'s value and the updated minimum and maximum values.
5. Update the global maximum difference if a larger difference is found.
6. Recursively explore the left and right subtrees.
7. Return the maximum difference after the traversal.

**Complexity**

- Time complexity: The time complexity is `O(N)`, where N is the number of nodes in the tree, as we visit each node once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: The space complexity is `O(H)`, where H is the height of the tree. In the worst case (unbalanced tree), the recursion stack could go as deep as the height of the tree.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-node-and-ancestor/solutions/4543655/)_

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
public class Solution1026_MaximumDifferenceBetweenNodeAndAncestor {
    public int maxAncestorDiff(TreeNode root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1026_MaximumDifferenceBetweenNodeAndAncestorTest.java`](../../../../../../test/java/leetcode/trees/lc_1026_maximum_difference_between_node_and_ancestor/java/Solution1026_MaximumDifferenceBetweenNodeAndAncestorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
