<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #965 — Univalued Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#965** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0965_UnivaluedBinaryTree_Approach1.java`](./Solution0965_UnivaluedBinaryTree_Approach1.java) · [`Solution0965_UnivaluedBinaryTree_Approach2.java`](./Solution0965_UnivaluedBinaryTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/univalued-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A binary tree is **uni-valued** if every node in the tree has the same value.

Given the `root` of a binary tree, return `true` _if the given tree is**uni-valued** , or _`false` _otherwise._

**Example 1:**

![](./images/lc_0965_univalued_binary_tree_img1.png)
    
    
    **Input:** root = [1,1,1,1,1,null,1]
    **Output:** true
    

**Example 2:**

![](./images/lc_0965_univalued_binary_tree_img2.png)
    
    
    **Input:** root = [2,2,2,5,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `0 <= Node.val < 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0965_UnivaluedBinaryTree_Approach1.java`](./Solution0965_UnivaluedBinaryTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

```
    public boolean isUnivalTree(TreeNode root) {
        if (root == null) return true;

        if (root.left != null && root.left.val != root.val)
            return false;
        if (root.right != null && root.right.val != root.val)
            return false;
        return isUnivalTree(root.left) && isUnivalTree(root.right);
    }

_Explanation source: [original post](https://leetcode.com/problems/univalued-binary-tree/solutions/1062999/)_

```java
import java.util.*;

public class Solution0965_UnivaluedBinaryTree_Approach1 {
    List<Integer> vals;
    public boolean isUnivalTree(TreeNode root) {
        vals = new ArrayList();
        dfs(root);
        for (int v: vals)
            if (v != vals.get(0))
                return false;
        return true;
    }

    public void dfs(TreeNode node) {
        if (node != null) {
            vals.add(node.val);
            dfs(node.left);
            dfs(node.right);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0965_UnivaluedBinaryTree_Approach2.java`](./Solution0965_UnivaluedBinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution0965_UnivaluedBinaryTree_Approach2 {
    public boolean isUnivalTree(TreeNode root) {
        boolean left_correct = (root.left == null ||
                (root.val == root.left.val && isUnivalTree(root.left)));
        boolean right_correct = (root.right == null ||
                (root.val == root.right.val && isUnivalTree(root.right)));
        return left_correct && right_correct;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0965_UnivaluedBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0965_univalued_binary_tree/java/Solution0965_UnivaluedBinaryTree_Approach1Test.java)
- [`Solution0965_UnivaluedBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0965_univalued_binary_tree/java/Solution0965_UnivaluedBinaryTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
