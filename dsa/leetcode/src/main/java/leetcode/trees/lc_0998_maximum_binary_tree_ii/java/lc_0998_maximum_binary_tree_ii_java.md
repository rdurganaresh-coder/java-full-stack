<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #998 — Maximum Binary Tree II

### *Trees & Tries · Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#998** | 🟡 Medium | Tree, Binary Tree | [`Solution0998_MaximumBinaryTreeIi.java`](./Solution0998_MaximumBinaryTreeIi.java) | [Open Problem](https://leetcode.com/problems/maximum-binary-tree-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **maximum tree** is a tree where every node has a value greater than any other value in its subtree.

You are given the `root` of a maximum binary tree and an integer `val`.

Just as in the [previous problem](https://leetcode.com/problems/maximum-binary-tree/), the given tree was constructed from a list `a` (`root = Construct(a)`) recursively with the following `Construct(a)` routine:

  * If `a` is empty, return `null`.
  * Otherwise, let `a[i]` be the largest element of `a`. Create a `root` node with the value `a[i]`.
  * The left child of `root` will be `Construct([a[0], a[1], ..., a[i - 1]])`.
  * The right child of `root` will be `Construct([a[i + 1], a[i + 2], ..., a[a.length - 1]])`.
  * Return `root`.



Note that we were not given `a` directly, only a root node `root = Construct(a)`.

Suppose `b` is a copy of `a` with the value `val` appended to it. It is guaranteed that `b` has unique values.

Return `Construct(b)`.

**Example 1:**

![](./images/lc_0998_maximum_binary_tree_ii_img1.jpg)
    
    
    **Input:** root = [4,1,3,null,null,2], val = 5
    **Output:** [5,4,null,1,3,null,null,2]
    **Explanation:** a = [1,4,2,3], b = [1,4,2,3,5]
    

**Example 2:**

![](./images/lc_0998_maximum_binary_tree_ii_img2.jpg)
    
    
    **Input:** root = [5,2,4,null,1], val = 3
    **Output:** [5,2,4,null,1,null,3]
    **Explanation:** a = [2,1,5,4], b = [2,1,5,4,3]
    

**Example 3:**

![](./images/lc_0998_maximum_binary_tree_ii_img3.jpg)
    
    
    **Input:** root = [5,2,3,null,1], val = 4
    **Output:** [5,2,4,null,1,3]
    **Explanation:** a = [2,1,5,3], b = [2,1,5,3,4]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `1 <= Node.val <= 100`
  * All the values of the tree are **unique**.
  * `1 <= val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0998_MaximumBinaryTreeIi.java`](./Solution0998_MaximumBinaryTreeIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem objective**

If you\'ve solved the [Maximum Binary Tree 1](https://leetcode.com/problems/maximum-binary-tree/description/) problem, you know how we built the Tree. If you haven\'t solved it yet, please solve it first, that\'s going to make this problem easier to understand.

So, the problem is asking us to modify the tree so it looks like if the val was appended at the end of the list which we built our tree on.

**Approach**

- If root is null, we just return new Tree with val as its value;
- If val is greater than root.val, then we can just return new Tree, val as its value, and root itself being the left subtree of it. (Remember that `val` was appended to the end of the list)
- Or none of our two conditions are not true, we can just countinue this process recurcively with the right subtree.

**Complexity**

**Time Complexity**

- **Worst Case:** *O(n)*, where \\(n\\) is the number of nodes in the tree. This happens if the tree is skewed and the value needs to be inserted at the bottom.

**Space Complexity**

- **Worst Case:** *O(n)*, due to the maximum depth of the recursion stack in a skewed tree.

**2 lines Code**

More readable one is below this one.

**More readable one**

**If you like the solution, don\'t forget to upvote**

**1 upvote = 10 push-ups**

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-tree-ii/solutions/5325754/)_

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
public class Solution0998_MaximumBinaryTreeIi {
    public TreeNode insertIntoMaxTree(TreeNode root, int val) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0998_MaximumBinaryTreeIiTest.java`](../../../../../../test/java/leetcode/trees/lc_0998_maximum_binary_tree_ii/java/Solution0998_MaximumBinaryTreeIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
