<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #530 — Minimum Absolute Difference in BST

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#530** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Search Tree, Binary Tree | [`Solution0530_MinimumAbsoluteDifferenceInBst.java`](./Solution0530_MinimumAbsoluteDifferenceInBst.java) | [Open Problem](https://leetcode.com/problems/minimum-absolute-difference-in-bst/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a Binary Search Tree (BST), return _the minimum absolute difference between the values of any two different nodes in the tree_.

**Example 1:**

![](./images/lc_0530_minimum_absolute_difference_in_bst_img1.jpg)
    
    
    **Input:** root = [4,2,6,1,3]
    **Output:** 1
    

**Example 2:**

![](./images/lc_0530_minimum_absolute_difference_in_bst_img2.jpg)
    
    
    **Input:** root = [1,0,48,null,null,12,49]
    **Output:** 1
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 10^4]`.
  * `0 <= Node.val <= 10^5`



**Note:** This question is the same as 783: <https://leetcode.com/problems/minimum-distance-between-bst-nodes/>

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum Absolute Difference in BST 🌳✨ — [`Solution0530_MinimumAbsoluteDifferenceInBst.java`](./Solution0530_MinimumAbsoluteDifferenceInBst.java)

#### 📝 Explanation

**🧠 Intuition**

In a Binary Search Tree (BST), **inorder traversal** gives nodes in **sorted order**.
To find the **minimum absolute difference**, we only need to compare each node with its **previous node in inorder traversal** — not all pairs — because the smallest difference will always be between consecutive elements in the sorted order.

---

**🚀 Approach**

1. Perform **inorder traversal** of the BST.
2. Keep track of the **previous node** visited (`pre`).
3. At each node, compute the difference between the current and previous node.
4. Update the global minimum difference `min` accordingly.

---

**⏱️ Complexity**

* **Time complexity:** $O(n)$
  Every node is visited exactly once.
* **Space complexity:** $O(h)$
  Where `h` is the height of the tree (due to recursion stack). Worst case $O(n)$ for skewed tree, $O(\log n)$ for balanced.

---

**✅ Code**

---

**🧪 Example**

For this BST:

Inorder traversal: `1 → 2 → 3 → 4 → 6`
Minimum difference: `min(|2-1|, |3-2|, |4-3|, |6-4|) = 1`

---

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-in-bst/solutions/6961212/)_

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
public class Solution0530_MinimumAbsoluteDifferenceInBst {
    TreeNode pre = null;
    int min = Integer.MAX_VALUE;

    public int getMinimumDifference(TreeNode root) {
        if (root == null) return 0;
        inOrder(root);
        return min;
    }

    private void inOrder(TreeNode root) {
        if (root == null) return;

        // Visit left subtree
        inOrder(root.left);

        // Process current node
        if (pre != null) {
            min = Math.min(min, Math.abs(pre.val - root.val));
        }
        pre = root;

        // Visit right subtree
        inOrder(root.right);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0530_MinimumAbsoluteDifferenceInBstTest.java`](../../../../../../test/java/leetcode/trees/lc_0530_minimum_absolute_difference_in_bst/java/Solution0530_MinimumAbsoluteDifferenceInBstTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
