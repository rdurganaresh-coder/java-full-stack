<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #429 — N-ary Tree Level Order Traversal

### *Trees & Tries · Tree, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#429** | 🟡 Medium | Tree, Breadth-First Search | [`Solution0429_NAryTreeLevelOrderTraversal.java`](./Solution0429_NAryTreeLevelOrderTraversal.java) | [Open Problem](https://leetcode.com/problems/n-ary-tree-level-order-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an n-ary tree, return the _level order_ traversal of its nodes' values.

_Nary-Tree input serialization is represented in their level order traversal, each group of children is separated by the null value (See examples)._

**Example 1:**

![](./images/lc_0429_n_ary_tree_level_order_traversal_img1.png)
    
    
    **Input:** root = [1,null,3,2,4,null,5,6]
    **Output:** [[1],[3,2,4],[5,6]]
    

**Example 2:**

![](./images/lc_0429_n_ary_tree_level_order_traversal_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
    **Output:** [[1],[2,3,4,5],[6,7,8,9,10],[11,12,13],[14]]
    

**Constraints:**

  * The height of the n-ary tree is less than or equal to `1000`
  * The total number of nodes is between `[0, 10^4]`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0429_NAryTreeLevelOrderTraversal.java`](./Solution0429_NAryTreeLevelOrderTraversal.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

---
1.***Q - 589***
https://leetcode.com/problems/n-ary-tree-preorder-traversal/solutions/5692438/easiestfaster-lesser-cpython3javacpythoncexplained-beats-100
2.***Q - 590***
https://leetcode.com/problems/n-ary-tree-postorder-traversal/solutions/5691837/easiest-faster-lesser-c-python3-java-c-python-c-explained-beats-100
---

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
     O(N)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
     O(N)

_Explanation source: [original post](https://leetcode.com/problems/n-ary-tree-level-order-traversal/solutions/5693741/)_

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

public class Solution0429_NAryTreeLevelOrderTraversal {
    public List<List<Integer>> levelOrder(Node root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0429_NAryTreeLevelOrderTraversalTest.java`](../../../../../../test/java/leetcode/trees/lc_0429_n_ary_tree_level_order_traversal/java/Solution0429_NAryTreeLevelOrderTraversalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
