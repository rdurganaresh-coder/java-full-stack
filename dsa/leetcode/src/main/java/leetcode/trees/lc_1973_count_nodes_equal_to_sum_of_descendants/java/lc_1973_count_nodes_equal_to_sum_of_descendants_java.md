<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1973 — Count Nodes Equal to Sum of Descendants

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1973** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution1973_CountNodesEqualToSumOfDescendants.java`](./Solution1973_CountNodesEqualToSumOfDescendants.java) | [Open Problem](https://leetcode.com/problems/count-nodes-equal-to-sum-of-descendants/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/count-nodes-equal-to-sum-of-descendants/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1973_CountNodesEqualToSumOfDescendants.java`](./Solution1973_CountNodesEqualToSumOfDescendants.java)

```java
import java.util.*;

public class Solution1973_CountNodesEqualToSumOfDescendants {
    int count;
    
    private long countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        
        long left = countNodes(root.left);
        long right = countNodes(root.right);
        
        if (root.val == left + right) {
            count++;
        }
        
        return left + right + root.val;
    }
    
    public int equalToDescendants(TreeNode root) {
        countNodes(root);
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1973_CountNodesEqualToSumOfDescendantsTest.java`](../../../../../../test/java/leetcode/trees/lc_1973_count_nodes_equal_to_sum_of_descendants/java/Solution1973_CountNodesEqualToSumOfDescendantsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
