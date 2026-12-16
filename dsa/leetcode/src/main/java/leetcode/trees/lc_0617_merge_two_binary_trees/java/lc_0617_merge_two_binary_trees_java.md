<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #617 — Merge Two Binary Trees

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#617** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0617_MergeTwoBinaryTrees_Approach1.java`](./Solution0617_MergeTwoBinaryTrees_Approach1.java) · [`Solution0617_MergeTwoBinaryTrees_Approach2.java`](./Solution0617_MergeTwoBinaryTrees_Approach2.java) · [`Solution0617_MergeTwoBinaryTrees_Approach3.java`](./Solution0617_MergeTwoBinaryTrees_Approach3.java) | [Open Problem](https://leetcode.com/problems/merge-two-binary-trees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two binary trees `root1` and `root2`.

Imagine that when you put one of them to cover the other, some nodes of the two trees are overlapped while the others are not. You need to merge the two trees into a new binary tree. The merge rule is that if two nodes overlap, then sum node values up as the new value of the merged node. Otherwise, the NOT null node will be used as the node of the new tree.

Return _the merged tree_.

**Note:** The merging process must start from the root nodes of both trees.

**Example 1:**

![](./images/lc_0617_merge_two_binary_trees_img1.jpg)
    
    
    **Input:** root1 = [1,3,2,5], root2 = [2,1,3,null,4,null,7]
    **Output:** [3,4,5,5,4,null,7]
    

**Example 2:**
    
    
    **Input:** root1 = [1], root2 = [1,2]
    **Output:** [2,2]
    

**Constraints:**

  * The number of nodes in both trees is in the range `[0, 2000]`.
  * `-10^4 <= Node.val <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0617_MergeTwoBinaryTrees_Approach1.java`](./Solution0617_MergeTwoBinaryTrees_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Plsssss Up Vote! -> \uD83D\uDE2D

_Explanation source: [original post](https://leetcode.com/problems/merge-two-binary-trees/solutions/3317995/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Solution0617_MergeTwoBinaryTrees_Approach1 {
    public TreeNode mergeTrees(TreeNode t1, TreeNode t2) {
        if (t1 == null)
            return t2;
        if (t2 == null)
            return t1;
        t1.val += t2.val;
        t1.left = mergeTrees(t1.left, t2.left);
        t1.right = mergeTrees(t1.right, t2.right);
        return t1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0617_MergeTwoBinaryTrees_Approach2.java`](./Solution0617_MergeTwoBinaryTrees_Approach2.java)

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Solution0617_MergeTwoBinaryTrees_Approach2 {
    public TreeNode mergeTrees(TreeNode t1, TreeNode t2) {
        if (t1 == null)
            return t2;
        Stack < TreeNode[] > stack = new Stack < > ();
        stack.push(new TreeNode[] {t1, t2});
        while (!stack.isEmpty()) {
            TreeNode[] t = stack.pop();
            if (t[0] == null || t[1] == null) {
                continue;
            }
            t[0].val += t[1].val;
            if (t[0].left == null) {
                t[0].left = t[1].left;
            } else {
                stack.push(new TreeNode[] {t[0].left, t[1].left});
            }
            if (t[0].right == null) {
                t[0].right = t[1].right;
            } else {
                stack.push(new TreeNode[] {t[0].right, t[1].right});
            }
        }
        return t1;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0617_MergeTwoBinaryTrees_Approach3.java`](./Solution0617_MergeTwoBinaryTrees_Approach3.java)

```java
import java.util.*;

public class Solution0617_MergeTwoBinaryTrees_Approach3 {

    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null && root2 == null) return null;

        int val1 = root1 != null ? root1.val : 0;
        int val2 = root2 != null ? root2.val : 0;

        TreeNode root = new TreeNode(val1 + val2);

        // merge left side of trees if they are not null
        root.left =
            mergeTrees(
                (root1 != null && root1.left != null) ? root1.left : null,
                (root2 != null && root2.left != null) ? root2.left : null
            );

        // merge righ side of trees if they are not null
        root.right =
            mergeTrees(
                (root1 != null && root1.right != null) ? root1.right : null,
                (root2 != null && root2.right != null) ? root2.right : null
            );

        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0617_MergeTwoBinaryTrees_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0617_merge_two_binary_trees/java/Solution0617_MergeTwoBinaryTrees_Approach1Test.java)
- [`Solution0617_MergeTwoBinaryTrees_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0617_merge_two_binary_trees/java/Solution0617_MergeTwoBinaryTrees_Approach2Test.java)
- [`Solution0617_MergeTwoBinaryTrees_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0617_merge_two_binary_trees/java/Solution0617_MergeTwoBinaryTrees_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
