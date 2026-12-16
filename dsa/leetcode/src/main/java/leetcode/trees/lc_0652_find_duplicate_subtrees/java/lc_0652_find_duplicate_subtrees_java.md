<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #652 — Find Duplicate Subtrees

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#652** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Binary Tree | [`Solution0652_FindDuplicateSubtrees.java`](./Solution0652_FindDuplicateSubtrees.java) | [Open Problem](https://leetcode.com/problems/find-duplicate-subtrees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return all **duplicate subtrees**.

For each kind of duplicate subtrees, you only need to return the root node of any **one** of them.

Two trees are **duplicate** if they have the **same structure** with the **same node values**.

**Example 1:**

![](./images/lc_0652_find_duplicate_subtrees_img1.jpg)
    
    
    **Input:** root = [1,2,3,4,null,2,4,null,null,4]
    **Output:** [[2,4],[4]]
    

**Example 2:**

![](./images/lc_0652_find_duplicate_subtrees_img2.jpg)
    
    
    **Input:** root = [2,1,1]
    **Output:** [[1]]
    

**Example 3:**

![](./images/lc_0652_find_duplicate_subtrees_img3.jpg)
    
    
    **Input:** root = [2,2,2,3,null,3,null]
    **Output:** [[2,3],[3]]
    

**Constraints:**

  * The number of the nodes in the tree will be in the range `[1, 5000]`
  * `-200 <= Node.val <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0652_FindDuplicateSubtrees.java`](./Solution0652_FindDuplicateSubtrees.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**The basic intuition is to find the duplicate subtrees of the given tree. So here we just used a hashmap and we can use preorder or postorder traversal to form the subtrees of string type and will check if they are already present in hashmap. If they are not present then we will simply insert into hashmap and keep on counting the number of occurences. If its present atleast 1 time we add the root into the list.**

_Explanation source: [original post](https://leetcode.com/problems/find-duplicate-subtrees/solutions/3238264/)_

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
public class Solution0652_FindDuplicateSubtrees {
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0652_FindDuplicateSubtreesTest.java`](../../../../../../test/java/leetcode/trees/lc_0652_find_duplicate_subtrees/java/Solution0652_FindDuplicateSubtreesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
