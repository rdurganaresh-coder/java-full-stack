<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #958 — Check Completeness of a Binary Tree

### *Trees & Tries · Tree, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#958** | 🟡 Medium | Tree, Breadth-First Search, Binary Tree | [`Solution0958_CheckCompletenessOfABinaryTree.java`](./Solution0958_CheckCompletenessOfABinaryTree.java) | [Open Problem](https://leetcode.com/problems/check-completeness-of-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, determine if it is a _complete binary tree_.

In a **[complete binary tree](http://en.wikipedia.org/wiki/Binary_tree#Types_of_binary_trees)** , every level, except possibly the last, is completely filled, and all nodes in the last level are as far left as possible. It can have between `1` and `2^h` nodes inclusive at the last level `h`.

**Example 1:**

![](./images/lc_0958_check_completeness_of_a_binary_tree_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,6]
    **Output:** true
    **Explanation:** Every level before the last is full (ie. levels with node-values {1} and {2, 3}), and all nodes in the last level ({4, 5, 6}) are as far left as possible.
    

**Example 2:**

![](./images/lc_0958_check_completeness_of_a_binary_tree_img2.png)
    
    
    **Input:** root = [1,2,3,4,5,null,7]
    **Output:** false
    **Explanation:** The node with value 7 isn't as far left as possible.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `1 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% 🔥|| Using BFS & DFS✌️|| HandWritten Notes++ || Java, C++, Python — [`Solution0958_CheckCompletenessOfABinaryTree.java`](./Solution0958_CheckCompletenessOfABinaryTree.java)

#### 📝 Explanation

**Intuition & Approach**

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/check-completeness-of-a-binary-tree/solutions/6569024/)_

```java
import java.util.*;

public class Solution0958_CheckCompletenessOfABinaryTree {
    public int countNodes(TreeNode root){
        if(root == null) return 0;
        return 1+countNodes(root.left)+countNodes(root.right);
    }
    public boolean dfs(TreeNode root,int total,int i){
        if(root == null) return true;
        if(i>total) return false;
        return dfs(root.left,total,2*i) && dfs(root.right,total,2*i+1);
    }
    public boolean isCompleteTree(TreeNode root) {
        int totalNodes = countNodes(root);
        return dfs(root,totalNodes,1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0958_CheckCompletenessOfABinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0958_check_completeness_of_a_binary_tree/java/Solution0958_CheckCompletenessOfABinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
