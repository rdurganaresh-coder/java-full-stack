<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #572 — Subtree of Another Tree

### *Trees & Tries · Tree, Depth-First Search, String Matching, Binary Tree, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#572** | 🟢 Easy | Tree, Depth-First Search, String Matching, Binary Tree, Hash Function | [`Solution0572_SubtreeOfAnotherTree_Approach1.java`](./Solution0572_SubtreeOfAnotherTree_Approach1.java) · [`Solution0572_SubtreeOfAnotherTree_Approach2.java`](./Solution0572_SubtreeOfAnotherTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/subtree-of-another-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the roots of two binary trees `root` and `subRoot`, return `true` if there is a subtree of `root` with the same structure and node values of` subRoot` and `false` otherwise.

A subtree of a binary tree `tree` is a tree that consists of a node in `tree` and all of this node's descendants. The tree `tree` could also be considered as a subtree of itself.

**Example 1:**

![](./images/lc_0572_subtree_of_another_tree_img1.jpg)
    
    
    **Input:** root = [3,4,5,1,2], subRoot = [4,1,2]
    **Output:** true
    

**Example 2:**

![](./images/lc_0572_subtree_of_another_tree_img2.jpg)
    
    
    **Input:** root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in the `root` tree is in the range `[1, 2000]`.
  * The number of nodes in the `subRoot` tree is in the range `[1, 1000]`.
  * `-10^4 <= root.val <= 10^4`
  * `-10^4 <= subRoot.val <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: [Animated Video] Easy O(N+M) Serialized Optimal Solution VISUALIZED — [`Solution0572_SubtreeOfAnotherTree_Approach1.java`](./Solution0572_SubtreeOfAnotherTree_Approach1.java)

#### 📝 Explanation

**CodeInMotion Resources**

**Every Leetcode Pattern You Need To Know**

https://www.blog.codeinmotion.io/p/leetcode-patterns

**Blind 75 Animated Playlist**

**Subscribe to YouTube**

---
**Animated Video**

**Intuition #1 - Is Same Tree**

To determine if one tree is a subtree of another, we want to see if there's a node in the larger tree whose entire subtree structure is identical to the smaller tree. If at any point, we match the smaller tree exactly (using a helper method to check equality of two trees), we've found our answer.

**Approach #1**

1. **Leetcode #100: Is Same Tree**: Implement a helper function, **isSameTree**, to check if two binary trees are identical by comparing node values and their respective subtrees.
2. **Traversal**: Recursively traverse the main tree. At each node, check if that node’s subtree is identical to the smaller tree (using **isSameTree**). If true, return true immediately.
3. **Subtrees**: If they are not identical at the current node, recurse into the left and right children of the main tree.

**Complexity #1**

- Time complexity: $$O(n \times m)$$, where \(n\) = number of nodes in **root**, and \(m\) = number of nodes in **subRoot**. In worst case, for each node in **root**, we compare up to all nodes in **subRoot**.
- Space complexity: $$O(h_1 + h_2)$$, where \(h_1, h_2\) are the heights of the two trees, due to recursion stack usage.

**Code #1**

**Intuition #2 - Serialization**

Another way to check if one tree is a subtree of another is to convert each tree into a unique string representation (serialization). If the serialized form of the smaller tree appears as a substring in the larger tree's serialization, then the smaller tree is indeed a subtree.

**Approach #2**

1. **Serialize Both Trees**: Perform a preorder-like traversal and create a string that includes each node’s value and markers for `null` nodes.
2. **Substring Check**: Check if the serialized string of the subRoot is contained in the serialized string of the main root.

**Example Walkthrough #2**

For:
- **root** = [3,4,5,1,2]
- **subRoot** = [4,1,2]

Serialization might produce something like:
- root: `(3,(4,(1,N,N),(2,N,N)),(5,N,N))`
- subRoot: `(4,(1,N,N),(2,N,N))`

Since subRoot's serialization is a substring of root's serialization, return true.

**Complexity #2**

- Time complexity: $$O(n + m)$$ to scan both trees.
- Space complexity: $$O(n + m)$$ for storing the serialized strings.

**Code #2**

**Please thumbs up on the bottom-left corner!<br>It motivates me to create more solutions and videos for you!**

_Explanation source: [original post](https://leetcode.com/problems/subtree-of-another-tree/solutions/6313039/)_

```java
import java.util.*;

public class Solution0572_SubtreeOfAnotherTree_Approach1 {
    private boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    private boolean helper(TreeNode p, TreeNode q) {
        if (p == null) {
            return false;
        }
        if (isSameTree(p, q)) {
            return true;
        }
        return helper(p.left, q) || helper(p.right, q);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return helper(root, subRoot);
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0572_SubtreeOfAnotherTree_Approach2.java`](./Solution0572_SubtreeOfAnotherTree_Approach2.java)

```java
import java.util.*;

// Solution: Recursive Approach

// Time Complexity: O(n)
// Extra Space Complexity: O(n)
public class Solution0572_SubtreeOfAnotherTree_Approach2 {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null || isSameTree(root, subRoot)) return true;
        if (root == null) return false;

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
    
        if (p == null || q == null || p.val != q.val) {
            return false;
        }

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0572_SubtreeOfAnotherTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0572_subtree_of_another_tree/java/Solution0572_SubtreeOfAnotherTree_Approach1Test.java)
- [`Solution0572_SubtreeOfAnotherTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0572_subtree_of_another_tree/java/Solution0572_SubtreeOfAnotherTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
