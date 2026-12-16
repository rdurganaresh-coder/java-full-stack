<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #589 — N-ary Tree Preorder Traversal

### *Trees & Tries · Stack, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#589** | 🟢 Easy | Stack, Tree, Depth-First Search | [`Solution0589_NAryTreePreorderTraversal.java`](./Solution0589_NAryTreePreorderTraversal.java) | [Open Problem](https://leetcode.com/problems/n-ary-tree-preorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of an n-ary tree, return _the preorder traversal of its nodes' values_.

Nary-Tree input serialization is represented in their level order traversal. Each group of children is separated by the null value (See examples)

**Example 1:**

![](./images/lc_0589_n_ary_tree_preorder_traversal_img1.png)
    
    
    **Input:** root = [1,null,3,2,4,null,5,6]
    **Output:** [1,3,5,6,2,4]
    

**Example 2:**

![](./images/lc_0589_n_ary_tree_preorder_traversal_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
    **Output:** [1,2,3,6,7,11,14,4,8,12,5,9,13,10]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `0 <= Node.val <= 10^4`
  * The height of the n-ary tree is less than or equal to `1000`.



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0589_NAryTreePreorderTraversal.java`](./Solution0589_NAryTreePreorderTraversal.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Java Solution (Iterative Approach)**

**C++ Solution (Recursive Approach)**

**Python/Python3 Solution (Recursive Approach)**

**JavaScript Solution (Recursive Approach)**

**I am working hard for you guys...

_Explanation source: [original post](https://leetcode.com/problems/n-ary-tree-preorder-traversal/solutions/2496970/)_

```java
import java.util.*;

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

public class Solution0589_NAryTreePreorderTraversal {
    public List<Integer> preorder(Node root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0589_NAryTreePreorderTraversalTest.java`](../../../../../../test/java/leetcode/trees/lc_0589_n_ary_tree_preorder_traversal/java/Solution0589_NAryTreePreorderTraversalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
