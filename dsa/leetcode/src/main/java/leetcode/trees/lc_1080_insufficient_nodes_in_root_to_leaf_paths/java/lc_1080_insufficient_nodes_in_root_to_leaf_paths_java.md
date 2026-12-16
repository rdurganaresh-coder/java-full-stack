<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1080 — Insufficient Nodes in Root to Leaf Paths

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1080** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution1080_InsufficientNodesInRootToLeafPaths.java`](./Solution1080_InsufficientNodesInRootToLeafPaths.java) | [Open Problem](https://leetcode.com/problems/insufficient-nodes-in-root-to-leaf-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree and an integer `limit`, delete all **insufficient nodes** in the tree simultaneously, and return _the root of the resulting binary tree_.

A node is **insufficient** if every root to **leaf** path intersecting this node has a sum strictly less than `limit`.

A **leaf** is a node with no children.

**Example 1:**

![](./images/lc_1080_insufficient_nodes_in_root_to_leaf_paths_img1.png)
    
    
    **Input:** root = [1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14], limit = 1
    **Output:** [1,2,3,4,null,null,7,8,9,null,14]
    

**Example 2:**

![](./images/lc_1080_insufficient_nodes_in_root_to_leaf_paths_img2.png)
    
    
    **Input:** root = [5,4,8,11,null,17,4,7,1,null,null,5,3], limit = 22
    **Output:** [5,4,8,11,null,17,4,7,null,null,null,5]
    

**Example 3:**

![](./images/lc_1080_insufficient_nodes_in_root_to_leaf_paths_img3.png)
    
    
    **Input:** root = [1,2,-3,-5,null,4,null], limit = -1
    **Output:** [1,null,-3,4]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 5000]`.
  * `-10^5 <= Node.val <= 10^5`
  * `-10^9 <= limit <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution — [`Solution1080_InsufficientNodesInRootToLeafPaths.java`](./Solution1080_InsufficientNodesInRootToLeafPaths.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We will approach the question in preorder computing the sum of nodes from root to leaf, if the sum becomes less than limit then we know that  the node has become insufficient, so we will simply return NULL,  and it is  observable that If all leaves relatively connected under a node are insufficient, then that node is insufficient.

the cpp code for the same

_Explanation source: [original post](https://leetcode.com/problems/insufficient-nodes-in-root-to-leaf-paths/solutions/1340243/)_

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
public class Solution1080_InsufficientNodesInRootToLeafPaths {
    public TreeNode sufficientSubset(TreeNode root, int limit) {
        return helper(root, limit, 0);
    }

    TreeNode helper(TreeNode root, int limit, int sum){
        if(root == null) return null;

        if(root.left == null && root.right == null){
            return root.val + sum < limit ? null : root;
        }

        root.left = helper(root.left, limit, sum + root.val);
        root.right = helper(root.right, limit, sum + root.val);

        return (root.left == null && root.right == null) ? null : root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1080_InsufficientNodesInRootToLeafPathsTest.java`](../../../../../../test/java/leetcode/trees/lc_1080_insufficient_nodes_in_root_to_leaf_paths/java/Solution1080_InsufficientNodesInRootToLeafPathsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
