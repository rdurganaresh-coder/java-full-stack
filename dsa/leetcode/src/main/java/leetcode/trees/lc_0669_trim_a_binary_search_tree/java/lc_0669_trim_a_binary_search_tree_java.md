<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #669 — Trim a Binary Search Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#669** | 🟡 Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution0669_TrimABinarySearchTree.java`](./Solution0669_TrimABinarySearchTree.java) | [Open Problem](https://leetcode.com/problems/trim-a-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary search tree and the lowest and highest boundaries as `low` and `high`, trim the tree so that all its elements lies in `[low, high]`. Trimming the tree should **not** change the relative structure of the elements that will remain in the tree (i.e., any node's descendant should remain a descendant). It can be proven that there is a **unique answer**.

Return _the root of the trimmed binary search tree_. Note that the root may change depending on the given bounds.

**Example 1:**

![](./images/lc_0669_trim_a_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [1,0,2], low = 1, high = 2
    **Output:** [1,null,2]
    

**Example 2:**

![](./images/lc_0669_trim_a_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [3,0,4,null,2,null,null,1], low = 1, high = 3
    **Output:** [3,2,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `0 <= Node.val <= 10^4`
  * The value of each node in the tree is **unique**.
  * `root` is guaranteed to be a valid binary search tree.
  * `0 <= low <= high <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0669_TrimABinarySearchTree.java`](./Solution0669_TrimABinarySearchTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

***RECURSIVE APPROACH***
If the value of node is less than low, then in order to increase it we move to right of it according to property of BST and similarly move left if value is greater than high.
If both of above situations are false, then the node stays and hence we just call left and right on it and move ahead.

<hr>
<hr>

***Time Complexity =O(N)***
***Space Complexity =O(N)***

<hr>
<hr>

_Explanation source: [original post](https://leetcode.com/problems/trim-a-binary-search-tree/solutions/1947897/)_

```java
import java.util.*;

public class Solution0669_TrimABinarySearchTree {
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if(root == null){
            return root;
        }
        if(root.val > high){
            return trimBST(root.left, low, high);
        }
        if(root.val < low){
            return trimBST(root.right, low, high);
        }
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0669_TrimABinarySearchTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0669_trim_a_binary_search_tree/java/Solution0669_TrimABinarySearchTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
