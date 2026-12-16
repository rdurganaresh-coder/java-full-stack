<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #257 — Binary Tree Paths

### *Trees & Tries · String, Backtracking, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#257** | 🟢 Easy | String, Backtracking, Tree, Depth-First Search, Binary Tree | [`Solution0257_BinaryTreePaths.java`](./Solution0257_BinaryTreePaths.java) | [Open Problem](https://leetcode.com/problems/binary-tree-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree.

Return all **root-to-leaf** paths __ in **any order**.

A **leaf** is a node with no children.

**Example 1:**

![](./images/lc_0257_binary_tree_paths_img1.jpg)
    
    
    **Input:** root = [1,2,3,null,5]
    **Output:** ["1->2->5","1->3"]
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** ["1"]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `-100 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0257_BinaryTreePaths.java`](./Solution0257_BinaryTreePaths.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

public List<String> binaryTreePaths(TreeNode root) {
        List<String> answer = new ArrayList<String>();
        if (root != null) searchBT(root, "", answer);
        return answer;
    }
    private void searchBT(TreeNode root, String path, List<String> answer) {
        if (root.left == null && root.right == null) answer.add(path + root.val);
        if (root.left != null) searchBT(root.left, path + root.val + "->", answer);
        if (root.right != null) searchBT(root.right, path + root.val + "->", answer);
    }

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-paths/solutions/68258/)_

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
public class Solution0257_BinaryTreePaths {
    public List<String> binaryTreePaths(TreeNode root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0257_BinaryTreePathsTest.java`](../../../../../../test/java/leetcode/trees/lc_0257_binary_tree_paths/java/Solution0257_BinaryTreePathsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
