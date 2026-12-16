<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #331 — Verify Preorder Serialization of a Binary Tree

### *Trees & Tries · String, Stack, Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#331** | 🟡 Medium | String, Stack, Tree, Binary Tree | [`Solution0331_VerifyPreorderSerializationOfABinaryTree.java`](./Solution0331_VerifyPreorderSerializationOfABinaryTree.java) | [Open Problem](https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

One way to serialize a binary tree is to use **preorder traversal**. When we encounter a non-null node, we record the node's value. If it is a null node, we record using a sentinel value such as `'#'`.

![](./images/lc_0331_verify_preorder_serialization_of_a_binary_tree_img1.jpg)

For example, the above binary tree can be serialized to the string `"9,3,4,#,#,1,#,#,2,#,6,#,#"`, where `'#'` represents a null node.

Given a string of comma-separated values `preorder`, return `true` if it is a correct preorder traversal serialization of a binary tree.

It is **guaranteed** that each comma-separated value in the string must be either an integer or a character `'#'` representing null pointer.

You may assume that the input format is always valid.

  * For example, it could never contain two consecutive commas, such as `"1,,3"`.



**Note:** You are not allowed to reconstruct the tree.

**Example 1:**
    
    
    **Input:** preorder = "9,3,4,#,#,1,#,#,2,#,6,#,#"
    **Output:** true
    

**Example 2:**
    
    
    **Input:** preorder = "1,#"
    **Output:** false
    

**Example 3:**
    
    
    **Input:** preorder = "9,#,#,1"
    **Output:** false
    

**Constraints:**

  * `1 <= preorder.length <= 10^4`
  * `preorder` consist of integers in the range `[0, 100]` and `'#'` separated by commas `','`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0331_VerifyPreorderSerializationOfABinaryTree.java`](./Solution0331_VerifyPreorderSerializationOfABinaryTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Some used stack. Some used the depth of a stack. Here I use a different perspective. In a binary tree, if we consider null as leaves, then

* all non-null node provides 2 outdegree and 1 indegree (2 children and 1 parent), except root
* all null node provides 0 outdegree and 1 indegree (0 child and 1 parent).

Suppose we try to build this tree. During building, we record the difference between out degree and in degree `diff` = `outdegree - indegree`. When the next node comes, we then decrease `diff` by 1, because the node provides an in degree. If the node is not `null`, we increase diff by `2`, because it provides two out degrees. If a serialization is correct, diff should never be negative and diff will be zero when finished.

    public boolean isValidSerialization(String preorder) {
        String[] nodes = preorder.split(",");
        int diff = 1;
        for (String node: nodes) {
            if (--diff < 0) return false;
            if (!node.equals("#")) diff += 2;
        }
        return diff == 0;
    }

_Explanation source: [original post](https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/solutions/78551/)_

```java
import java.util.*;

public class Solution0331_VerifyPreorderSerializationOfABinaryTree {
    public boolean isValidSerialization(String preorder) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0331_VerifyPreorderSerializationOfABinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0331_verify_preorder_serialization_of_a_binary_tree/java/Solution0331_VerifyPreorderSerializationOfABinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
